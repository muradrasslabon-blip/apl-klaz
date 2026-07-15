package com.kameleoon.targeting.condition;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r APPLICATION_VERSION;
    public static final r CONVERSIONS;
    public static final r CUSTOM_DATUM;
    public static final r DEVICE_TYPE;
    public static final r EXCLUSIVE_EXPERIMENT;
    public static final r FIRST_VISIT;
    public static final r GEOLOCATION;
    public static final r HEAT_SLICE;
    public static final r LAST_VISIT;
    public static final r NEW_VISITORS;
    public static final r OPERATING_SYSTEM;
    public static final r SAME_DAY_VISITS;
    public static final r SDK_LANGUAGE;
    public static final r SEGMENT;
    public static final r TARGET_EXPERIMENT;
    public static final r TARGET_FEATURE_FLAG;
    public static final r TARGET_PERSONALIZATION;
    public static final r UNKNOWN;
    public static final r VISITOR_CODE;
    public static final r VISITS;

    static {
        r rVar = new r("CUSTOM_DATUM", 0);
        CUSTOM_DATUM = rVar;
        r rVar2 = new r("TARGET_FEATURE_FLAG", 1);
        TARGET_FEATURE_FLAG = rVar2;
        r rVar3 = new r("TARGET_EXPERIMENT", 2);
        TARGET_EXPERIMENT = rVar3;
        r rVar4 = new r("TARGET_PERSONALIZATION", 3);
        TARGET_PERSONALIZATION = rVar4;
        r rVar5 = new r("EXCLUSIVE_EXPERIMENT", 4);
        EXCLUSIVE_EXPERIMENT = rVar5;
        r rVar6 = new r("DEVICE_TYPE", 5);
        DEVICE_TYPE = rVar6;
        r rVar7 = new r("VISITOR_CODE", 6);
        VISITOR_CODE = rVar7;
        r rVar8 = new r("CONVERSIONS", 7);
        CONVERSIONS = rVar8;
        r rVar9 = new r("SDK_LANGUAGE", 8);
        SDK_LANGUAGE = rVar9;
        r rVar10 = new r("APPLICATION_VERSION", 9);
        APPLICATION_VERSION = rVar10;
        r rVar11 = new r("OPERATING_SYSTEM", 10);
        OPERATING_SYSTEM = rVar11;
        r rVar12 = new r("GEOLOCATION", 11);
        GEOLOCATION = rVar12;
        r rVar13 = new r("SEGMENT", 12);
        SEGMENT = rVar13;
        r rVar14 = new r("FIRST_VISIT", 13);
        FIRST_VISIT = rVar14;
        r rVar15 = new r("LAST_VISIT", 14);
        LAST_VISIT = rVar15;
        r rVar16 = new r("VISITS", 15);
        VISITS = rVar16;
        r rVar17 = new r("SAME_DAY_VISITS", 16);
        SAME_DAY_VISITS = rVar17;
        r rVar18 = new r("NEW_VISITORS", 17);
        NEW_VISITORS = rVar18;
        r rVar19 = new r("HEAT_SLICE", 18);
        HEAT_SLICE = rVar19;
        r rVar20 = new r("UNKNOWN", 19);
        UNKNOWN = rVar20;
        $VALUES = new r[]{rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9, rVar10, rVar11, rVar12, rVar13, rVar14, rVar15, rVar16, rVar17, rVar18, rVar19, rVar20};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
