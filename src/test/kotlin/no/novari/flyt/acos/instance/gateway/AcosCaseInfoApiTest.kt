package no.novari.flyt.acos.instance.gateway

import no.novari.flyt.gateway.instance.HistoryClient
import no.novari.flyt.gateway.instance.error.GlobalExceptionHandler
import org.hamcrest.Matchers.startsWith
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.springframework.http.MediaType
import org.springframework.test.web.client.MockRestServiceServer
import org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo
import org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.setup.MockMvcBuilders
import org.springframework.web.client.RestClient
import tools.jackson.module.kotlin.jacksonObjectMapper

/** The controller with the gateway's advice and the starter's, and a real ArchiveGatewayClient. */
class AcosCaseInfoApiTest {
    private val archiveBuilder = RestClient.builder().baseUrl("http://archive-gateway")
    private val archive = MockRestServiceServer.bindTo(archiveBuilder).build()
    private val historyClient = mock<HistoryClient> { on { getArchiveInstanceId(any(), any()) } doReturn "2026/1" }
    private val mvc =
        MockMvcBuilders
            .standaloneSetup(
                AcosInstanceController(
                    mock(),
                    ArchiveCaseService(historyClient, ArchiveGatewayClient(archiveBuilder.build())),
                    mock(),
                ),
            ).setControllerAdvice(InvalidInstanceRequestAdvice(jacksonObjectMapper()), GlobalExceptionHandler())
            .build()

    @Test
    fun `a case archive-gateway sends that cannot be read gives 502, not 400`() {
        archive
            .expect(requestTo("http://archive-gateway/arkiv/saker?archiveInstanceId=2026%2F1"))
            .andRespond(withSuccess("[]", MediaType.APPLICATION_JSON))

        mvc
            .perform(get("/api/acos/instances/k3f9q2/case-info"))
            .andExpect(status().isBadGateway)
            .andExpect(jsonPath("$.message").value("Could not look up the case in the archive. Try again later."))

        archive.verify()
    }

    @Test
    fun `invalid JSON keeps the explaining 400`() {
        mvc
            .perform(post("/api/acos/instances").contentType(MediaType.APPLICATION_JSON).content("{"))
            .andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.message").value(startsWith("Invalid JSON at line 1")))
    }
}
