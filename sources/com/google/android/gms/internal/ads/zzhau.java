package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhau extends zzhav {
    final /* synthetic */ zzhaw zza;
    private final Callable zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhau(zzhaw zzhawVar, Callable callable, Executor executor) {
        super(zzhawVar, executor);
        Objects.requireNonNull(zzhawVar);
        this.zza = zzhawVar;
        this.zzc = callable;
    }

    @Override // com.google.android.gms.internal.ads.zzhbp
    public final Object zza() {
        return this.zzc.call();
    }

    @Override // com.google.android.gms.internal.ads.zzhav
    public final void zzb(Object obj) {
        this.zza.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbp
    public final String zzc() {
        return this.zzc.toString();
    }
}
