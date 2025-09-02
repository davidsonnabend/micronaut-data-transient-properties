package com.example

import io.micronaut.data.annotation.GeneratedValue
import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity
import io.micronaut.data.annotation.Transient
import io.micronaut.data.annotation.Version

@MappedEntity
data class Foo(
    @Id
    @GeneratedValue
    val id: Long? = null,

    @Version
    val version: Long? = null,

    val name: String? = null,
) {

    @Transient
    fun getSomeValue() = 10
}
