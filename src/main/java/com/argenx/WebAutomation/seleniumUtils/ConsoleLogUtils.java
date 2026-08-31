package com.argenx.WebAutomation.seleniumUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ConsoleLogUtils {

    // [Mixpanel] Tracking event: "VIEW-PROFILE"
    private static final Pattern TRACKING_EVENT_QUOTED =
            Pattern.compile("Tracking\\s*event\\s*:\\s*\"([^\"]+)\"", Pattern.CASE_INSENSITIVE);

    // [Mixpanel] Tracking event: VIEW-PROFILE  (no quotes)
    private static final Pattern TRACKING_EVENT_BARE =
            Pattern.compile("Tracking\\s*event\\s*:\\s*([A-Za-z0-9_\\-]+)", Pattern.CASE_INSENSITIVE);

    // Mixpanel request dump:  "event": "VIEW-PROFILE"
    private static final Pattern MIXPANEL_EVENT_FIELD =
            Pattern.compile("\"event\"\\s*:\\s*\"([^\"]+)\"", Pattern.CASE_INSENSITIVE);

    private ConsoleLogUtils() {}

    /** Returns all console raw messages that are likely to contain an event value. */
    public static List<String> getEventLines(WebDriver driver) {
        List<String> out = new ArrayList<>();
        LogEntries entries = driver.manage().logs().get(LogType.BROWSER); // reads & clears buffer
        for (LogEntry e : entries) {
            String msg = e.getMessage();
            if (msg == null) continue;

            String lower = msg.toLowerCase();
            // keep lines that look like our two shapes
            if (lower.contains("event") || lower.contains("MoEngage")) {
                out.add(msg);
            }
        }
        return out;
    }

    /** Extracts event names from current console buffer. */
    public static List<String> getTrackingEventValues(WebDriver driver) {
        List<String> values = new ArrayList<>();
        for (String line : getEventLines(driver)) {
            // 1) [Mixpanel] Tracking event: "VALUE"
            Matcher m = TRACKING_EVENT_QUOTED.matcher(line);
            if (m.find()) {
                values.add(clean(m.group(1)));
                continue;
            }
            // 2) [Mixpanel] Tracking event: VALUE (no quotes)
            m = TRACKING_EVENT_BARE.matcher(line);
            if (m.find()) {
                values.add(clean(m.group(1)));
                continue;
            }
            // 3) Mixpanel request dump: "event": "VALUE"
            m = MIXPANEL_EVENT_FIELD.matcher(line);
            if (m.find()) {
                values.add(clean(m.group(1)));
            }
        }
        return values;
    }

    /** The most recent event value, if any. */
    public static Optional<String> getLatestTrackingEventValue(WebDriver driver) {
        List<String> vals = getTrackingEventValues(driver);
        return vals.isEmpty() ? Optional.empty() : Optional.of(vals.get(vals.size() - 1));
    }

    /**
     * Polls console logs until an event appears or timeout.
     * If expected is non-null, waits until that event (case-insensitive) is seen.
     */
    public static Optional<String> waitForTrackingEventValue(
            WebDriver driver, Duration timeout, Duration poll, String expected) {

        Instant end = Instant.now().plus(timeout);
        while (Instant.now().isBefore(end)) {
            Optional<String> latest = getLatestTrackingEventValue(driver);
            if (latest.isPresent()) {
                String v = latest.get();
                if (expected == null || v.equalsIgnoreCase(expected)) {
                    return Optional.of(v);
                }
            }
            try { Thread.sleep(poll.toMillis()); } catch (InterruptedException ignored) {}
        }
        return Optional.empty();
    }

    private static String clean(String s) {
        if (s == null) return null;
        s = s.trim();
        // strip stray quotes
        s = s.replaceAll("^\"|\"$", "");
        // drop console suffix artifacts like:  SWITCH-PROFILE" Object
        s = s.replaceAll("\\s*\"?Object$", "");
        // if a pretty-printed object started after the value, cut it
        s = s.replaceAll("\\s*\\{.*$", "");
        return s.trim();
    }
}
