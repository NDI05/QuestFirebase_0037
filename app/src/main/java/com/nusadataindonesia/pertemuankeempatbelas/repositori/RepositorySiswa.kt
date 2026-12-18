package com.nusadataindonesia.pertemuankeempatbelas.repositori

import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Source
import com.nusadataindonesia.pertemuankeempatbelas.modeldata.Siswa
import java.util.UUID
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa(
    db: FirebaseFirestore = FirebaseFirestore.getInstance()
) : RepositorySiswa {
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> =
        collection.get(Source.SERVER).await().documents.map { it.toSiswa() }.sortedBy { it.nama }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val id = siswa.id.takeIf { it != 0L }
            ?: (UUID.randomUUID().leastSignificantBits and Long.MAX_VALUE)
        collection.document(id.toString()).set(siswa.copy(id = id)).await()
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? = cariDokumen(id)?.toSiswa()

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        val dokumen = checkNotNull(cariDokumen(id)) { "Data siswa tidak ditemukan." }
        dokumen.reference.update(
            mapOf("nama" to siswa.nama, "alamat" to siswa.alamat, "telpon" to siswa.telpon)
        ).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        val dokumen = checkNotNull(cariDokumen(id)) { "Data siswa tidak ditemukan." }
        dokumen.reference.delete().await()
    }

    private suspend fun cariDokumen(id: Long): DocumentSnapshot? =
        collection.whereEqualTo("id", id).limit(1).get(Source.SERVER).await().documents.firstOrNull()

    private fun DocumentSnapshot.toSiswa() = Siswa(
        id = getLong("id") ?: 0L,
        nama = getString("nama").orEmpty(),
        alamat = getString("alamat").orEmpty(),
        telpon = getString("telpon").orEmpty()
    )
}
