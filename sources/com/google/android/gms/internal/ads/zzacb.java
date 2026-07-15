package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zzacb extends Executor {
    static zzacb zzb(Executor executor, zzds zzdsVar) {
        return new zzaca(executor, zzdsVar);
    }

    void zza();
}
