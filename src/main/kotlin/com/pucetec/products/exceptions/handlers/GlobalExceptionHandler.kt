package com.pucetec.products.exceptions.handlers

import com.pucetec.products.exceptions.ProductNotFoundException
import com.pucetec.products.exceptions.StockOutOfRangerException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import  org.springframework.web.bind.annotation.RestControllerAdvice
@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(StockOutOfRangerException::class)
    fun handleStockOutOfRangeException(ex: StockOutOfRangerException): ResponseEntity<ErrorResponse> {
        val body = ErrorResponse(ex.message ?: "Bad request")
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
        // Alternativa: return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
    }

    @ExceptionHandler(ProductNotFoundException::class)
    fun handleProductNotFoundException(ex: ProductNotFoundException): ResponseEntity<ErrorResponse> {
        val body = ErrorResponse(ex.message ?: "Product not found")
        return ResponseEntity(body, HttpStatus.NOT_FOUND)
    }
}