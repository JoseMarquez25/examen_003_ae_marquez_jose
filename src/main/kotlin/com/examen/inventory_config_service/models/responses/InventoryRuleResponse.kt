package com.examen.inventory_config_service.models.responses

data class InventoryRuleResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val isActive: Boolean,
    val updatedBy: String,
    val createdAt: String,
    val updatedAt: String
)