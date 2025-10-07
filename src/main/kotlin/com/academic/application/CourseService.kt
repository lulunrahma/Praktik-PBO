package com.academic.application

import com.academic.domain.Course
import com.academic.domain.CourseId
import com.academic.domain.ValidationException
import com.academic.interfaces.repository.CourseRepository

class CourseService(private val courseRepository: CourseRepository) {

    suspend fun createCourse(code: String, name: String, credits: Int): Course {
        if (courseRepository.findByCode(code)!= null) {
            throw ValidationException("Course with code '$code' already exists.")
        }
        val course = Course(
            id = CourseId(),
            code = code,
            name = name,
            credits = credits
        )
        courseRepository.save(course)
        return course
    }

    suspend fun getCourseById(id: CourseId): Course? {
        return courseRepository.findById(id)
    }

    suspend fun getAllCourses(): List<Course> {
        return courseRepository.findAll()
    }

    suspend fun updateCourse(id: CourseId, newCode: String, newName: String, newCredits: Int): Course? {
        val existingCourse = courseRepository.findById(id)?: return null

        val courseWithNewCode = courseRepository.findByCode(newCode)
        if (courseWithNewCode!= null && courseWithNewCode.id!= id) {
            throw ValidationException("Course code '$newCode' is already in use.")
        }

        val updatedCourse = existingCourse.copy(
            code = newCode,
            name = newName,
            credits = newCredits
        )
        // Memvalidasi ulang objek yang diperbarui
        Course(id = updatedCourse.id, code = updatedCourse.code, name = updatedCourse.name, credits = updatedCourse.credits)

        courseRepository.update(updatedCourse)
        return updatedCourse
    }

    suspend fun deleteCourse(id: CourseId): Boolean {
        return courseRepository.delete(id)
    }
}
