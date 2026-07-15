package com.kameleoon.targeting.condition;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q {
    public final String a;
    public final boolean b;
    public final int c;

    public q(JSONObject jSONObject) {
        this.c = jSONObject.optInt("id", -1);
        this.a = jSONObject.isNull("targetingType") ? null : jSONObject.optString("targetingType");
        this.b = jSONObject.optBoolean("isInclude", true);
    }

    public abstract boolean a(Object obj);

    public String b() {
        return this.a;
    }
}
