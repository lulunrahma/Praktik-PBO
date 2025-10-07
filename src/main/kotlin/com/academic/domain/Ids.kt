package com.academic.domain

import kotlinx.serialization.Serializable
import java.util.UUID

// KORELASI Desain: Value Objects & Type Safety
// Menggunakan `value class` untuk ID mencegah kesalahan umum seperti salah memasukkan
// CourseId ke tempat yang mengharapkan StudentId. Ini meningkatkan keamanan tipe (type safety)
// pada saat kompilasi tanpa overhead runtime.

@JvmInline
@Serializable
value class StudentId(val value: String = UUID.randomUUID().toString())

@JvmInline
@Serializable
value class CourseId(val value: String = UUID.randomUUID().toString())

@JvmInline
@Serializable
value class EnrollmentId(val value: String = UUID.randomUUID().toString())
