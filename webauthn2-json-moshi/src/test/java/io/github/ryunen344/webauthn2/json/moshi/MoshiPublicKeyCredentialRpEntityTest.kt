package io.github.ryunen344.webauthn2.json.moshi

import com.google.common.truth.Truth.assertThat
import io.github.ryunen344.webauthn2.json.core.PublicKeyCredentialRpEntity
import io.github.ryunen344.webauthn2.json.core.PublicKeyCredentialRpEntityTest
import io.github.ryunen344.webauthn2.json.core.test.runJsonTest
import io.github.ryunen344.webauthn2.json.core.test.truth.assertJson
import org.junit.Test

class MoshiPublicKeyCredentialRpEntityTest : PublicKeyCredentialRpEntityTest() {
    @Test
    override fun testSerialize_givenId_thenSuccess() = runJsonTest("PublicKeyCredentialRpEntity-id.json") {
        val adapter = MoshiUtil.adapter(PublicKeyCredentialRpEntity::class)
        val actual = adapter.toJson(id)
        assertJson(actual).isEquivalentTo(it)
    }

    @Test
    override fun testSerialize_givenNullId_thenSuccess() = runJsonTest("PublicKeyCredentialRpEntity-empty-id.json") {
        val adapter = MoshiUtil.adapter(PublicKeyCredentialRpEntity::class)
        val actual = adapter.toJson(emptyId)
        assertJson(actual).isEquivalentTo(it)
    }

    @Test
    override fun testDeserialize_givenId_thenSuccess() = runJsonTest("PublicKeyCredentialRpEntity-id.json") {
        val adapter = MoshiUtil.adapter(PublicKeyCredentialRpEntity::class)
        val actual = adapter.fromJson(it)
        assertThat(actual).isEqualTo(id)
    }

    @Test
    override fun testDeserialize_givenNullId_thenSuccess() = runJsonTest("PublicKeyCredentialRpEntity-empty-id.json") {
        val adapter = MoshiUtil.adapter(PublicKeyCredentialRpEntity::class)
        val actual = adapter.fromJson(it)
        assertThat(actual).isEqualTo(emptyId)
    }
}
