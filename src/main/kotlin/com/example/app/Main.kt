package com.example.app

import com.example.lib.Test
import com.example.lib.andIfNotNull
import com.example.lib.bar
import com.example.lib.foo

fun main() {
    // Simple loop to demonstrate standard library usage
    repeat(times = 3) { i ->
        println("Tick #${i + 1}")

        // Minimal usage snippet matching library signatures
        val maybeTrue: Boolean? = true
        val value: String? = "hello"
        val res: Boolean? = maybeTrue.andIfNotNull(value) { v -> v.isNotEmpty() }
        println("andIfNotNull result: $res")

        // Using top-level vals and object
        println("foo + bar = ${foo + bar}")
        println("Test object: $Test")
    }
}
