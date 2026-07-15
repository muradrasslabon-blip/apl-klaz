package com.iab.omid.library.amazon.adsession;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j NOT_DETECTED;
    public static final j UNKNOWN;

    static {
        j jVar = new j("NOT_DETECTED", 0);
        NOT_DETECTED = jVar;
        j jVar2 = new j("UNKNOWN", 1);
        UNKNOWN = jVar2;
        $VALUES = new j[]{jVar, jVar2};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
