package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzduo extends zzdtz implements zzdkm {
    private zzdkm zza;

    @Override // com.google.android.gms.internal.ads.zzdkm
    public final synchronized void zzdR() {
        zzdkm zzdkmVar = this.zza;
        if (zzdkmVar != null) {
            zzdkmVar.zzdR();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdkm
    public final synchronized void zzdu() {
        zzdkm zzdkmVar = this.zza;
        if (zzdkmVar != null) {
            zzdkmVar.zzdu();
        }
    }

    public final synchronized void zzn(com.google.android.gms.ads.internal.client.zza zzaVar, zzbnu zzbnuVar, com.google.android.gms.ads.internal.overlay.zzr zzrVar, zzbnw zzbnwVar, com.google.android.gms.ads.internal.overlay.zzad zzadVar, zzdkm zzdkmVar) {
        zzm(zzaVar, zzbnuVar, zzrVar, zzbnwVar, zzadVar);
        this.zza = zzdkmVar;
    }
}
