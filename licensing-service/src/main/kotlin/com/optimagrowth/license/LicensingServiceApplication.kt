package com.optimagrowth.license

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.context.support.ResourceBundleMessageSource
import org.springframework.web.servlet.LocaleResolver
import org.springframework.web.servlet.i18n.SessionLocaleResolver
import java.util.*

@SpringBootApplication
class LicensingServiceApplication {
    @Bean
    fun localeResolver(): LocaleResolver {
        val localeResolver = SessionLocaleResolver()
        localeResolver.setDefaultLocale(Locale.US)
        return localeResolver
    }

    @Bean
    fun messageSource(): ResourceBundleMessageSource {
        val messageSource = ResourceBundleMessageSource()
        @Suppress("UsePropertyAccessSyntax") messageSource.setUseCodeAsDefaultMessage(true)
        messageSource.setBasename("messages")
        return messageSource
    }

}

fun main(args: Array<String>) {
    runApplication<LicensingServiceApplication>(*args)
}
