package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbkw {
    private static final AtomicReference zza = new AtomicReference();
    private static final AtomicReference zzb = new AtomicReference();

    static {
        new AtomicBoolean();
    }

    public static zzbku zza() {
        return (zzbku) zza.get();
    }

    public static zzbkv zzb() {
        return (zzbkv) zzb.get();
    }

    public static void zzc(zzbku zzbkuVar) {
        zza.set(zzbkuVar);
    }
}
