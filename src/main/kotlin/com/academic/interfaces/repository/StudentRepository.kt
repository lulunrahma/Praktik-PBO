package com.academic.interfaces.repository

import com.academic.domain.Student
import com.academic.domain.StudentId

// KORELASI OOP: Abstraksi
// Interface ini adalah kontrak. Ia mendefinisikan *apa* yang bisa dilakukan oleh sebuah
// student repository (misalnya, menyimpan, mencari), tetapi tidak *bagaimana* caranya.
// Ini memisahkan logika bisnis dari detail penyimpanan data.
interface StudentRepository {
    suspend fun save(student: Student)
    suspend fun findById(id: StudentId): Student?
    suspend fun findByEmail(email: String): Student?
    suspend fun findAll(): List<Student>
    suspend fun update(student: Student)
    suspend fun delete(id: StudentId): Boolean
}
