package no.novari.flyt.acos.discovery.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank

@Schema(description = "Saved values in the form.")
data class AcosFormSavedValues(
    @field:Schema(description = "Name shown in Flyt.", example = "SavedValues")
    @field:NotBlank
    val displayName: String? = null,
    @field:Schema(description = "Form elements.")
    val elements: List<@Valid AcosFormElement>? = null,
)
