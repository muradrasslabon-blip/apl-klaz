package com.facebook.ads.redexgen.core;

import com.facebook.ads.redexgen.core.AbstractC0366Eh;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC0366Eh<T extends AbstractC0366Eh<T>> {
    public final int A00;
    public final int A01;
    public final C1892qI A02;
    public final C1855pg A03;

    public abstract int A08();

    public abstract boolean A09(T t);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Eh != com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TrackInfo<T extends com.facebook.ads.redexgen.X.Eh<T>> */
    public AbstractC0366Eh(int i, C1855pg c1855pg, int i2) {
        this.A00 = i;
        this.A03 = c1855pg;
        this.A01 = i2;
        this.A02 = c1855pg.A08(i2);
    }
}
