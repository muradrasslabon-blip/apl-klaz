package com.amazon.aps.shared.metrics.model;

import kotlin.jvm.internal.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsMetricsPerfAaxBidEvent extends ApsMetricsPerfEventBase {
    private final String hostname;
    private Boolean refreshFlag;
    private final ApsMetricsResult result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApsMetricsPerfAaxBidEvent(ApsMetricsResult apsMetricsResult, String str) {
        super(apsMetricsResult, 0L, 0L, 6, null);
        apsMetricsResult.getClass();
        str.getClass();
        this.result = apsMetricsResult;
        this.hostname = str;
    }

    public static /* synthetic */ ApsMetricsPerfAaxBidEvent copy$default(ApsMetricsPerfAaxBidEvent apsMetricsPerfAaxBidEvent, ApsMetricsResult apsMetricsResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            apsMetricsResult = apsMetricsPerfAaxBidEvent.result;
        }
        if ((i & 2) != 0) {
            str = apsMetricsPerfAaxBidEvent.hostname;
        }
        return apsMetricsPerfAaxBidEvent.copy(apsMetricsResult, str);
    }

    public final ApsMetricsResult component1() {
        return this.result;
    }

    public final String component2() {
        return this.hostname;
    }

    public final ApsMetricsPerfAaxBidEvent copy(ApsMetricsResult apsMetricsResult, String str) {
        apsMetricsResult.getClass();
        str.getClass();
        return new ApsMetricsPerfAaxBidEvent(apsMetricsResult, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApsMetricsPerfAaxBidEvent)) {
            return false;
        }
        ApsMetricsPerfAaxBidEvent apsMetricsPerfAaxBidEvent = (ApsMetricsPerfAaxBidEvent) obj;
        return this.result == apsMetricsPerfAaxBidEvent.result && n.d(this.hostname, apsMetricsPerfAaxBidEvent.hostname);
    }

    public final String getHostname() {
        return this.hostname;
    }

    public final Boolean getRefreshFlag() {
        return this.refreshFlag;
    }

    @Override // com.amazon.aps.shared.metrics.model.ApsMetricsPerfEventBase
    public ApsMetricsResult getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.hostname.hashCode() + (this.result.hashCode() * 31);
    }

    public final void setRefreshFlag(Boolean bool) {
        this.refreshFlag = bool;
    }

    @Override // com.amazon.aps.shared.metrics.model.ApsMetricsPerfEventBase
    public JSONObject toJsonObject() throws JSONException {
        JSONObject jsonObject = super.toJsonObject();
        jsonObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, this.hostname);
        Boolean bool = this.refreshFlag;
        if (bool != null) {
            jsonObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_REFRESHFLAG, bool.booleanValue());
        }
        return jsonObject;
    }

    public String toString() {
        return "ApsMetricsPerfAaxBidEvent(result=" + this.result + ", hostname=" + this.hostname + ")";
    }
}
