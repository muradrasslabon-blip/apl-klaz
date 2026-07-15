package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgzz extends zzhaa {
    public zzgzz(ListenableFuture listenableFuture, Class cls, zzgsn zzgsnVar) {
        super(listenableFuture, cls, zzgsnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhaa
    public final void zze(Object obj) {
        zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhaa
    public final /* synthetic */ Object zzf(Object obj, Throwable th) {
        return ((zzgsn) obj).apply(th);
    }
}
