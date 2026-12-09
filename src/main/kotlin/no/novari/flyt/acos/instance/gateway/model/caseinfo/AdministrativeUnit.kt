package no.novari.flyt.acos.instance.gateway.model.caseinfo

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Administrative unit.")
data class AdministrativeUnit(
    @field:Schema(description = "Name.", example = "Seksjon for opplæring")
    val name: String?,
)
