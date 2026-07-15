package com.amazon.aps.shared.metrics.model;

import androidx.compose.material.c;
import com.amazon.aps.shared.ApsMetrics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsMetricsSdkInfo {
    private String appid;
    private String version;

    public /* synthetic */ ApsMetricsSdkInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ ApsMetricsSdkInfo copy$default(ApsMetricsSdkInfo apsMetricsSdkInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apsMetricsSdkInfo.version;
        }
        if ((i & 2) != 0) {
            str2 = apsMetricsSdkInfo.appid;
        }
        return apsMetricsSdkInfo.copy(str, str2);
    }

    public final String component1() {
        return this.version;
    }

    public final String component2() {
        return this.appid;
    }

    public final ApsMetricsSdkInfo copy(String str, String str2) {
        return new ApsMetricsSdkInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApsMetricsSdkInfo)) {
            return false;
        }
        ApsMetricsSdkInfo apsMetricsSdkInfo = (ApsMetricsSdkInfo) obj;
        return n.d(this.version, apsMetricsSdkInfo.version) && n.d(this.appid, apsMetricsSdkInfo.appid);
    }

    public final String getAppid() {
        return this.appid;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAppid(String str) {
        this.appid = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.version;
        if (str != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_APSVERSION, str);
        }
        String adapterVersion = ApsMetrics.Companion.getAdapterVersion();
        if (adapterVersion != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_ADAPTERVERSION, adapterVersion);
        }
        String str2 = this.appid;
        if (str2 != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_APPID, str2);
        }
        return jSONObject;
    }

    public String toString() {
        return c.i("ApsMetricsSdkInfo(version=", this.version, ", appid=", this.appid, ")");
    }

    public ApsMetricsSdkInfo(String str, String str2) {
        this.version = str;
        this.appid = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApsMetricsSdkInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
