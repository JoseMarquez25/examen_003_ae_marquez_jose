package com.examen.inventory_config_service.services

import InventoryRule
import com.examen.inventory_config_service.exceptions.NotFoundException
import com.examen.inventory_config_service.exceptions.UnauthorizedActionException
import com.examen.inventory_config_service.mappers.InventoryRuleMapper
import com.examen.inventory_config_service.models.requests.InventoryRuleRequest
import com.examen.inventory_config_service.repositories.InventoryRuleRepository
import org.springframework.stereotype.Service

@Service
class InventoryRuleService(
    private val repository: InventoryRuleRepository
) {
    fun listAll(): List<InventoryRule> = repository.findAll()

    fun getById(id: Long): InventoryRule =
        repository.findById(id).orElseThrow { NotFoundException("Rule $id not found") }

    fun create(req: InventoryRuleRequest, userId: String): InventoryRule {
        if (userId.isBlank()) throw UnauthorizedActionException("Missing userId in token")
        return repository.save(InventoryRuleMapper.toEntity(req, userId))
    }

    fun update(id: Long, req: InventoryRuleRequest, userId: String): InventoryRule {
        val rule = getById(id)
        val updated = rule.copy(
            name = req.name,
            description = req.description,
            isActive = req.isActive,
            updatedBy = userId,
            updatedAt = java.time.LocalDateTime.now()
        )
        return repository.save(updated)
    }

    fun toggle(id: Long, userId: String): InventoryRule {
        val rule = getById(id)
        rule.isActive = !rule.isActive
        rule.updatedBy = userId
        rule.updatedAt = java.time.LocalDateTime.now()
        return repository.save(rule)
    }
}
