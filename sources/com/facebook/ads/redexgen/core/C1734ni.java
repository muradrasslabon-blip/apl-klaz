package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1734ni implements InterfaceC0384Ez {
    public long A00;
    public long A01;
    public C1734ni A02;
    public C0383Ey A03;

    public C1734ni(long j, int i) {
        A02(j, i);
    }

    public final int A00(long j) {
        return ((int) (j - this.A01)) + this.A03.A00;
    }

    public final C1734ni A01() {
        this.A03 = null;
        C1734ni c1734ni = this.A02;
        this.A02 = null;
        return c1734ni;
    }

    public final void A02(long j, int i) {
        AbstractC01163y.A08(this.A03 == null);
        this.A01 = j;
        this.A00 = ((long) i) + j;
    }

    public final void A03(C0383Ey c0383Ey, C1734ni c1734ni) {
        this.A03 = c0383Ey;
        this.A02 = c1734ni;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0384Ez
    public final C0383Ey A6u() {
        return (C0383Ey) AbstractC01163y.A01(this.A03);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0384Ez
    public final C1734ni ACc() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}
