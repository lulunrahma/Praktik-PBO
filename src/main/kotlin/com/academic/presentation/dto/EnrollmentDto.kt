package com.academic.presentation.dto

import com.academic.domain.Enrollment
import kotlinx.serialization.Serializable

@Serializable
data class EnrollStudentRequest(
    val studentId: String,
    val courseId: String
)

@Serializable
data class EnrollmentResponse(
    val id: String,
    val studentId: String,
    val courseId: String,
    val alreadyEnrolled: Boolean = false
)

fun Enrollment.toResponse(alreadyEnrolled: Boolean = false): EnrollmentResponse {
    return EnrollmentResponse(
        id = this.id.value,
        studentId = this.studentId.value,
        courseId = this.courseId.value,
        alreadyEnrolled = alreadyEnrolled
    )
}
