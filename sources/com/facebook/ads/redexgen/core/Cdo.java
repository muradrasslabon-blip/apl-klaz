package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.do, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class Cdo {
    public String A02;
    public String A03;
    public String A04;
    public final NY A06;
    public final C0602Nm A07;
    public final C1332gi A08;
    public C0590Na A01 = C0590Na.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public Cdo(C1332gi c1332gi, NY ny, C0602Nm c0602Nm) {
        this.A08 = c1332gi;
        this.A06 = ny;
        this.A07 = c0602Nm;
    }

    public final Cdo A09(int i) {
        this.A00 = i;
        return this;
    }

    public final Cdo A0A(C0590Na c0590Na) {
        this.A01 = c0590Na;
        return this;
    }

    public final Cdo A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final Cdo A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final Cdo A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final Cdo A0E(boolean z) {
        this.A05 = z;
        return this;
    }

    public final C1155dq A0F() {
        return new C1155dq(this, null);
    }
}
