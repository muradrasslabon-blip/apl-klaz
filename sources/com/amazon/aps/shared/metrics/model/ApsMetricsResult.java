package com.amazon.aps.shared.metrics.model;

import io.ktor.http.g0;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsMetricsResult {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ApsMetricsResult[] $VALUES;
    public static final ApsMetricsResult Success = new ApsMetricsResult("Success", 0);
    public static final ApsMetricsResult Failure = new ApsMetricsResult("Failure", 1);

    private static final /* synthetic */ ApsMetricsResult[] $values() {
        return new ApsMetricsResult[]{Success, Failure};
    }

    static {
        ApsMetricsResult[] apsMetricsResultArr$values = $values();
        $VALUES = apsMetricsResultArr$values;
        $ENTRIES = g0.d(apsMetricsResultArr$values);
    }

    private ApsMetricsResult(String str, int i) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static ApsMetricsResult valueOf(String str) {
        return (ApsMetricsResult) Enum.valueOf(ApsMetricsResult.class, str);
    }

    public static ApsMetricsResult[] values() {
        return (ApsMetricsResult[]) $VALUES.clone();
    }
}
