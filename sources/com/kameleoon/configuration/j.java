package com.kameleoon.configuration;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final String a;
    public final com.kameleoon.utils.e b;
    public final JSONObject c;

    public j(JSONObject jSONObject) throws JSONException {
        com.kameleoon.utils.e eVarValueOf;
        this.a = jSONObject.getString("key");
        String string = jSONObject.getString("type");
        try {
            eVarValueOf = com.kameleoon.utils.e.valueOf(string.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException unused) {
            com.kameleoon.logging.b.f("Unexpected json type: '%s'", string);
            eVarValueOf = com.kameleoon.utils.e.UNKNOWN;
        }
        this.b = eVarValueOf;
        this.c = jSONObject;
    }
}
