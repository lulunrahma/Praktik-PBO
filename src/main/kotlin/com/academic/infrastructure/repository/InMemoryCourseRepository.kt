package com.academic.infrastructure.repository

import com.academic.domain.Course
import com.academic.domain.CourseId
import com.academic.interfaces.repository.CourseRepository
import java.util.concurrent.ConcurrentHashMap

class InMemoryCourseRepository : CourseRepository {
    private val courses = ConcurrentHashMap<CourseId, Course>()

    override suspend fun save(course: Course) {
        courses[course.id] = course
    }

    override suspend fun findById(id: CourseId): Course? {
        return courses[id]
    }

    override suspend fun findByCode(code: String): Course? {
        return courses.values.find { it.code == code }
    }

    override suspend fun findAll(): List<Course> {
        return courses.values.toList()
    }

    override suspend fun update(course: Course) {
        courses[course.id] = course
    }

    override suspend fun delete(id: CourseId): Boolean {
        return courses.remove(id)!= null
    }
}
