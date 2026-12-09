package no.novari.flyt.acos.discovery.gateway

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import no.novari.flyt.acos.OPEN_API_BEARER_AUTH_SCHEME
import no.novari.flyt.acos.discovery.gateway.model.acos.AcosFormDefinition
import no.novari.flyt.gateway.metadata.IntegrationMetadataProcessor
import no.novari.flyt.security.UrlPaths.EXTERNAL_API
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Metadata", description = "Receive ACOS form definitions as Flyt integration metadata.")
@SecurityRequirement(name = OPEN_API_BEARER_AUTH_SCHEME)
@RestController
@RequestMapping("$EXTERNAL_API/acos/metadata")
class AcosIntegrationMetadataController(
    private val acosFormDefinitionMapper: AcosFormDefinitionMapper,
    private val acosFormDefinitionValidator: AcosFormDefinitionValidator,
    private val integrationMetadataProcessor: IntegrationMetadataProcessor,
) {
    @Operation(
        summary = "Submit form definition",
        description = "Receives an ACOS form definition and publishes it as integration metadata in Flyt.",
        responses = [
            ApiResponse(responseCode = "202", description = "Form definition accepted.", content = [Content()]),
            ApiResponse(
                responseCode = "400",
                description = "Form definition could not be read.",
                content = [Content()],
            ),
            ApiResponse(
                responseCode = "401",
                description = "Missing or invalid bearer token, or a token from another client.",
                content = [Content()],
            ),
            ApiResponse(
                responseCode = "422",
                description = "Form definition was read but rejected by the validator.",
                content = [Content()],
            ),
        ],
    )
    @PostMapping
    fun postIntegrationMetadata(
        @RequestBody acosFormDefinition: AcosFormDefinition,
    ): ResponseEntity<Void> {
        return integrationMetadataProcessor.processIntegrationMetadata(
            incomingMetadata = acosFormDefinition,
            integrationMetadataMapper = acosFormDefinitionMapper,
            integrationMetadataValidator = acosFormDefinitionValidator,
        )
    }
}
