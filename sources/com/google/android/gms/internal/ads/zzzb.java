package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzzb implements zzyu {
    private final zzyu zza;
    private final long zzb;

    public zzzb(zzyu zzyuVar, long j) {
        this.zza = zzyuVar;
        this.zzb = j;
    }

    public final zzyu zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzyu
    public final boolean zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzyu
    public final void zzc() {
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzyu
    public final int zzd(zzlq zzlqVar, zzip zzipVar, int i) {
        int iZzd = this.zza.zzd(zzlqVar, zzipVar, i);
        if (iZzd != -4) {
            return iZzd;
        }
        zzipVar.zze += this.zzb;
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzyu
    public final int zze(long j) {
        return this.zza.zze(j - this.zzb);
    }
}
