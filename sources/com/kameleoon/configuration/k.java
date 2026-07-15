package com.kameleoon.configuration;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final String a;
    public final String b;
    public final HashMap c;

    public k(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.isNull(AppMeasurementSdk.ConditionalUserProperty.NAME) ? "" : jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.b = jSONObject.getString("key");
        this.c = new HashMap();
        JSONArray jSONArray = jSONObject.getJSONArray("variables");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            this.c.put(jSONObject2.getString("key"), new j(jSONObject2));
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        String str = kVar.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = kVar.b;
        String str4 = this.b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        HashMap map = kVar.c;
        HashMap map2 = this.c;
        return map2 == null ? map == null : map2.equals(map);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 43 : str.hashCode()) + 59) * 59;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 43 : str2.hashCode())) * 59;
        HashMap map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 43);
    }

    public final String toString() {
        return "Variation(name=" + this.a + ", key=" + this.b + ", variables=" + this.c + ")";
    }
}
