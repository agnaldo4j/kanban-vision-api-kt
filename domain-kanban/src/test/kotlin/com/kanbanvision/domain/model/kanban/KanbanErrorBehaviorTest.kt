package com.kanbanvision.domain.model.kanban

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class KanbanErrorBehaviorTest {
    @Test
    fun `given each kanban error variant when created then payload is preserved`() {
        val board = KanbanError.BoardNotFound(id = "b-1")
        val card = KanbanError.CardNotFound(id = "c-1")
        val step = KanbanError.StepNotFound(id = "s-1")
        val org = KanbanError.OrganizationNotFound(id = "o-1")

        assertIs<KanbanError.BoardNotFound>(board)
        assertEquals("b-1", board.id)
        assertEquals("c-1", card.id)
        assertEquals("s-1", step.id)
        assertEquals("o-1", org.id)
    }

    @Test
    fun `given each guard violation variant when created then the identifiers it names are preserved`() {
        val duplicate = KanbanError.DuplicateStepName(name = "Dev")
        val cannotExecute = KanbanError.WorkerCannotExecuteStep(workerId = "w-1", stepId = "s-1")
        val alreadyAssigned = KanbanError.WorkerAlreadyAssigned(workerId = "w-2")
        val notInProgress = KanbanError.CardNotInProgress(cardId = "c-1")
        val notBlocked = KanbanError.CardNotBlocked(cardId = "c-2")

        assertEquals("Dev", duplicate.name)
        assertEquals("w-1", cannotExecute.workerId)
        assertEquals("s-1", cannotExecute.stepId)
        assertEquals("w-2", alreadyAssigned.workerId)
        assertEquals("c-1", notInProgress.cardId)
        assertEquals("c-2", notBlocked.cardId)
    }
}
