package no.novari.flyt.acos.discovery.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank

@Schema(description = "Step in the form.")
data class AcosFormStep(
    @field:Schema(description = "Step name shown in Flyt.", example = "Person med valg")
    @field:NotBlank
    val displayName: String? = null,
    @field:Schema(description = "Form elements in the step.")
    val elements: List<@Valid AcosFormElement>? = null,
)
