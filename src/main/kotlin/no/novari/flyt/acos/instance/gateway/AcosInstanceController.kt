package no.novari.flyt.acos.instance.gateway

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import no.novari.flyt.acos.OPEN_API_BEARER_AUTH_SCHEME
import no.novari.flyt.acos.instance.gateway.caseinfo.CaseInfoMappingService
import no.novari.flyt.acos.instance.gateway.model.acos.AcosInstance
import no.novari.flyt.acos.instance.gateway.model.caseinfo.CaseInfo
import no.novari.flyt.gateway.instance.InstanceProcessor
import no.novari.flyt.security.UrlPaths.EXTERNAL_API
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@Tag(name = "Instances", description = "Receive ACOS instances and retrieve case information.")
@SecurityRequirement(name = OPEN_API_BEARER_AUTH_SCHEME)
@RestController
@RequestMapping("$EXTERNAL_API/acos/instances")
class AcosInstanceController(
    private val instanceProcessor: InstanceProcessor<AcosInstance>,
    private val archiveCaseService: ArchiveCaseService,
    private val caseInfoMappingService: CaseInfoMappingService,
) {
    @Operation(
        summary = "Get case information",
        description = "Returns the archive case, case manager, administrative unit and status for an ACOS instance.",
        responses = [
            ApiResponse(responseCode = "200", description = "Case found."),
            ApiResponse(responseCode = "401", description = "Missing or invalid bearer token.", content = [Content()]),
            ApiResponse(
                responseCode = "403",
                description = "Source application is not authorized.",
                content = [Content()],
            ),
            ApiResponse(
                responseCode = "404",
                description = "No archived case: the instance is unknown, still in progress, or failed.",
                content = [Content()],
            ),
        ],
    )
    @GetMapping("{sourceApplicationInstanceId}/case-info")
    fun getInstanceCaseInfo(
        @Parameter(description = "The `metadata.instanceId` the instance was sent with.", example = "123456")
        @PathVariable sourceApplicationInstanceId: String,
    ): ResponseEntity<CaseInfo> {
        val caseInfo =
            archiveCaseService
                .getCaseForInstance(sourceApplicationInstanceId)
                ?.let { caseResource ->
                    caseInfoMappingService.toCaseInfo(sourceApplicationInstanceId, caseResource)
                }
                ?: throw ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Case with sourceApplicationInstanceId=$sourceApplicationInstanceId could not be found",
                )

        return ResponseEntity.ok(caseInfo)
    }

    @Operation(
        summary = "Submit instance",
        description = "Receives an ACOS instance with the form PDF and attachments, and maps it to a Flyt instance.",
        responses = [
            ApiResponse(responseCode = "202", description = "Instance accepted for processing.", content = [Content()]),
            ApiResponse(responseCode = "400", description = "Invalid instance payload."),
            ApiResponse(responseCode = "401", description = "Missing or invalid bearer token.", content = [Content()]),
            ApiResponse(
                responseCode = "403",
                description = "Source application is not authorized.",
                content = [Content()],
            ),
            ApiResponse(responseCode = "413", description = "Request is too large.", content = [Content()]),
            ApiResponse(
                responseCode = "422",
                description = "Instance was rejected: validation error, or no active integration for it.",
                content = [Content()],
            ),
            ApiResponse(
                responseCode = "500",
                description = "File upload or other system error. Send the instance again later.",
                content = [Content()],
            ),
        ],
    )
    @PostMapping
    fun postInstance(
        @Valid @RequestBody acosInstance: AcosInstance,
    ): ResponseEntity<Void> {
        return instanceProcessor.processInstance(acosInstance)
    }
}
