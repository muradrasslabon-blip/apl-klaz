package com.braze.models.push;

import com.braze.enums.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.braze.models.outgoing.event.b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, long j) throws JSONException {
        str.getClass();
        d dVar = d.H;
        JSONObject jSONObjectPut = new JSONObject().put("cid", str);
        jSONObjectPut.getClass();
        super(dVar, jSONObjectPut, j, 8);
    }

    public final String f() throws JSONException {
        String string = this.b.getString("cid");
        string.getClass();
        return string;
    }
}
