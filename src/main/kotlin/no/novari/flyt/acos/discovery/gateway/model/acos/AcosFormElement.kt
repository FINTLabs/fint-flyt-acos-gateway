package no.novari.flyt.acos.discovery.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank

@Schema(description = "Form element. Elements of type `Group` contain nested elements; other elements need an `id`.")
data class AcosFormElement(
    @field:Schema(description = "Element id. Instances send values under this id.", example = "1")
    val id: String? = null,
    @field:Schema(description = "Element name shown in Flyt.", example = "Fødselsdato")
    @field:NotBlank
    val displayName: String? = null,
    @field:Schema(description = "Element type, such as `Group`, `Text` or `NumberBox`.", example = "NumberBox")
    @field:NotBlank
    val type: String? = null,
    @field:Schema(description = "Nested elements, for `Group` elements.")
    val elements: List<@Valid AcosFormElement>? = null,
)
