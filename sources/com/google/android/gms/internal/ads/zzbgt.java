package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbgt extends zzcfk {
    final /* synthetic */ zzbgz zza;

    public zzbgt(zzbgz zzbgzVar) {
        Objects.requireNonNull(zzbgzVar);
        this.zza = zzbgzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcfk, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        this.zza.zzb();
        return super.cancel(z);
    }
}
