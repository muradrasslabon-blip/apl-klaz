package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzhba extends zzhbj {
    public static zzhba zzw(ListenableFuture listenableFuture) {
        return listenableFuture instanceof zzhba ? (zzhba) listenableFuture : new zzhbb(listenableFuture);
    }
}
