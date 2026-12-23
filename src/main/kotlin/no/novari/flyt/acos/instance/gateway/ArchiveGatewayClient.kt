package no.novari.flyt.acos.instance.gateway

import io.github.oshai.kotlinlogging.KotlinLogging
import no.novari.fint.model.resource.arkiv.noark.SakResource
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException
import org.springframework.web.client.RestClient
import org.springframework.web.client.RestClientException
import org.springframework.web.client.RestClientResponseException
import org.springframework.web.client.body
import org.springframework.web.server.ResponseStatusException

/**
 * Client for the internal client API in fint-flyt-archive-gateway.
 *
 * Returns `null` on 404.
 */
@Service
class ArchiveGatewayClient(
    @param:Qualifier("archiveGatewayRestClient")
    private val restClient: RestClient,
) {
    fun getCaseWithFilteredJournalposts(archiveInstanceId: String): SakResource? =
        try {
            restClient
                .get()
                .uri { builder ->
                    builder
                        .path("/arkiv/saker")
                        .queryParam("archiveInstanceId", "{archiveInstanceId}")
                        .build(archiveInstanceId)
                }.retrieve()
                .body<SakResource>()
        } catch (_: HttpClientErrorException.NotFound) {
            null
        } catch (ex: RestClientException) {
            // A 4xx is our own mistake, so it stays a 500. Archive-gateway failing or not answering is a 502.
            if (ex is RestClientResponseException && ex.statusCode.is4xxClientError) throw ex
            log.warn(ex) { "Could not look up the case in archive-gateway" }
            throw ResponseStatusException(HttpStatus.BAD_GATEWAY, BAD_GATEWAY_MESSAGE, ex)
        }

    private companion object {
        private val log = KotlinLogging.logger {}
        private const val BAD_GATEWAY_MESSAGE = "Could not look up the case in the archive. Try again later."
    }
}
