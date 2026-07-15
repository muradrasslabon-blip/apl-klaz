package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzagr implements zzags {
    private final long zza;
    private final zzagq zzb;

    public zzagr(long j, long j2) {
        this.zza = j;
        zzagt zzagtVar = j2 == 0 ? zzagt.zza : new zzagt(0L, j2);
        this.zzb = new zzagq(zzagtVar, zzagtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzags
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzags
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzags
    public final zzagq zzc(long j) {
        return this.zzb;
    }
}
