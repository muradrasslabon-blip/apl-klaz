package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgxt implements Comparator {
    public static zzgxt zzb() {
        return zzgxr.zza;
    }

    public static zzgxt zzc(Comparator comparator) {
        return new zzgvi(comparator);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public zzgxt zza() {
        return new zzgyc(this);
    }

    public final zzgxt zzd(zzgsn zzgsnVar) {
        return new zzguu(zzgsnVar, this);
    }
}
