package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfoj {
    public static final zzfop zza(ListenableFuture listenableFuture, Object obj, zzfoq zzfoqVar) {
        return new zzfop(zzfoqVar, obj, null, zzfoq.zza, Collections.EMPTY_LIST, listenableFuture, null);
    }

    public static final zzfop zzb(Callable callable, Object obj, zzfoq zzfoqVar) {
        return zzc(callable, zzfoqVar.zze(), obj, zzfoqVar);
    }

    public static final zzfop zzc(Callable callable, zzhbs zzhbsVar, Object obj, zzfoq zzfoqVar) {
        return new zzfop(zzfoqVar, obj, null, zzfoq.zza, Collections.EMPTY_LIST, zzhbsVar.submit(callable), null);
    }

    public static final zzfop zzd(final zzfoe zzfoeVar, zzhbs zzhbsVar, Object obj, zzfoq zzfoqVar) {
        return zzc(new Callable() { // from class: com.google.android.gms.internal.ads.zzfoi
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzfoeVar.zza();
                return null;
            }
        }, zzhbsVar, obj, zzfoqVar);
    }
}
