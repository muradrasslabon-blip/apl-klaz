package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1480jF implements SM {
    public final /* synthetic */ AbstractC1497jd A00;
    public final /* synthetic */ InterfaceC0609Nt A01;
    public final /* synthetic */ C0610Nu A02;
    public final /* synthetic */ C1332gi A03;
    public final /* synthetic */ boolean A04;

    public C1480jF(C0610Nu c0610Nu, C1332gi c1332gi, boolean z, AbstractC1497jd abstractC1497jd, InterfaceC0609Nt interfaceC0609Nt) {
        this.A02 = c0610Nu;
        this.A03 = c1332gi;
        this.A04 = z;
        this.A00 = abstractC1497jd;
        this.A01 = interfaceC0609Nt;
    }

    @Override // com.facebook.ads.redexgen.core.SM
    public final void ACx() {
        if (C0782Up.A1q(this.A03) && this.A04) {
            this.A02.A02.add(AbstractC1117dD.A01(this.A03, this.A00, 1, new C1481jG(this)));
        } else {
            this.A01.ACp();
        }
    }

    @Override // com.facebook.ads.redexgen.core.SM
    public final void ACy() {
        this.A01.ACo(AdError.CACHE_ERROR);
    }
}
