package com.kameleoon.data.visitor;

import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.kameleoon.network.f implements com.kameleoon.data.a, com.kameleoon.utils.codable.a {
    public int c;
    public int d;
    public long e;
    public com.kameleoon.configuration.g f;

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) throws JSONException {
        h(jSONObject);
        return this;
    }

    @Override // com.kameleoon.network.h, com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        jSONObjectB.put("experimentId", this.c);
        jSONObjectB.put("variationId", this.d);
        jSONObjectB.put("assignmentTime", this.e);
        jSONObjectB.put("ruleType", this.f.name());
        return jSONObjectB;
    }

    @Override // com.kameleoon.network.h
    public final String d() {
        List<com.kameleoon.network.d> listAsList = Arrays.asList(new com.kameleoon.network.d(com.kameleoon.network.e.EVENT_TYPE, "experiment", true), new com.kameleoon.network.d(com.kameleoon.network.e.EXPERIMENT_ID, Integer.toString(this.c), true), new com.kameleoon.network.d(com.kameleoon.network.e.VARIATION_ID, Integer.toString(this.d), true), new com.kameleoon.network.d(com.kameleoon.network.e.NONCE, g(), true));
        StringBuilder sb = new StringBuilder();
        for (com.kameleoon.network.d dVar : listAsList) {
            if (dVar != null && dVar.a != null && dVar.b != null) {
                sb.append(dVar);
                sb.append('&');
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f;
    }

    public final void h(JSONObject jSONObject) throws JSONException {
        com.kameleoon.configuration.g gVarValueOf;
        c(jSONObject);
        this.c = jSONObject.getInt("experimentId");
        this.d = jSONObject.getInt("variationId");
        this.e = jSONObject.getLong("assignmentTime");
        String string = jSONObject.getString("ruleType");
        try {
            gVarValueOf = com.kameleoon.configuration.g.valueOf(string.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException unused) {
            com.kameleoon.logging.b.i("Unexpected rule type: '%s'", string);
            gVarValueOf = com.kameleoon.configuration.g.UNKNOWN;
        }
        this.f = gVarValueOf;
    }

    public final String toString() {
        return "AssignedVariation{experimentId:" + this.c + ",variationId:" + this.d + ",assignmentTime:" + this.e + ",ruleType:" + this.f + "}";
    }
}
