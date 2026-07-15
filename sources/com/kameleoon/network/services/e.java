package com.kameleoon.network.services;

import androidx.camera.camera2.adapter.b0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final JSONObject a;
    public final String b;

    public e(JSONObject jSONObject, String str) {
        this.a = jSONObject;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        JSONObject jSONObject = eVar.a;
        JSONObject jSONObject2 = this.a;
        if (jSONObject2 != null ? !jSONObject2.equals(jSONObject) : jSONObject != null) {
            return false;
        }
        String str = eVar.b;
        String str2 = this.b;
        return str2 != null ? str2.equals(str) : str == null;
    }

    public final int hashCode() {
        JSONObject jSONObject = this.a;
        int iHashCode = ((jSONObject == null ? 43 : jSONObject.hashCode()) + 59) * 59;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FetchedConfiguration(configuration=");
        sb.append(this.a);
        sb.append(", lastModified=");
        return b0.d(this.b, ")", sb);
    }
}
