package com.kameleoon.data.visitor;

import androidx.camera.camera2.pipe.g1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.kameleoon.utils.codable.a {
    public int a;
    public float b;

    @Override // com.kameleoon.utils.codable.a
    public final Object a(JSONObject jSONObject) {
        this.a = jSONObject.getInt("count");
        this.b = (float) jSONObject.getDouble("revenue");
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", this.a);
        jSONObject.put("revenue", this.b);
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnitedConversion{count:");
        sb.append(this.a);
        sb.append(",revenue:");
        return g1.l(this.b, "}", sb);
    }
}
