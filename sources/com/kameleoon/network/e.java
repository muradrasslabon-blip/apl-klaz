package com.kameleoon.network;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum e {
    BROWSER_INDEX("browserIndex"),
    BROWSER_VERSION("browserVersion"),
    CBS("cbs"),
    CITY("city"),
    CONVERSION("conversion"),
    COUNTRY("country"),
    CURRENT_VISIT("currentVisit"),
    CUSTOM_DATA("customData"),
    DEVICE_TYPE("deviceType"),
    ENVIRONMENT("environment"),
    EVENT_TYPE("eventType"),
    EXPERIMENT("experiment"),
    EXPERIMENT_ID("id"),
    GEOLOCATION("geolocation"),
    GOAL_ID("goalId"),
    HREF("href"),
    INDEX("index"),
    KCS("kcs"),
    KEY("key"),
    LATITUDE("latitude"),
    LONGITUDE("longitude"),
    MAPPING_IDENTIFIER("mappingIdentifier"),
    MAPPING_VALUE("mappingValue"),
    MAX_NUMBER_PREVIOUS_VISITS("maxNumberPreviousVisits"),
    METADATA("metadata"),
    NEGATIVE("negative"),
    NONCE("nonce"),
    OS(ApsMetricsDataMap.APSMETRICS_FIELD_OS),
    OS_INDEX("osIndex"),
    OVERWRITE("overwrite"),
    PERSONALIZATION("personalization"),
    POSTAL_CODE("postalCode"),
    REFERRERS_INDICES("referrersIndices"),
    REGION("region"),
    REVENUE("revenue"),
    SDK_NAME("sdkName"),
    SDK_VERSION("sdkVersion"),
    SEGMENT_ID("id"),
    SITE_CODE("siteCode"),
    STATIC_DATA("staticData"),
    TIME_SINCE_PREVIOUS_VISIT("timeSincePreviousVisit"),
    TS("ts"),
    VALUES_COUNT_MAP("valuesCountMap"),
    VARIATION_ID("variationId"),
    VERSION("version"),
    VISITOR_CODE("visitorCode"),
    VISIT_NUMBER("visitNumber");

    private final String name;

    e(String str) {
        this.name = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.name;
    }
}
