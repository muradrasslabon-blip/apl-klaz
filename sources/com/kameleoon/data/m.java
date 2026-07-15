package com.kameleoon.data;

import androidx.appcompat.app.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements a, com.kameleoon.utils.codable.a {
    public int a;
    public int b;

    @Override // com.kameleoon.utils.codable.a
    public final Object a(JSONObject jSONObject) {
        this.a = jSONObject.getInt("id");
        this.b = jSONObject.getInt("variationId");
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.a);
        jSONObject.put("variationId", this.b);
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && this.b == mVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Personalization{id:");
        sb.append(this.a);
        sb.append(",variationId:");
        return s.u(sb, this.b, '}');
    }
}
