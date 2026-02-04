package com.examen.inventory_config_service.models.requests

data class InventoryRuleRequest(
    val name: String,
    val description: String?,
    val isActive: Boolean
)