package com.google.android.gms.internal.ads;

import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzio extends IllegalStateException {
    public zzio(int i, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21 + String.valueOf(i2).length() + 1);
        c.x(sb, "Buffer too small (", i, " < ", i2);
        sb.append(")");
        super(sb.toString());
    }
}
