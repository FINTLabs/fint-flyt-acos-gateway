package no.novari.flyt.acos.instance.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

@Schema(description = "Metadata that identifies an ACOS instance.")
data class AcosInstanceMetadata(
    @field:Schema(description = "ACOS form id, as in the form definition.", example = "Test0488")
    @field:NotBlank
    val formId: String,
    @field:Schema(description = "ACOS instance id. Used as source application instance id in Flyt.", example = "123456")
    @field:NotBlank
    val instanceId: String,
    @field:Schema(description = "Link to the instance in ACOS.")
    val instanceUri: String? = null,
)
