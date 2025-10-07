package com.academic.domain

// KORELASI Desain: Custom Exceptions
// Mendefinisikan exception spesifik domain membuat penanganan error lebih jelas dan terstruktur.
// Lapisan presentasi dapat menangkap exception ini dan memetakannya ke kode status HTTP yang sesuai.

class ValidationException(message: String) : IllegalArgumentException(message)
class NotFoundException(resource: String, id: String) : Exception("$resource with ID '$id' not found.")
class AlreadyExistsException(message: String) : Exception(message)
class BusinessRuleException(message: String) : Exception(message)
