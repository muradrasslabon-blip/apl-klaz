package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgts {
    public static zzgto zza(zzgto zzgtoVar) {
        return ((zzgtoVar instanceof zzgtr) || (zzgtoVar instanceof zzgtp)) ? zzgtoVar : zzgtoVar instanceof Serializable ? new zzgtp(zzgtoVar) : new zzgtr(zzgtoVar);
    }
}
