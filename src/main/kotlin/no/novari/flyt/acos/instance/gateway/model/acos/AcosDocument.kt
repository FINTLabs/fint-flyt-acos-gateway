package no.novari.flyt.acos.instance.gateway.model.acos

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import no.novari.flyt.gateway.instance.validation.constraints.ValidBase64
import org.springframework.http.MediaType

@Schema(description = "Attachment with Base64 content.")
data class AcosDocument(
    @field:Schema(description = "File name.", example = "vedlegg.pdf")
    @field:NotBlank
    val name: String,
    @field:Schema(description = "Media type of the file.", example = "application/pdf", type = "string")
    @field:NotNull
    val type: MediaType,
    @field:Schema(description = "Encoding of the file.", example = "UTF-8")
    val encoding: String? = null,
    @field:Schema(description = "File content, Base64-encoded.", example = "JVBERi0xLjQK")
    @field:NotNull
    @field:ValidBase64
    val base64: String,
)
