package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C0524Kl extends AbstractRunnableC0819Wc {
    public final /* synthetic */ AbstractC1017bb A00;

    public C0524Kl(AbstractC1017bb abstractC1017bb) {
        this.A00 = abstractC1017bb;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC0819Wc
    public final void A07() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A09, this.A00.A08);
    }
}
