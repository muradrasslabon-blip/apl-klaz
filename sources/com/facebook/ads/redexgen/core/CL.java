package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class CL implements InterfaceC1326gc {
    public final C0310Cb A00;
    public final EnumC1331gh A01;

    public CL(C0310Cb c0310Cb, EnumC1331gh enumC1331gh) {
        this.A00 = c0310Cb;
        this.A01 = enumC1331gh;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1326gc
    public void A4D(Map<InterfaceC1308gK, EnumC1331gh> map, Map<SyncModifiableBundle, EnumC1318gU> map2) {
        map.put(this.A00, this.A01);
    }
}
