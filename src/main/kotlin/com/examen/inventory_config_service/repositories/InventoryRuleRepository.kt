package com.examen.inventory_config_service.repositories

import InventoryRule
import org.springframework.data.jpa.repository.JpaRepository

interface InventoryRuleRepository : JpaRepository<InventoryRule, Long> {
    fun findByIsActiveTrue(): List<InventoryRule>
    fun findByNameContaining(name: String): List<InventoryRule>
}