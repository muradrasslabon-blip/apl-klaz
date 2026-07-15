package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzake extends zzaff implements zzakn {
    private final long zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;

    private zzake(long j, long j2, int i, int i2, boolean z, boolean z2) {
        super(j, j2, i, i2, false, z2);
        this.zza = j2;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = j == -1 ? -1L : j;
    }

    @Override // com.google.android.gms.internal.ads.zzakn
    public final long zzf(long j) {
        return zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzakn
    public final long zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzakn
    public final int zzh() {
        return this.zzb;
    }

    public final zzake zzi(long j) {
        return new zzake(j, this.zza, this.zzb, this.zzc, false, false);
    }

    public zzake(long j, long j2, int i, int i2, boolean z) {
        this(j, j2, i, i2, false, true);
    }

    public zzake(long j, long j2, zzagm zzagmVar, boolean z) {
        this(j, j2, zzagmVar.zzf, zzagmVar.zzc, false, true);
    }
}
