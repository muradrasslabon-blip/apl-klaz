package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcpu implements zzimi {
    private final zzcpt zza;

    private zzcpu(zzcpt zzcptVar) {
        this.zza = zzcptVar;
    }

    public static zzcpu zzc(zzcpt zzcptVar) {
        return new zzcpu(zzcptVar);
    }

    public static com.google.android.gms.ads.internal.zza zzd(zzcpt zzcptVar) {
        return new com.google.android.gms.ads.internal.zza(new zzchy(), new zzcgt());
    }

    public final com.google.android.gms.ads.internal.zza zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
