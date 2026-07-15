package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbya extends zzbms {
    final /* synthetic */ zzbyc zza;

    public /* synthetic */ zzbya(zzbyc zzbycVar, byte[] bArr) {
        Objects.requireNonNull(zzbycVar);
        this.zza = zzbycVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zze(zzbmj zzbmjVar, String str) {
        zzbyc zzbycVar = this.zza;
        if (zzbycVar.zze() == null) {
            return;
        }
        zzbycVar.zze().onCustomClick(zzbycVar.zzc(zzbmjVar), str);
    }
}
