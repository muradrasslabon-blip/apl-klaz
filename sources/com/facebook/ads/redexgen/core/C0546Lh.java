package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C0546Lh extends AbstractRunnableC0819Wc {
    public final WeakReference<C1277fp> A00;

    public C0546Lh(C1277fp c1277fp) {
        this.A00 = new WeakReference<>(c1277fp);
    }

    public C0546Lh(WeakReference<C1277fp> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC0819Wc
    public final void A07() {
        C1277fp viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
