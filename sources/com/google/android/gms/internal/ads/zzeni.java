package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzeni extends zzbwf {
    private final zzelj zza;

    public /* synthetic */ zzeni(zzenj zzenjVar, zzelj zzeljVar, byte[] bArr) {
        Objects.requireNonNull(zzenjVar);
        this.zza = zzeljVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zze() {
        ((zzemv) this.zza.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzf(String str) {
        ((zzemv) this.zza.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) {
        ((zzemv) this.zza.zzc).zzx(zzeVar);
    }
}
