package org.prebid.mobile.rendering.bidding.events;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class EventsNotifier {
    public static String a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("prebid")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("events")) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject3.optString(str, "");
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }
}
