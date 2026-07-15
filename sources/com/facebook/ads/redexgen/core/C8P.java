package com.facebook.ads.redexgen.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class C8P extends AbstractC1812oz implements InterfaceC0496Jj {
    public long A00;
    public InterfaceC0496Jj A01;

    @Override // com.facebook.ads.redexgen.core.AbstractC1812oz
    public abstract void A0B();

    @Override // com.facebook.ads.redexgen.core.AbstractC01645u
    public final void A0A() {
        super.A0A();
        this.A01 = null;
    }

    public final void A0C(long j, InterfaceC0496Jj interfaceC0496Jj, long j2) {
        super.A01 = j;
        this.A01 = interfaceC0496Jj;
        if (j2 == Long.MAX_VALUE) {
            j2 = super.A01;
        }
        this.A00 = j2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0496Jj
    public final List<C1842pT> A7X(long j) {
        return ((InterfaceC0496Jj) AbstractC01163y.A01(this.A01)).A7X(j - this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0496Jj
    public final long A83(int i) {
        return ((InterfaceC0496Jj) AbstractC01163y.A01(this.A01)).A83(i) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0496Jj
    public final int A84() {
        return ((InterfaceC0496Jj) AbstractC01163y.A01(this.A01)).A84();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0496Jj
    public final int A8a(long j) {
        return ((InterfaceC0496Jj) AbstractC01163y.A01(this.A01)).A8a(j - this.A00);
    }
}
