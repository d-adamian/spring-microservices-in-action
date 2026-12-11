package com.optimagrowth.license.controller

import com.optimagrowth.license.model.License
import com.optimagrowth.license.service.LicenseService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("v1/organization/{organizationId}/license")
class LicenseController(private val licenseService: LicenseService) {
    @GetMapping("/{licenseId}")
    fun getLicense(
        @PathVariable("licenseId") licenseId: String, @PathVariable organizationId: String,
    ): ResponseEntity<License> {
        val license = licenseService.getLicense(licenseId, organizationId)
        return ResponseEntity.ok(license)
    }

    @PutMapping
    fun updateLicense(
        @PathVariable("organizationId") organizationId: String,
        @RequestBody request: License,
        @RequestHeader("Accept-Language", required = false) locale: Locale?
    ): ResponseEntity<String> {
        val response = licenseService.updateLicense(request, organizationId, locale)
        return ResponseEntity.ok(response)
    }

    @PostMapping
    fun createLicense(
        @PathVariable("organizationId") organizationId: String,
        @RequestBody request: License,
        @RequestHeader("Accept-Language", required = false) locale: Locale?
    ): ResponseEntity<String> {
        val response = licenseService.createLicense(request, organizationId, locale)
        return ResponseEntity.ok(response)
    }

    @DeleteMapping("/{licenseId}")
    fun deleteLicense(
        @PathVariable("organizationId") organizationId: String,
        @PathVariable("licenseId") licenseId: String,
        @RequestHeader("Accept-Language", required = false) locale: Locale?
    ): ResponseEntity<String> {
        val response = licenseService.deleteLicense(licenseId, organizationId, locale)
        return ResponseEntity.ok(response)
    }
}