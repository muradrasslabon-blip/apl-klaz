package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcej {
    public final ListenableFuture zza(Context context, int i) {
        zzcfk zzcfkVar = new zzcfk();
        com.google.android.gms.ads.internal.client.zzay.zza();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzA(context)) {
            zzcff.zza.execute(new zzcei(this, context, zzcfkVar));
        }
        return zzcfkVar;
    }
}
