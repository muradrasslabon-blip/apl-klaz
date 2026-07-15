package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1821p8 implements C5Y {
    public final InterfaceC01635t A00;

    public C1821p8() {
        this(null);
    }

    public C1821p8(InterfaceC01635t interfaceC01635t) {
        this.A00 = interfaceC01635t;
    }

    @Override // com.facebook.ads.redexgen.core.C5Y
    public final InterfaceC1828pF A5I() {
        C00531j c00531j = new C00531j();
        if (this.A00 != null) {
            c00531j.A43(this.A00);
        }
        return c00531j;
    }
}
