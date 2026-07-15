package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfob {
    final Runnable zza;
    final long zzb;
    ScheduledFuture zzc;
    final /* synthetic */ zzfoc zzd;

    public zzfob(zzfoc zzfocVar, Runnable runnable, long j) {
        Objects.requireNonNull(zzfocVar);
        this.zzd = zzfocVar;
        this.zza = runnable;
        this.zzb = j;
    }
}
