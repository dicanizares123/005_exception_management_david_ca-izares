package com.pucetec.products.services

import com.pucetec.products.exceptions.ProductAlreadyExistsException
import com.pucetec.products.exceptions.ProductNotFoundException
import com.pucetec.products.models.entities.Product
import com.pucetec.products.repositories.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService (
    private val productRepository: ProductRepository

){
    // Tengo un almacen en el que solo puedo guardar 10 elementos de cada producto. Si intento guardar más debo enviar un error

    fun save (product: Product): Product{
        if (product.stock >= 10){
            throw Exception("Stock out of range")
        }

        if(productRepository.findByName(product.name) != null){
            throw ProductAlreadyExistsException("Product already exists")
        }
        return productRepository.save(product)


    }

    fun findById(id: Long): Product{
        return productRepository.findById(id).orElseThrow {
            ProductNotFoundException("Product with id $id not found")
        }
    }
}
