package no.novari.flyt.acos.instance.gateway.model.caseinfo

import com.fasterxml.jackson.annotation.JsonProperty
import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Archive case for an ACOS instance.")
data class CaseInfo(
    @field:Schema(description = "ACOS instance id.", example = "123456")
    @field:JsonProperty("instanceId")
    val sourceApplicationInstanceId: String,
    @field:Schema(description = "Archive case id.", example = "2026/456")
    val archiveCaseId: String?,
    @field:Schema(description = "Case manager.")
    val caseManager: CaseManager?,
    @field:Schema(description = "Administrative unit.")
    val administrativeUnit: AdministrativeUnit?,
    @field:Schema(description = "Case status.")
    val status: CaseStatus?,
)
