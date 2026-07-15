package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgfn implements zzhbf {
    final /* synthetic */ zzgfp zza;

    public zzgfn(zzgfp zzgfpVar) {
        Objects.requireNonNull(zzgfpVar);
        this.zza = zzgfpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zza.zzg().zzc((zzgfe) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbf
    public final void zza(Throwable th) {
    }
}
