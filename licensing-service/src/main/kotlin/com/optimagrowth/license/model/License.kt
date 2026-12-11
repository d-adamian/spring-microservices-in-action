package com.optimagrowth.license.model

data class License(
    val id: Int?,
    val licenseId: String,
    val description: String,
    var organizationId: String,
    val productName: String,
    val licenseType: String
)