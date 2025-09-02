package com.example

import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.core.spec.style.ShouldSpec
import io.micronaut.data.runtime.criteria.where
import io.micronaut.test.extensions.kotest5.annotation.MicronautTest

@MicronautTest
class FooRepositoryTest(
    private val fooRepository: FooRepository,
) : ShouldSpec({

    should("not throw any exception when fetching entities") {
        shouldNotThrowAny {
            fooRepository.findAll(where<Foo> { root.get<String>("name") eq "test" })
        }
    }
})
