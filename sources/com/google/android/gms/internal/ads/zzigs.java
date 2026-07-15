package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzigs extends Exception {
    public zzigs(int i, int i2) {
        super(b.n(new StringBuilder(String.valueOf(i).length() + 32 + String.valueOf(i2).length()), i, "Unpaired surrogate at index ", i2, " of "));
    }
}
