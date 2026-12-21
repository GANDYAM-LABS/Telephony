package com.shounakmulay.telephony.sms

/**
 * Body of a multipart SMS: the parts joined exactly as received, the way
 * Android itself stores the message in the inbox.
 *
 * Nothing is trimmed. A part may start or end with a space or a line break
 * that belongs to the message; trimming each part glued two words together
 * at every part boundary ("ID de transaction" + " est" became
 * "ID de transactionest"). See shounakmulay/Telephony#181.
 *
 * A missing part body counts as empty.
 */
internal fun joinMessageParts(parts: List<String?>): String =
    parts.joinToString(separator = "") { it.orEmpty() }
