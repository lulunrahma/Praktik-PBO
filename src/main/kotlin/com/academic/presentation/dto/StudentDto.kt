package com.academic.presentation.dto

import com.academic.domain.Student
import kotlinx.serialization.Serializable

// KORELASI Desain: Data Transfer Object (DTO)
// DTO digunakan untuk memisahkan representasi data eksternal (API) dari model domain internal.
// Ini memungkinkan kita untuk mengubah API tanpa harus mengubah model bisnis inti, dan sebaliknya.

@Serializable
data class CreateStudentRequest(
    val name: String,
    val email: String
)

@Serializable
data class UpdateStudentRequest(
    val name: String,
    val email: String
)

@Serializable
data class StudentResponse(
    val id: String,
    val name: String,
    val email: String
)

fun Student.toResponse(): StudentResponse {
    return StudentResponse(
        id = this.id.value,
        name = this.name,
        email = this.email
    )
}
