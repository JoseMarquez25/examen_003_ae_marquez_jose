package com.examen.inventory_config_service.controllers

import com.examen.inventory_config_service.exceptions.UnauthorizedActionException
import com.examen.inventory_config_service.mappers.InventoryRuleMapper
import com.examen.inventory_config_service.models.requests.InventoryRuleRequest
import com.examen.inventory_config_service.services.InventoryRuleService
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.Authentication
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping
class InventoryRuleController(
    private val service: InventoryRuleService
) {
    @GetMapping("/public/health")
    fun health() = mapOf("status" to "OK", "timestamp" to System.currentTimeMillis())

    @GetMapping("/api/rules")
    fun list() = service.listAll().map { InventoryRuleMapper.toResponse(it) }

    @GetMapping("/api/rules/{id}")
    fun get(@PathVariable id: Long) = InventoryRuleMapper.toResponse(service.getById(id))

    @PostMapping("/api/rules")
    @PreAuthorize("hasRole('ADMIN')")
    fun create(@RequestBody req: InventoryRuleRequest, authentication: Authentication) =
        InventoryRuleMapper.toResponse(service.create(req, extractUserId(authentication)))

    @PutMapping("/api/rules/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    fun update(@PathVariable id: Long, @RequestBody req: InventoryRuleRequest, authentication: Authentication) =
        InventoryRuleMapper.toResponse(service.update(id, req, extractUserId(authentication)))

    @PatchMapping("/api/rules/{id}/toggle")
    @PreAuthorize("hasRole('ADMIN')")
    fun toggle(@PathVariable id: Long, authentication: Authentication) =
        InventoryRuleMapper.toResponse(service.toggle(id, extractUserId(authentication)))

    private fun extractUserId(auth: Authentication): String {
        val jwt = auth.principal as Jwt
        return jwt.claims["sub"]?.toString() ?: throw UnauthorizedActionException("Missing sub claim")
    }
}
