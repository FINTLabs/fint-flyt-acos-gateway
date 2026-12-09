package no.novari.flyt.acos.instance.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import no.novari.flyt.gateway.instance.validation.constraints.ValidBase64

@Schema(description = "ACOS instance that is mapped to a Flyt instance.")
data class AcosInstance(
    @field:Schema(description = "Instance metadata.")
    @field:NotNull
    @field:Valid
    val metadata: AcosInstanceMetadata,
    @field:Schema(description = "Form values. Values with the same `id` are joined with line breaks.")
    @field:NotEmpty
    val elements: List<
        @NotNull @Valid
        AcosInstanceElement,
    >,
    @field:Schema(description = "The filled-in form as PDF, Base64-encoded.", example = "JVBERi0xLjQK")
    @field:NotBlank
    @field:ValidBase64
    val formPdfBase64: String,
    @field:Schema(description = "Attachments.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    val documents: List<
        @NotNull @Valid
        AcosDocument,
    > = emptyList(),
)
