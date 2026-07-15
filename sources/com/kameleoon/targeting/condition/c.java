package com.kameleoon.targeting.condition;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends q {
    public final int d;
    public final t e;
    public final String f;
    public Pattern g;

    public c(JSONObject jSONObject) {
        super(jSONObject);
        this.d = Integer.parseInt(jSONObject.isNull("customDataIndex") ? String.valueOf(-1) : jSONObject.optString("customDataIndex"));
        this.e = t.a(jSONObject.isNull("valueMatchType") ? null : jSONObject.optString("valueMatchType"));
        this.f = jSONObject.isNull(AppMeasurementSdk.ConditionalUserProperty.VALUE) ? null : jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0140 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0141 A[RETURN] */
    @Override // com.kameleoon.targeting.condition.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kameleoon.targeting.condition.c.a(java.lang.Object):boolean");
    }
}
