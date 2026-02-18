package coop.constellation.connectorservices.basictemplate.config;

/**
 * ─────────────────────────────────────────────────────────────────
 *  ApiEndpoints.java
 *  Central place for ALL external API endpoint paths.
 *
 *  WHY A SEPARATE FILE?
 *  - One place to change if the API version or path changes
 *  - No "magic strings" scattered across the codebase
 *  - Easy to audit all external calls at a glance
 *
 *  HOW TO ADD A NEW ENDPOINT:
 *  Just add a new constant below and use it in CdpRepository.
 *
 *  C# EQUIVALENT: a static class with const strings,
 *  or a section in appsettings.json under "Endpoints"
 * ─────────────────────────────────────────────────────────────────
 */
public final class ApiEndpoints {

    // Prevent instantiation — this is a constants class
    private ApiEndpoints() {}

    // ── Resort endpoints ──────────────────────────────────────────
    public static final String GET_ALL_RESORT   = "/api/Resort/GetAllResort";
    // Future endpoints go here, example:
    // public static final String GET_RESORT_BY_ID = "/api/Resort/GetResortById/{id}";
    // public static final String CREATE_RESORT    = "/api/Resort/CreateResort";
}