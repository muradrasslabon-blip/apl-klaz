package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhbh {
    private final boolean zza;
    private final zzgvz zzb;

    public /* synthetic */ zzhbh(boolean z, zzgvz zzgvzVar, byte[] bArr) {
        this.zza = z;
        this.zzb = zzgvzVar;
    }

    public final ListenableFuture zza(Callable callable, Executor executor) {
        return new zzhaw(this.zzb, this.zza, executor, callable);
    }
}
