package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzkx implements zzma {
    private final Object zza;
    private zzbf zzb;

    public zzkx(Object obj, zzwx zzwxVar) {
        this.zza = obj;
        this.zzb = zzwxVar.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzma
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzma
    public final zzbf zzb() {
        return this.zzb;
    }

    public final void zzc(zzbf zzbfVar) {
        this.zzb = zzbfVar;
    }
}
