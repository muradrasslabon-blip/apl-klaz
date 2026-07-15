package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzyn implements zzabc {
    public long zza;
    public long zzb;
    public zzabb zzc;
    public zzyn zzd;

    public zzyn(long j, int i) {
        zza(j, 65536);
    }

    public final void zza(long j, int i) {
        zzgsw.zzi(this.zzc == null);
        this.zza = j;
        this.zzb = j + 65536;
    }

    public final int zzb(long j) {
        long j2 = j - this.zza;
        int i = this.zzc.zzb;
        return (int) j2;
    }

    public final zzyn zzc() {
        this.zzc = null;
        zzyn zzynVar = this.zzd;
        this.zzd = null;
        return zzynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabc
    public final zzabb zzd() {
        zzabb zzabbVar = this.zzc;
        zzabbVar.getClass();
        return zzabbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabc
    public final zzabc zze() {
        zzyn zzynVar = this.zzd;
        if (zzynVar == null || zzynVar.zzc == null) {
            return null;
        }
        return zzynVar;
    }
}
