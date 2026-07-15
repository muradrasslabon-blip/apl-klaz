package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C9G {
    public InterfaceC01033l A02;
    public boolean A04;
    public boolean A05;
    public C8R A03 = C8R.A04;
    public int A01 = 0;
    public C9F A00 = C9F.A00;

    public final C9G A05(InterfaceC01033l interfaceC01033l) {
        AbstractC01163y.A01(interfaceC01033l);
        this.A02 = interfaceC01033l;
        return this;
    }

    public final C9G A06(C8R c8r) {
        AbstractC01163y.A01(c8r);
        this.A03 = c8r;
        return this;
    }

    public final C9G A07(InterfaceC01023k[] interfaceC01023kArr) {
        AbstractC01163y.A01(interfaceC01023kArr);
        return A05(new A4(interfaceC01023kArr));
    }
}
