package no.novari.flyt.acos.discovery.gateway

import jakarta.validation.Validation
import no.novari.flyt.acos.discovery.gateway.model.acos.AcosFormDefinition
import no.novari.flyt.acos.discovery.gateway.model.acos.AcosFormElement
import no.novari.flyt.acos.discovery.gateway.model.acos.AcosFormMetadata
import no.novari.flyt.acos.discovery.gateway.model.acos.AcosFormStep
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class AcosFormDefinitionConstraintsTest {
    private val validator = Validation.buildDefaultValidatorFactory().validator

    @Test
    fun `validates nested steps and elements`() {
        val definition =
            AcosFormDefinition(
                metadata = AcosFormMetadata(formId = "AFK-1", formDisplayName = "Skjema", version = 1),
                steps =
                    listOf(
                        AcosFormStep(
                            displayName = "Steg",
                            elements =
                                listOf(
                                    AcosFormElement(
                                        id = "1",
                                        displayName = "Gruppe",
                                        type = "Group",
                                        elements = listOf(AcosFormElement(id = "2", displayName = "", type = "Text")),
                                    ),
                                ),
                        ),
                    ),
            )

        val paths = validator.validate(definition).map { it.propertyPath.toString() }

        assertThat(paths).containsExactly("steps[0].elements[0].elements[0].displayName")
    }
}
