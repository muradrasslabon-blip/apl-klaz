package com.kameleoon.data;

import androidx.appcompat.app.s;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.kameleoon.network.f implements a, com.kameleoon.utils.codable.a {
    public int c;

    @Override // com.kameleoon.utils.codable.a
    public final Object a(JSONObject jSONObject) {
        c(jSONObject);
        this.c = jSONObject.getInt("id");
        return this;
    }

    @Override // com.kameleoon.network.h, com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        jSONObjectB.put("id", this.c);
        return jSONObjectB;
    }

    @Override // com.kameleoon.network.h
    public final String d() {
        List<com.kameleoon.network.d> listAsList = Arrays.asList(new com.kameleoon.network.d(com.kameleoon.network.e.EVENT_TYPE, "targetingSegment", true), new com.kameleoon.network.d(com.kameleoon.network.e.SEGMENT_ID, Integer.toString(this.c), true), new com.kameleoon.network.d(com.kameleoon.network.e.NONCE, g(), true));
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
        return (obj instanceof n) && this.c == ((n) obj).c;
    }

    public final String toString() {
        return s.n(this.c, "}", new StringBuilder("TargetedSegment{id:"));
    }
}
