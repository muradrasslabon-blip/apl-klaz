package com.google.android.gms.internal.ads;

import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcn extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzcn(String str, zzcl zzclVar) {
        String strValueOf = String.valueOf(zzclVar);
        super(c.k(new StringBuilder(str.length() + 1 + strValueOf.length()), str, " ", strValueOf));
    }
}
