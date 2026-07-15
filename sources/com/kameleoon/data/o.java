package com.kameleoon.data;

import androidx.camera.camera2.adapter.b0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.kameleoon.utils.codable.a {
    public long a;
    public long b;

    public o(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // com.kameleoon.utils.codable.a
    public final Object a(JSONObject jSONObject) {
        this.a = jSONObject.getLong("timeStarted");
        this.b = jSONObject.getLong("timeLastActivity");
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeStarted", this.a);
        jSONObject.put("timeLastActivity", this.b);
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && this.b == oVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Visit{timeStarted:");
        sb.append(this.a);
        sb.append(",timeLastActivity:");
        return b0.e(sb, this.b, '}');
    }
}
