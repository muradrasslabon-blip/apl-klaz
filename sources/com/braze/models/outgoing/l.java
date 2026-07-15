package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements IPutIntoJson, m {
    public final JSONObject a;
    public final JSONArray b;

    public l(JSONObject jSONObject) {
        jSONObject.getClass();
        this.a = jSONObject;
        this.b = new JSONArray().put(jSONObject);
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() {
        JSONArray jSONArray = this.b;
        jSONArray.getClass();
        return jSONArray;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.a.length() == 0 || (this.a.length() == 1 && this.a.has("user_id"));
    }
}
