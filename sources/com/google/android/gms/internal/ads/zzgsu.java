package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgsu implements Serializable {
    public static zzgsu zzc() {
        return zzgsd.zza;
    }

    public static zzgsu zzd(Object obj) {
        return obj == null ? zzgsd.zza : new zzgtb(obj);
    }

    public abstract Object zza(Object obj);

    public abstract zzgsu zzb(zzgsn zzgsnVar);
}
