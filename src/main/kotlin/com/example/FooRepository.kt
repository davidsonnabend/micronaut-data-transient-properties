package com.example

import io.micronaut.data.jdbc.annotation.JdbcRepository
import io.micronaut.data.model.query.builder.sql.Dialect
import io.micronaut.data.repository.CrudRepository
import io.micronaut.data.repository.jpa.JpaSpecificationExecutor

@JdbcRepository(dialect = Dialect.POSTGRES)
interface FooRepository : CrudRepository<Foo, Long>, JpaSpecificationExecutor<Foo>
