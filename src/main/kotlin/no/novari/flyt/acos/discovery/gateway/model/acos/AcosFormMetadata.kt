package no.novari.flyt.acos.discovery.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

@Schema(description = "Metadata that identifies an ACOS form.")
data class AcosFormMetadata(
    @field:Schema(
        description = "ACOS form id. Used as source application integration id in Flyt.",
        example = "Test0488",
    )
    @field:NotBlank
    val formId: String? = null,
    @field:Schema(description = "Form name.", example = "Test integration")
    @field:NotBlank
    val formDisplayName: String? = null,
    @field:Schema(description = "Link to the form in ACOS.", example = "https://edit.acos.com?formid=test0488")
    val formUri: String? = null,
    @field:Schema(description = "Form version.", example = "1")
    @field:NotNull
    val version: Long? = null,
)
