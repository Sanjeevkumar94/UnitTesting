package com.example.unittesting.repository

import java.io.InputStreamReader

object Helper {


    fun readFileResource(fileName: String): String {
        val inputStream = Helper::class.java.classLoader
            ?.getResourceAsStream(fileName)
            ?: throw IllegalArgumentException("File not found: $fileName")

        val reader = InputStreamReader(inputStream, Charsets.UTF_8)
        val builder = StringBuilder()

        reader.readLines().forEach {
            builder.append(it)
        }

        return builder.toString()
    }
}