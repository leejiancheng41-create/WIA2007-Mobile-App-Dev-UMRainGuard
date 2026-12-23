package com.um.rainguard.aitriage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.um.rainguard.data.model.AiTriage;
import com.um.rainguard.data.model.Report;
import com.um.rainguard.data.model.ReportCategory;
import com.um.rainguard.data.model.Severity;
import com.um.rainguard.utils.UIUtils;

import org.junit.Test;

import java.util.Collections;

/** The three findings of the manual regression report of 23 December 2026. */
public class TriageWordingTest {
    private static AiTriage triage(ReportCategory category, String place, String description) {
        Report report = new Report();
        report.locationName = place;
        report.description = description;
        report.category = category;
        report.severity = Severity.MEDIUM;
        return new AiTriageService(new DemoAiTriageClient())
                .triageReport(report, Collections.<String>emptyList());
    }

    private static boolean mismatch(String place, String description) {
        return triage(ReportCategory.OTHER, place, description).summary.contains("Location mismatch");
    }

    @Test
    public void peopleAreNotPlaces() {
        String library = "Main Library back entrance";
        assertFalse(mismatch(library, "The engineering team confirmed the entrance is not completely blocked"));
        assertFalse(mismatch(library, "Engineering students found a puddle here"));
        assertFalse(mismatch("KK8 walkway to bus stop", "The library staff told me about this puddle"));
        assertFalse(mismatch(library, "KK8 residents reported this puddle"));
    }

    @Test
    public void realPlacesStillWarn() {
        String library = "Main Library back entrance";
        assertTrue(mismatch(library, "Puddle in front of the Faculty of Engineering"));
        assertTrue(mismatch(library, "Puddle beside the engineering building"));
        assertTrue(mismatch("KK8 walkway to bus stop", "The library staff saw a puddle at the main library"));
    }

    @Test
    public void lockedGateAsksForAnAccessCheck() {
        String text = "A locked metal gate completely blocks the entrance of Main Library";
        for (ReportCategory chosen : new ReportCategory[]{ReportCategory.OTHER, ReportCategory.CLOGGED_DRAIN}) {
            AiTriage result = triage(chosen, "Main Library back entrance", text);
            assertEquals(ReportCategory.OTHER, result.suggestedCategory);
            assertEquals(Severity.HIGH, result.suggestedSeverity);
            assertTrue(result.suggestedAction.startsWith("Check access at Main Library"));
            String shown = result.summary + result.suggestedAction + result.safetyAdviceGenerated;
            assertFalse(shown.toLowerCase().contains("drain"));
        }
    }

    @Test
    public void blockedDrainIsStillADrain() {
        AiTriage result = triage(ReportCategory.OTHER, "Main Library back entrance",
                "The drain beside the entrance is completely blocked");
        assertEquals(ReportCategory.CLOGGED_DRAIN, result.suggestedCategory);
        assertTrue(result.suggestedAction.startsWith("Inspect drainage"));
    }

    @Test
    public void waterAloneIsNotADrain() {
        assertEquals(ReportCategory.OTHER, triage(ReportCategory.OTHER, "KK8 walkway to bus stop",
                "Water is leaking from the ceiling").suggestedCategory);
        assertEquals(ReportCategory.CLOGGED_DRAIN, triage(ReportCategory.OTHER, "KK8 walkway to bus stop",
                "It is blocked and the water cannot flow away").suggestedCategory);
    }

    @Test
    public void theReportersOwnCategoryIsKept() {
        assertEquals(ReportCategory.BLOCKED_ROAD, triage(ReportCategory.BLOCKED_ROAD, "KK8 walkway to bus stop",
                "A van is blocking the exit").suggestedCategory);
        assertEquals(ReportCategory.CLOGGED_DRAIN, triage(ReportCategory.CLOGGED_DRAIN, "KK8 walkway to bus stop",
                "It is completely blocked again").suggestedCategory);
    }

    @Test
    public void oneReportIsSingular() {
        assertEquals("0 reports", UIUtils.reportCount(0));
        assertEquals("1 report", UIUtils.reportCount(1));
        assertEquals("2 reports", UIUtils.reportCount(2));
    }
}
