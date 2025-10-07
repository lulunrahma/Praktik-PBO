package com.academic.infrastructure.repository

import com.academic.domain.Student
import com.academic.domain.StudentId
import com.academic.interfaces.repository.StudentRepository
import java.util.concurrent.ConcurrentHashMap

// KORELASI Desain: Infrastructure Layer & Thread Safety
// Ini adalah implementasi konkret dari `StudentRepository`. Ia menggunakan `ConcurrentHashMap`
// untuk memastikan operasi CRUD dasar aman untuk diakses dari beberapa coroutine secara bersamaan.
class InMemoryStudentRepository : StudentRepository {
    private val students = ConcurrentHashMap<StudentId, Student>()

    override suspend fun save(student: Student) {
        students[student.id] = student
    }

    override suspend fun findById(id: StudentId): Student? {
        return students[id]
    }

    override suspend fun findByEmail(email: String): Student? {
        return students.values.find { it.email == email }
    }

    override suspend fun findAll(): List<Student> {
        return students.values.toList()
    }

    override suspend fun update(student: Student) {
        students[student.id] = student
    }

    override suspend fun delete(id: StudentId): Boolean {
        return students.remove(id)!= null
    }
}