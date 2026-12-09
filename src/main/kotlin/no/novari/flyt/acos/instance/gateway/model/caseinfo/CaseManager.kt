package no.novari.flyt.acos.instance.gateway.model.caseinfo

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Case manager.")
data class CaseManager(
    @field:Schema(description = "First name.", example = "Kari")
    val firstName: String?,
    @field:Schema(description = "Middle name.")
    val middleName: String?,
    @field:Schema(description = "Last name.", example = "Nordmann")
    val lastName: String?,
    @field:Schema(description = "Email address.", example = "kari.nordmann@example.com")
    val email: String?,
    @field:Schema(description = "Phone number.", example = "99887766")
    val phone: String?,
)
