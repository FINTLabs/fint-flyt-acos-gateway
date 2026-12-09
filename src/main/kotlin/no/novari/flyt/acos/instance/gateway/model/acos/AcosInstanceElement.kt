package no.novari.flyt.acos.instance.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

@Schema(description = "Form value.")
class AcosInstanceElement(
    @field:Schema(description = "Element id from the form definition.", example = "1")
    @field:NotBlank
    val id: String,
    @field:Schema(description = "Value.", example = "01.01.2000")
    val value: String? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }
        if (other !is AcosInstanceElement) {
            return false
        }

        return id == other.id
    }

    override fun hashCode(): Int = id.hashCode()

    override fun toString(): String {
        return "AcosInstanceElement(id='$id', value=$value)"
    }
}
