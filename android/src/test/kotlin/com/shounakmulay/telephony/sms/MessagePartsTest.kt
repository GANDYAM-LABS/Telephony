package com.shounakmulay.telephony.sms

import org.junit.Assert.assertEquals
import org.junit.Test

class MessagePartsTest {

    @Test
    fun keepsTheSpaceThatStartsAPart() {
        val parts = listOf(
            "Vous avez recu un paiement de 5000 FCFA. ID de transaction",
            " est 123456789. Merci."
        )
        assertEquals(
            "Vous avez recu un paiement de 5000 FCFA. ID de transaction est 123456789. Merci.",
            joinMessageParts(parts)
        )
    }

    @Test
    fun keepsTheSpaceThatEndsAPart() {
        val parts = listOf("Date: 21/12/2026 20:42 ", "Ref: ABC123XYZ", " Solde: 1000 ")
        assertEquals(
            "Date: 21/12/2026 20:42 Ref: ABC123XYZ Solde: 1000 ",
            joinMessageParts(parts)
        )
    }

    @Test
    fun keepsLineBreaksAtTheJoin() {
        val parts = listOf("Date: 21/12/2026 20:42", "\nRef: ABC123XYZ")
        assertEquals("Date: 21/12/2026 20:42\nRef: ABC123XYZ", joinMessageParts(parts))
    }

    @Test
    fun singlePartIsUnchanged() {
        assertEquals("  un seul morceau  ", joinMessageParts(listOf("  un seul morceau  ")))
    }

    @Test
    fun missingPartBodyCountsAsEmpty() {
        assertEquals("debut fin", joinMessageParts(listOf("debut ", null, "fin")))
    }
}
