package com.kanbanvision.domain.model

import com.kanbanvision.domain.model.kanban.AbilityName
import com.kanbanvision.domain.model.kanban.Board
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BoardCardPlacementBehaviorTest {
    @Test
    fun `given board with several steps when adding card to a later step then only that step receives it`() {
        val board =
            Board
                .create(name = "Flow")
                .withStep(name = "Analysis", requiredAbility = AbilityName.PRODUCT_MANAGER)
                .withStep(name = "Development", requiredAbility = AbilityName.DEVELOPER)
        val development = board.steps.last().id

        val updated = board.withCard(step = development, title = "Build API")

        assertTrue(
            updated.steps
                .first()
                .cards
                .isEmpty(),
        )
        assertEquals(
            listOf("Build API"),
            updated.steps
                .last()
                .cards
                .map { it.title.value },
        )
        assertEquals(
            development,
            updated.steps
                .last()
                .cards
                .single()
                .step,
        )
    }
}
