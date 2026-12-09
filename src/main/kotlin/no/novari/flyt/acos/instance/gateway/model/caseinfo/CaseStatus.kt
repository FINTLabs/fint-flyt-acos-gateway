package no.novari.flyt.acos.instance.gateway.model.caseinfo

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Case status.")
data class CaseStatus(
    @field:Schema(description = "Name.", example = "Under behandling")
    val name: String?,
    @field:Schema(description = "Code.", example = "B")
    val code: String?,
)
