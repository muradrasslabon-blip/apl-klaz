package com.braze.models;

import com.braze.support.DateTimeUtils;
import com.zeotap.collect.consent.Consent;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements IPutIntoJson {
    public final String a;
    public final long b;

    public o(String str) {
        str.getClass();
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.a = str;
        this.b = jNowInMilliseconds;
    }

    public final String c() {
        return this.a;
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() {
        return new JSONObject().put(Consent.CONSENT_LOG, this.a).put("time", this.b);
    }
}
