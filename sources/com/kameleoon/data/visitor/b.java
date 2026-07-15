package com.kameleoon.data.visitor;

import androidx.appcompat.app.s;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.kameleoon.data.a, com.kameleoon.utils.codable.a {
    public int a;
    public int b;
    public String c;
    public boolean d;

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) {
        c(jSONObject);
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("experimentId", this.a);
        jSONObject.put("variationId", this.b);
        jSONObject.put("variationKey", this.c);
        jSONObject.put("forceTargeting", this.d);
        return jSONObject;
    }

    public final void c(JSONObject jSONObject) {
        this.a = jSONObject.getInt("experimentId");
        this.b = jSONObject.getInt("variationId");
        this.c = jSONObject.getString("variationKey");
        this.d = jSONObject.getBoolean("forceTargeting");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && Objects.equals(this.c, bVar.c) && this.d == bVar.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForcedVariation{experimentId:");
        sb.append(this.a);
        sb.append(",variationId:");
        sb.append(this.b);
        sb.append(",variationKey:'");
        sb.append(this.c);
        sb.append("',forceTargeting:");
        return s.y(sb, this.d, "}");
    }
}
