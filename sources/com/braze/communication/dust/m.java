package com.braze.communication.dust;

import com.braze.enums.CardKey;
import com.braze.managers.c1;
import com.braze.storage.p;
import com.braze.support.o;
import com.braze.support.s;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ m(JSONObject jSONObject, int i) {
        this.a = i;
        this.b = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        JSONObject jSONObject = this.b;
        switch (i) {
            case 0:
                return i.a(jSONObject);
            case 1:
                return CardKey.Companion.getCardTypeFromJson$lambda$0(jSONObject);
            case 2:
                return c1.a(jSONObject);
            case 3:
                return com.braze.models.a.b(jSONObject);
            case 4:
                return com.braze.models.dust.e.b(jSONObject);
            case 5:
                return com.braze.models.response.g.a(jSONObject);
            case 6:
                return com.braze.models.response.g.b(jSONObject);
            case 7:
                return com.braze.models.response.m.k(jSONObject);
            case 8:
                return p.b(jSONObject);
            case 9:
                return p.c(jSONObject);
            case 10:
                return p.d(jSONObject);
            case 11:
                return p.e(jSONObject);
            case 12:
                return com.braze.support.n.b(jSONObject);
            case 13:
                return o.b(jSONObject);
            case 14:
                return o.a(jSONObject);
            case 15:
                return s.a(jSONObject);
            case 16:
                return s.b(jSONObject);
            case 17:
                return s.c(jSONObject);
            case 18:
                return com.braze.triggers.actions.c.a(jSONObject);
            case 19:
                return com.braze.triggers.actions.f.a(jSONObject);
            case 20:
                return com.braze.triggers.utils.c.b(jSONObject);
            default:
                return com.braze.triggers.utils.c.a(jSONObject);
        }
    }
}
