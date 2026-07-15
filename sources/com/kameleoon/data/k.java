package com.kameleoon.data;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements a, com.kameleoon.utils.codable.a {
    public Map a;

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) {
        c(jSONObject);
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : this.a.entrySet()) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                jSONObject3.put(((Integer) entry2.getKey()).toString(), entry2.getValue());
            }
            jSONObject2.put(((Integer) entry.getKey()).toString(), jSONObject3);
        }
        jSONObject.put("values", jSONObject2);
        return jSONObject;
    }

    public final void c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            this.a = Collections.EMPTY_MAP;
            return;
        }
        this.a = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (next != null) {
                try {
                    int i = Integer.parseInt(next);
                    HashMap map = new HashMap();
                    this.a.put(Integer.valueOf(i), map);
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble(next2, Double.NaN);
                        if (!Double.isNaN(dOptDouble)) {
                            try {
                                map.put(Integer.valueOf(Integer.parseInt(next2)), Double.valueOf(dOptDouble));
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
            }
        }
    }

    public final String toString() {
        return "KcsHeat{values: " + this.a + "}";
    }
}
