package com.acme.cctvviewer

import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import java.security.MessageDigest
import java.util.UUID

/**
 * RFC 7616 MD5 digest auth — the scheme actually used by Hikvision, Dahua,
 * Axis and most embedded camera web UIs.
 */
class DigestAuthenticator(
    private val user: String,
    private val pass: String
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        if (response.priorResponse != null) return null   // one retry only
        val challenge = response.headers("WWW-Authenticate")
            .firstOrNull { it.trimStart().startsWith("Digest", true) } ?: return null

        val p = parseParams(challenge)
        val realm = p["realm"] ?: return null
        val nonce = p["nonce"] ?: return null
        val opaque = p["opaque"]
        val qop = p["qop"]
            ?.split(',')
            ?.map { it.trim() }
            ?.firstOrNull { it.equals("auth", true) }

        val nc = "00000001
