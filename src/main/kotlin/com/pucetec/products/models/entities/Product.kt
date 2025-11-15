package com.pucetec.products.models.entities

import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.Column



@Entity
@Table(name = "products")
class Product (
    val name: String,
    val price: Double,
    val stock: Long,
    @Column(name = "is_active")
    val isActivate: Boolean
    ): BaseEntity()