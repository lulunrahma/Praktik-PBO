package com.academic.interfaces.repository

import com.academic.domain.Course
import com.academic.domain.CourseId

interface CourseRepository {
    suspend fun save(course: Course)
    suspend fun findById(id: CourseId): Course?
    suspend fun findByCode(code: String): Course?
    suspend fun findAll(): List<Course>
    suspend fun update(course: Course)
    suspend fun delete(id: CourseId): Boolean
}
