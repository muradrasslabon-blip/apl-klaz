package com.kameleoon.data;

import androidx.appcompat.app.s;
import androidx.appcompat.app.t0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.kameleoon.network.f implements g, com.kameleoon.utils.codable.a {
    public int c;
    public String d;
    public String[] e;
    public boolean f;
    public boolean g;

    public f(int i, String str, boolean z, String[] strArr) {
        this.c = i;
        this.d = str;
        this.e = strArr;
        this.f = z;
    }

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) throws JSONException {
        h(jSONObject);
        return this;
    }

    @Override // com.kameleoon.network.h, com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        jSONObjectB.put("id", this.c);
        jSONObjectB.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.d);
        JSONArray jSONArray = new JSONArray();
        for (String str : this.e) {
            jSONArray.put(str);
        }
        jSONObjectB.put("values", jSONArray);
        jSONObjectB.put("overwrite", this.f);
        jSONObjectB.put("isMappingIdentifier", this.g);
        return jSONObjectB;
    }

    @Override // com.kameleoon.network.h
    public final String d() {
        JSONObject jSONObject = new JSONObject();
        for (String str : this.e) {
            try {
                jSONObject.put(str, 1);
            } catch (JSONException e) {
                com.kameleoon.logging.b.e(e.toString());
            }
        }
        t0 t0Var = new t0(new com.kameleoon.network.d[]{new com.kameleoon.network.d(com.kameleoon.network.e.EVENT_TYPE, "customData", false), new com.kameleoon.network.d(com.kameleoon.network.e.INDEX, this.c), new com.kameleoon.network.d(com.kameleoon.network.e.VALUES_COUNT_MAP, jSONObject.toString(), true), new com.kameleoon.network.d(com.kameleoon.network.e.OVERWRITE, String.valueOf(this.f), false), new com.kameleoon.network.d(com.kameleoon.network.e.NONCE, g(), false)});
        if (this.g) {
            t0Var.j(new com.kameleoon.network.d(com.kameleoon.network.e.MAPPING_IDENTIFIER, "true", false));
        }
        return t0Var.toString();
    }

    @Override // com.kameleoon.network.h
    public final boolean e() {
        return this.a == com.kameleoon.network.g.SENT && !this.g;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.c == fVar.c && Objects.equals(this.d, fVar.d) && Arrays.equals(this.e, fVar.e) && this.f == fVar.f && this.g == fVar.g;
    }

    @Override // com.kameleoon.network.h
    public final boolean f() {
        return this.a == com.kameleoon.network.g.UNSENT || this.g;
    }

    public final void h(JSONObject jSONObject) throws JSONException {
        c(jSONObject);
        this.c = jSONObject.getInt("id");
        this.d = jSONObject.isNull(AppMeasurementSdk.ConditionalUserProperty.NAME) ? null : jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        JSONArray jSONArray = jSONObject.getJSONArray("values");
        if (jSONArray != null) {
            this.e = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                this.e[i] = jSONArray.getString(i);
            }
        }
        this.f = jSONObject.optBoolean("overwrite", true);
        this.g = jSONObject.optBoolean("isMappingIdentifier", false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomData{id:");
        sb.append(this.c);
        sb.append(",name:'");
        sb.append(this.d);
        sb.append("',values:");
        sb.append(Arrays.toString(this.e));
        sb.append(",overwrite:");
        sb.append(this.f);
        sb.append(",isMappingIdentifier:");
        return s.x(sb, this.g, '}');
    }

    public f(int i, String... strArr) {
        this(i, null, true, strArr);
    }
}
