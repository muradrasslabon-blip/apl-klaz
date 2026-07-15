package com.facebook.ads.redexgen.core;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1538kJ implements InterfaceC0587Mw {
    public final /* synthetic */ C1332gi A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C1538kJ(JSONObject jSONObject, C1332gi c1332gi, String str) {
        this.A02 = jSONObject;
        this.A00 = c1332gi;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0587Mw
    public final String A7O() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0587Mw
    public final Collection<String> A7p() {
        return AbstractC0588Mx.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0587Mw
    public final EnumC0586Mv A8K() {
        return AbstractC0588Mx.A00(this.A02);
    }
}
