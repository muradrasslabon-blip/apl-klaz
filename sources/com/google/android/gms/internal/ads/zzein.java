package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzein {
    private final zzeij zza;
    private final zzhbs zzb;

    public zzein(zzeij zzeijVar, zzhbs zzhbsVar) {
        this.zza = zzeijVar;
        this.zzb = zzhbsVar;
    }

    public final void zza(zzfny zzfnyVar) {
        final zzeij zzeijVar = this.zza;
        Objects.requireNonNull(zzeijVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzeim
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzeijVar.getWritableDatabase();
            }
        };
        zzhbs zzhbsVar = this.zzb;
        zzhbi.zzr(zzhbsVar.submit(callable), new zzeil(this, zzfnyVar), zzhbsVar);
    }
}
