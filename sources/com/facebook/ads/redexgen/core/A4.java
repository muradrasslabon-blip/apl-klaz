package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class A4 implements InterfaceC01033l {
    public final C02599y A00;
    public final C1770oJ A01;
    public final InterfaceC01023k[] A02;

    public A4(InterfaceC01023k... interfaceC01023kArr) {
        this(interfaceC01023kArr, new C02599y(), new C1770oJ());
    }

    public A4(InterfaceC01023k[] interfaceC01023kArr, C02599y c02599y, C1770oJ c1770oJ) {
        this.A02 = new InterfaceC01023k[interfaceC01023kArr.length + 2];
        System.arraycopy(interfaceC01023kArr, 0, this.A02, 0, interfaceC01023kArr.length);
        this.A00 = c02599y;
        this.A01 = c1770oJ;
        this.A02[interfaceC01023kArr.length] = c02599y;
        this.A02[interfaceC01023kArr.length + 1] = c1770oJ;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01033l
    public final C1871px A4F(C1871px c1871px) {
        this.A01.A02(c1871px.A01);
        this.A01.A01(c1871px.A00);
        return c1871px;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01033l
    public final boolean A4G(boolean z) {
        this.A00.A0D(z);
        return z;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01033l
    public final InterfaceC01023k[] A6z() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01033l
    public final long A8U(long j) {
        return this.A01.A00(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01033l
    public final long A98() {
        return this.A00.A0C();
    }
}
