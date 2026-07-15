package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1478jD implements InterfaceC0730Sp {
    public final /* synthetic */ AbstractC1497jd A00;
    public final /* synthetic */ InterfaceC0609Nt A01;
    public final /* synthetic */ C0610Nu A02;
    public final /* synthetic */ C1332gi A03;
    public final /* synthetic */ boolean A04;

    public C1478jD(C0610Nu c0610Nu, C1332gi c1332gi, boolean z, AbstractC1497jd abstractC1497jd, InterfaceC0609Nt interfaceC0609Nt) {
        this.A02 = c0610Nu;
        this.A03 = c1332gi;
        this.A04 = z;
        this.A00 = abstractC1497jd;
        this.A01 = interfaceC0609Nt;
    }

    private void A00(boolean z) {
        if (z) {
            if (C0782Up.A1q(this.A03) && this.A04) {
                this.A02.A02.add(AbstractC1117dD.A01(this.A03, this.A00, 1, new C1479jE(this)));
                return;
            } else {
                this.A01.ACp();
                return;
            }
        }
        this.A01.ACo(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0730Sp
    public final void ADL() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0730Sp
    public final void ADT() {
        A00(true);
    }
}
