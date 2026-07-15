package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbno extends zzbmv {
    final /* synthetic */ zzbnp zza;

    public /* synthetic */ zzbno(zzbnp zzbnpVar, byte[] bArr) {
        Objects.requireNonNull(zzbnpVar);
        this.zza = zzbnpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmw
    public final void zze(zzbmj zzbmjVar) {
        zzbnp zzbnpVar = this.zza;
        zzbnpVar.zzc().zzb(zzbnpVar.zze(zzbmjVar));
    }
}
