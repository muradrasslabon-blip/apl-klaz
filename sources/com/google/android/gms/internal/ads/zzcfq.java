package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcfq implements zzhbf {
    final /* synthetic */ zzcfo zza;
    final /* synthetic */ zzcfm zzb;

    public zzcfq(zzcfr zzcfrVar, zzcfo zzcfoVar, zzcfm zzcfmVar) {
        this.zza = zzcfoVar;
        this.zzb = zzcfmVar;
        Objects.requireNonNull(zzcfrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final void zza(Throwable th) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final void zzb(Object obj) {
        this.zza.zza(obj);
    }
}
