package com.example.rinconsur

import com.example.rinconsur.data.repository.InformeRepository
import org.junit.Assert.assertEquals
import org.junit.Test

class InformeRepositoryTest {

    @Test
    fun unificarConteo_usaElNumeroMayor() {
        val repository = InformeRepository()
        assertEquals(4, repository.unificarConteo(4, 2))
        assertEquals(5, repository.unificarConteo(1, 5))
        assertEquals(3, repository.unificarConteo(3, 3))
    }
}
