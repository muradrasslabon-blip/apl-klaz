package com.facebook.ads.redexgen.core;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1287fz {
    public C1291g3 A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C1287fz A00(C1291g3 c1291g3) {
        this.A00 = c1291g3;
        return this;
    }

    public final C1287fz A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C1287fz A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C1287fz A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C1287fz A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C1288g0 A05() {
        return new C1288g0(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
