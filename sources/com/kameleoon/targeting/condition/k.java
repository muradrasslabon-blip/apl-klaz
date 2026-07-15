package com.kameleoon.targeting.condition;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends f {
    public final String h;

    public k(JSONObject jSONObject) {
        super(jSONObject, 1);
        this.h = jSONObject.isNull("sdkLanguage") ? "" : jSONObject.optString("sdkLanguage");
    }

    @Override // com.kameleoon.targeting.condition.f, com.kameleoon.targeting.condition.q
    public final boolean a(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.h.equals("ANDROID")) {
            return this.e == null || c(jVar.a);
        }
        return false;
    }
}
