package com.um.rainguard.aitriage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GeminiReasonTest {
    @Test
    public void saysWhyGeminiRefused() {
        assertTrue(GeminiAiTriageClient.reason(429).contains("free limit"));
        assertTrue(GeminiAiTriageClient.reason(403).contains("key"));
        assertTrue(GeminiAiTriageClient.reason(404).contains("model"));
        assertTrue(GeminiAiTriageClient.reason(503).contains("busy"));
    }

    @Test
    public void privacyFilterKeepsTheReason() {
        String reason = GeminiAiTriageClient.reason(429);
        assertEquals(reason, AiTriagePrivacy.redact(reason));
    }
}
