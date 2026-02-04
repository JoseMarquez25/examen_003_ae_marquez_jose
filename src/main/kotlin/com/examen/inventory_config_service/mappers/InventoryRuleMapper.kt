package com.examen.inventory_config_service.mappers

import InventoryRule
import com.examen.inventory_config_service.models.requests.InventoryRuleRequest
import com.examen.inventory_config_service.models.responses.InventoryRuleResponse

object InventoryRuleMapper {
    fun toEntity(req: InventoryRuleRequest, userId: String) = InventoryRule(
        name = req.name,
        description = req.description,
        isActive = req.isActive,
        updatedBy = userId
    )

    fun toResponse(entity: InventoryRule) = InventoryRuleResponse(
        id = entity.id,
        name = entity.name,
        description = entity.description,
        isActive = entity.isActive,
        updatedBy = entity.updatedBy,
        createdAt = entity.createdAt.toString(),
        updatedAt = entity.updatedAt.toString()
    )
}