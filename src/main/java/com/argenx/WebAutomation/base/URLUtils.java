package com.argenx.WebAutomation.base;

public class URLUtils {

    /**
     * Removes everything after '?' in the URL and replaces it with a new UTM parameter.
     *
     * @param completeUrl The full URL (e.g., "https://example.com?ps=li").
     * @param newUtm      The new UTM parameter (e.g., "?ps=ed").
     * @return The updated URL with the new UTM parameter.
     */
    public synchronized String replaceCompleteUTM(String completeUrl, String newUtm) {
        if (completeUrl == null || completeUrl.isEmpty()) {
            throw new IllegalArgumentException("The complete URL cannot be null or empty.");
        }
        if (newUtm == null || newUtm.isEmpty() || !newUtm.startsWith("?")) {
            throw new IllegalArgumentException("The new UTM parameter must start with '?' and cannot be empty.");
        }

        // Remove everything after '?' if present
        int queryIndex = completeUrl.indexOf("?");
        String baseUrl = (queryIndex != -1) ? completeUrl.substring(0, queryIndex) : completeUrl;

        // Append the new UTM parameter
        return baseUrl + newUtm;
    }

    public static void main(String[] args) {
        URLUtils urlUtils = new URLUtils();

        // Test cases
        System.out.println(urlUtils.replaceCompleteUTM("https://www.mg-united.com/video-hub?ps=li", "?ps=ed"));
        // Expected: https://www.mg-united.com/video-hub?ps=ed

        System.out.println(urlUtils.replaceCompleteUTM("https://www.mg-united.com/video-hub?ps=df", "?ps=st"));
        // Expected: https://www.mg-united.com/video-hub?ps=st

        System.out.println(urlUtils.replaceCompleteUTM("https://www.mg-united.com/video-hub?ps=st", "?ps=lu"));
        // Expected: https://www.mg-united.com/video-hub?ps=lu

        System.out.println(urlUtils.replaceCompleteUTM("https://www.mg-united.com/video-hub", "?ps=df"));
        // Expected: https://www.mg-united.com/video-hub?ps=df
    }
}
