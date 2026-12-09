package no.novari.flyt.acos.discovery.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull

@Schema(description = "ACOS form definition that is mapped to Flyt integration metadata.")
data class AcosFormDefinition(
    @field:Schema(description = "Form metadata.")
    @field:NotNull
    @field:Valid
    val metadata: AcosFormMetadata? = null,
    @field:Schema(description = "Saved values: form elements filled in by logic in the form.")
    @field:Valid
    val savedValues: AcosFormSavedValues? = null,
    @field:Schema(description = "Form steps with their elements.")
    val steps: List<@Valid AcosFormStep>? = null,
)
