package com.academic.interfaces.repository

import com.academic.domain.CourseId
import com.academic.domain.Enrollment
import com.academic.domain.EnrollmentId
import com.academic.domain.StudentId

interface EnrollmentRepository {
    suspend fun save(enrollment: Enrollment)
    suspend fun findById(id: EnrollmentId): Enrollment?
    suspend fun findByStudentAndCourse(studentId: StudentId, courseId: CourseId): Enrollment?
    suspend fun findByStudentId(studentId: StudentId): List<Enrollment>
    suspend fun delete(id: EnrollmentId): Boolean
}
