package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhaf extends zzhah {
    public zzhaf(ListenableFuture listenableFuture, zzhaq zzhaqVar) {
        super(listenableFuture, zzhaqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhah
    public final /* synthetic */ void zze(Object obj) {
        zzk((ListenableFuture) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhah
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) {
        zzhaq zzhaqVar = (zzhaq) obj;
        ListenableFuture listenableFutureZza = zzhaqVar.zza(obj2);
        zzgsw.zzl(listenableFutureZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhaqVar);
        return listenableFutureZza;
    }
}
