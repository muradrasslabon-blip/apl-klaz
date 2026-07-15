package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeus {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private zzeur zzb;

    public final void zza(boolean z) {
        this.zza.set(true);
    }

    public final boolean zzb() {
        return this.zza.get();
    }

    public final void zzc(zzeur zzeurVar) {
        this.zzb = zzeurVar;
    }

    public final zzeur zzd() {
        return this.zzb;
    }
}
