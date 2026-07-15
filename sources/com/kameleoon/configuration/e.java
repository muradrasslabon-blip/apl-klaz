package com.kameleoon.configuration;

import androidx.camera.camera2.pipe.graph.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final int a;
    public final String b;
    public final boolean c;
    public final String d;
    public final String e;
    public final Integer f;
    public final ArrayList g;
    public final HashMap h;

    public e(JSONObject jSONObject, Map map, x xVar) throws JSONException {
        this.a = jSONObject.getInt("id");
        this.c = jSONObject.getBoolean("environmentEnabled");
        this.b = jSONObject.getString("featureKey");
        this.d = jSONObject.getString("defaultVariationKey");
        this.e = jSONObject.isNull("mutuallyExclusiveGroup") ? null : jSONObject.optString("mutuallyExclusiveGroup");
        int iOptInt = jSONObject.optInt("bucketingCustomDataId", -1);
        this.f = iOptInt != -1 ? (Integer) ((HashMap) xVar.c).get(Integer.valueOf(iOptInt)) : null;
        this.g = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("rules");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.g.add(new h(jSONArray.getJSONObject(i), map));
        }
        this.h = new HashMap();
        JSONArray jSONArray2 = jSONObject.getJSONArray("variations");
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
            this.h.put(jSONObject2.getString("key"), new k(jSONObject2));
        }
    }

    public final String toString() {
        return "FeatureFlag{id:" + this.a + ",featureKey:'" + this.b + "',environmentEnabled:" + this.c + ",defaultVariationKey:'" + this.d + "',bucketingCustomDataIndex:" + this.f + ",meGroupName:'" + this.e + "',rules:" + this.g.size() + "}";
    }
}
