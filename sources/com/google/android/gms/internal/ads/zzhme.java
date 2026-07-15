package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhme {
    private static final zzhme zza = new zzhme();
    private static final zzhmd zzb = new zzhmd(null);
    private final AtomicReference zzc = new AtomicReference();

    public static zzhme zza() {
        return zza;
    }

    public final zzhlw zzb() {
        zzhlw zzhlwVar = (zzhlw) this.zzc.get();
        return zzhlwVar == null ? zzb : zzhlwVar;
    }
}
