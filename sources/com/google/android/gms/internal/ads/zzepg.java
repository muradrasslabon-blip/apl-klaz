package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzepg extends zzbwl {
    private final zzelj zza;

    public /* synthetic */ zzepg(zzeph zzephVar, zzelj zzeljVar, byte[] bArr) {
        Objects.requireNonNull(zzephVar);
        this.zza = zzeljVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zze() {
        ((zzemv) this.zza.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzf(String str) {
        ((zzemv) this.zza.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbwm
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) {
        ((zzemv) this.zza.zzc).zzx(zzeVar);
    }
}
