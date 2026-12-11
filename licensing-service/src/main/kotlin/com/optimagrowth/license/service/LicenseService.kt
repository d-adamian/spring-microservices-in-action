package com.optimagrowth.license.service

import com.optimagrowth.license.model.License
import org.springframework.context.MessageSource
import org.springframework.stereotype.Service
import java.util.Locale
import kotlin.random.Random

@Service
class LicenseService(private val messages: MessageSource) {

    // getLicense method
    fun getLicense(licenseId: String, organizationId: String): License {
        val id = Random.nextInt()
        return License(
            id = id,
            licenseId = licenseId,
            description = "Software product",
            organizationId = organizationId,
            productName = "Ostock",
            licenseType = "full"
        )
    }

    fun createLicense(license: License?, organizationId: String, locale: Locale?): String? {
        if (license != null) {
            license.organizationId = organizationId
            return messages.getMessage("license.create.message", arrayOf(license.licenseId), locale)
        }
        return null
    }

    fun updateLicense(license: License?, organizationId: String, locale: Locale?): String? {
        if (license != null) {
            license.organizationId = organizationId
            return messages.getMessage("license.update.message", arrayOf(license.licenseId), locale)
        }
        return null
    }

    fun deleteLicense(licenseId: String, organizationId: String, locale: Locale?): String? {
        return messages.getMessage("license.delete.message", arrayOf(licenseId, organizationId), locale)
    }
}