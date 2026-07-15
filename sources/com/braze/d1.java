package com.braze;

import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ JSONObject c;

    public /* synthetic */ d1(String str, JSONObject jSONObject, int i) {
        this.a = i;
        this.b = str;
        this.c = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        JSONObject jSONObject = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeUser.setCustomUserAttribute$lambda$49(str, jSONObject);
            default:
                return com.braze.models.outgoing.event.a.b(str, jSONObject);
        }
    }
}
