package com.braze.communication;

import androidx.appcompat.app.s;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.jvm.internal.n;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final int a;
    public final Map b;
    public final JSONObject c;

    public d(int i, Map map, JSONObject jSONObject) {
        map.getClass();
        this.a = i;
        this.b = map;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && n.d(this.b, dVar.b) && n.d(this.c, dVar.c);
    }

    public final int hashCode() {
        int iF = s.f(Integer.hashCode(this.a) * 31, this.b, 31);
        JSONObject jSONObject = this.c;
        return iF + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "HttpConnectorResult(responseCode=" + this.a + ", responseHeaders=" + this.b + ", jsonResponse=" + this.c + ")";
    }

    public /* synthetic */ d(int i, Map map, int i2) {
        this(i, (i2 & 2) != 0 ? h0.a : map, (JSONObject) null);
    }
}
