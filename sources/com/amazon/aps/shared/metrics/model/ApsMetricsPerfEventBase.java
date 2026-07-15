package com.amazon.aps.shared.metrics.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class ApsMetricsPerfEventBase {
    private long endTime;
    private final ApsMetricsResult result;
    private long startTime;

    public /* synthetic */ ApsMetricsPerfEventBase(ApsMetricsResult apsMetricsResult, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : apsMetricsResult, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public ApsMetricsResult getResult() {
        return this.result;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ApsMetricsResult result = getResult();
        if (result != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_RESULT, result == ApsMetricsResult.Success);
        }
        long j = this.startTime;
        if (j != 0) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_STARTTIME, j);
        }
        long j2 = this.endTime;
        if (j2 != 0) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_ENDTIME, j2);
        }
        return jSONObject;
    }

    public ApsMetricsPerfEventBase(ApsMetricsResult apsMetricsResult, long j, long j2) {
        this.result = apsMetricsResult;
        this.startTime = j;
        this.endTime = j2;
    }

    public ApsMetricsPerfEventBase() {
        this(null, 0L, 0L, 7, null);
    }
}
