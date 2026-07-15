package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C0523Kk implements Comparable<C0523Kk> {
    public final int A00;
    public final C0514Kb A01;

    public C0523Kk(int i, C0514Kb c0514Kb) {
        this.A00 = i;
        this.A01 = c0514Kb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0523Kk c0523Kk) {
        return Integer.compare(this.A00, c0523Kk.A00);
    }
}
