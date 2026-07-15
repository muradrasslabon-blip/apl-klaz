package com.kameleoon.network;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {
    public g a = g.UNSENT;
    public String b;

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sent", e());
        jSONObject.put("nonce", this.b);
        return jSONObject;
    }

    public final void c(JSONObject jSONObject) {
        this.a = jSONObject.optBoolean("sent", false) ? g.SENT : g.UNSENT;
        this.b = jSONObject.isNull("nonce") ? null : jSONObject.optString("nonce");
    }

    public abstract String d();

    public boolean e() {
        return this.a == g.SENT;
    }

    public boolean f() {
        return this.a == g.UNSENT;
    }
}
