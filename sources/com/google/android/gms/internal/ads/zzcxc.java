package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcxc implements zzimi {
    private final zzcwz zza;

    private zzcxc(zzcwz zzcwzVar) {
        this.zza = zzcwzVar;
    }

    public static zzcxc zzc(zzcwz zzcwzVar) {
        return new zzcxc(zzcwzVar);
    }

    public static zzdfg zzd(zzcwz zzcwzVar) {
        return zzcwzVar.zza();
    }

    public final zzdfg zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
