package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C0529Kq extends AbstractRunnableC0819Wc {
    public final /* synthetic */ AbstractC1017bb A00;

    public C0529Kq(AbstractC1017bb abstractC1017bb) {
        this.A00 = abstractC1017bb;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC0819Wc
    public final void A07() {
        if (!this.A00.isPressed()) {
            this.A00.setPressed(true);
            this.A00.postOnAnimationDelayed(this.A00.A0A, 250L);
        } else {
            this.A00.postDelayed(this, this.A00.A08);
        }
    }
}
