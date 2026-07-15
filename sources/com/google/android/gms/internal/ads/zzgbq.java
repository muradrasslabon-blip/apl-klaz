package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgbq {
    private final String zza;
    private final long zzb;

    public zzgbq() {
        this.zza = null;
        this.zzb = -1L;
    }

    public final String zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zza != null && this.zzb > 0;
    }

    public zzgbq(String str, long j) {
        this.zza = str;
        this.zzb = j;
    }
}
