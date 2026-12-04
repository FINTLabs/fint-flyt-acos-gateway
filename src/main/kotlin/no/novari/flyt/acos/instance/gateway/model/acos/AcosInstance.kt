package no.novari.flyt.acos.instance.gateway.model.acos

import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import no.novari.flyt.gateway.instance.validation.constraints.ValidBase64

data class AcosInstance(
    @field:NotNull
    @field:Valid
    val metadata: AcosInstanceMetadata,
    @field:NotEmpty
    val elements: List<
        @NotNull @Valid
        AcosInstanceElement,
    >,
    @field:NotBlank
    @field:ValidBase64
    val formPdfBase64: String,
    val documents: List<
        @NotNull @Valid
        AcosDocument,
    > = emptyList(),
)
