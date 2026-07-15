package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class CM implements InterfaceC1326gc {
    public final EnumC1318gU A00;
    public final AbstractC00732d A01;

    public CM(AbstractC00732d abstractC00732d, EnumC1318gU enumC1318gU) {
        this.A01 = abstractC00732d;
        this.A00 = enumC1318gU;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1326gc
    public void A4D(Map<InterfaceC1308gK, EnumC1331gh> map, Map<SyncModifiableBundle, EnumC1318gU> map2) {
        map2.put(null, this.A00);
    }
}
