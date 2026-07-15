package com.kameleoon.data.visitor;

import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.kameleoon.utils.codable.a {
    public final long a;
    public final com.kameleoon.utils.codable.a b;

    public e(JSONObject jSONObject, com.kameleoon.utils.codable.a aVar) {
        this.a = jSONObject.getLong("creationData");
        this.b = (com.kameleoon.utils.codable.a) aVar.a(jSONObject.getJSONObject("data"));
    }

    @Override // com.kameleoon.utils.codable.a
    public final Object a(JSONObject jSONObject) {
        throw new RuntimeException("Stub!");
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("creationData", this.a);
        jSONObject.put("data", this.b.b());
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b.equals(eVar.b);
    }

    public final String toString() {
        return "VisitorData(creationDate=" + this.a + ", data=" + this.b + ")";
    }

    public e(long j, com.kameleoon.utils.codable.a aVar) {
        this.a = j;
        this.b = aVar;
    }

    public e(com.kameleoon.utils.codable.a aVar) {
        this(new Date().getTime(), aVar);
    }
}
