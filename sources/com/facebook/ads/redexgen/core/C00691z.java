package com.facebook.ads.redexgen.core;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C00691z {
    public final AudioAttributes A00;

    public C00691z(C1898qQ c1898qQ) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c1898qQ.A02).setFlags(c1898qQ.A03).setUsage(c1898qQ.A05);
        if (C5C.A02 >= 29) {
            C00671x.A00(usage, c1898qQ.A01);
        }
        if (C5C.A02 >= 32) {
            C00681y.A00(usage, c1898qQ.A04);
        }
        this.A00 = usage.build();
    }
}
