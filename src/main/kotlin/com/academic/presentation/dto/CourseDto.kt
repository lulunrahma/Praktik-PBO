package com.academic.presentation.dto

import com.academic.domain.Course
import kotlinx.serialization.Serializable

@Serializable
data class CreateCourseRequest(
    val code: String,
    val name: String,
    val credits: Int
)

@Serializable
data class UpdateCourseRequest(
    val code: String,
    val name: String,
    val credits: Int
)

@Serializable
data class CourseResponse(
    val id: String,
    val code: String,
    val name: String,
    val credits: Int
)

fun Course.toResponse(): CourseResponse {
    return CourseResponse(
        id = this.id.value,
        code = this.code,
        name = this.name,
        credits = this.credits
    )
}
