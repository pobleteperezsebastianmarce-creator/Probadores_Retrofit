package com.example.rinconsur

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun dosMinutosYMedio_equivalenACientoCincuentaMilMillis() {
        val duracionMillis = 150_000L
        val minutos = duracionMillis / 60_000.0
        assertEquals(2.5, minutos, 0.001)
    }
}