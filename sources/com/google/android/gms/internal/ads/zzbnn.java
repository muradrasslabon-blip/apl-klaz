package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbnn extends zzbms {
    final /* synthetic */ zzbnp zza;

    public /* synthetic */ zzbnn(zzbnp zzbnpVar, byte[] bArr) {
        Objects.requireNonNull(zzbnpVar);
        this.zza = zzbnpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zze(zzbmj zzbmjVar, String str) {
        zzbnp zzbnpVar = this.zza;
        if (zzbnpVar.zzd() == null) {
            return;
        }
        zzbnpVar.zzd().zzc(zzbnpVar.zze(zzbmjVar), str);
    }
}
