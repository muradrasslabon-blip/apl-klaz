package com.amazon.aps.shared.metrics.model;

import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsMetricsCustomEventInfo {
    private final JSONObject extraAttrs;
    private final String name;
    private final String value;

    public /* synthetic */ ApsMetricsCustomEventInfo(String str, String str2, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : jSONObject);
    }

    private final String component1() {
        return this.name;
    }

    private final String component2() {
        return this.value;
    }

    private final JSONObject component3() {
        return this.extraAttrs;
    }

    public static /* synthetic */ ApsMetricsCustomEventInfo copy$default(ApsMetricsCustomEventInfo apsMetricsCustomEventInfo, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apsMetricsCustomEventInfo.name;
        }
        if ((i & 2) != 0) {
            str2 = apsMetricsCustomEventInfo.value;
        }
        if ((i & 4) != 0) {
            jSONObject = apsMetricsCustomEventInfo.extraAttrs;
        }
        return apsMetricsCustomEventInfo.copy(str, str2, jSONObject);
    }

    public final ApsMetricsCustomEventInfo copy(String str, String str2, JSONObject jSONObject) {
        str.getClass();
        return new ApsMetricsCustomEventInfo(str, str2, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApsMetricsCustomEventInfo)) {
            return false;
        }
        ApsMetricsCustomEventInfo apsMetricsCustomEventInfo = (ApsMetricsCustomEventInfo) obj;
        return n.d(this.name, apsMetricsCustomEventInfo.name) && n.d(this.value, apsMetricsCustomEventInfo.value) && n.d(this.extraAttrs, apsMetricsCustomEventInfo.extraAttrs);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.extraAttrs;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_NAME, this.name);
        jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, System.currentTimeMillis());
        String str = this.value;
        if (str != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_VALUE, str);
        }
        JSONObject jSONObject2 = this.extraAttrs;
        if (jSONObject2 != null) {
            jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject2);
        }
        return jSONObject;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.value;
        JSONObject jSONObject = this.extraAttrs;
        StringBuilder sbW = g1.w("ApsMetricsCustomEventInfo(name=", str, ", value=", str2, ", extraAttrs=");
        sbW.append(jSONObject);
        sbW.append(")");
        return sbW.toString();
    }

    public ApsMetricsCustomEventInfo(String str, String str2, JSONObject jSONObject) {
        str.getClass();
        this.name = str;
        this.value = str2;
        this.extraAttrs = jSONObject;
    }
}
