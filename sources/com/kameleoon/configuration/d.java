package com.kameleoon.configuration;

import androidx.appcompat.app.s;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final int a;
    public final List b;

    public d(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.optInt("experimentId");
        JSONArray jSONArray = jSONObject.getJSONArray("variationByExposition");
        l[] lVarArr = new l[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            l lVar = new l();
            lVar.a = jSONObject2.getString("variationKey");
            lVar.b = Integer.valueOf(jSONObject2.optInt("variationId"));
            lVar.c = jSONObject2.getDouble("exposition");
            lVarArr[i] = lVar;
        }
        this.b = Arrays.asList(lVarArr);
    }

    public final l a(double d) {
        double d2 = 0.0d;
        for (l lVar : this.b) {
            d2 += lVar.c;
            if (d2 >= d) {
                return lVar;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.a != dVar.a) {
            return false;
        }
        List list = dVar.b;
        List list2 = this.b;
        return list2 != null ? list2.equals(list) : list == null;
    }

    public final int hashCode() {
        int i = (this.a + 59) * 59;
        List list = this.b;
        return i + (list == null ? 43 : list.hashCode());
    }

    public final String toString() {
        return s.n(this.a, "}", new StringBuilder("Experiment{id:"));
    }
}
