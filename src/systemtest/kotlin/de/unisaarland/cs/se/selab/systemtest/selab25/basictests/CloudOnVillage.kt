package de.unisaarland.cs.se.selab.systemtest.selab25.basictests

import de.unisaarland.cs.se.selab.systemtest.selab25.utils.ExampleSystemTestExtension

/**
 * Test for a broken machine incident
 */
class CloudOnVillage : ExampleSystemTestExtension() {
    override val name = "CloudCreationCity"
    override val description = "CloudCreationCity"

    override val farms = "example/cloudOnVillage/farms_simple.json"
    override val scenario = "example/cloudOnVillage/scenario_empty.json"
    override val map = "example/cloudOnVillage/oneVillagemap.json"

    override val logLevel = "DEBUG"
    override val maxTicks = 1
    override val startYearTick = 21

    override suspend fun run() {
        assertNextLine("[INFO] Initialization Info: oneVillagemap.json successfully parsed and validated.")
        assertNextLine("[INFO] Initialization Info: farms_simple.json successfully parsed and validated.")
        assertNextLine("[INFO] Initialization Info: scenario_empty.json successfully parsed and validated.")
    }
}
