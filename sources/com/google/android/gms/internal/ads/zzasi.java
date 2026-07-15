package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzasi implements Runnable {
    final /* synthetic */ zzasx zza;
    final /* synthetic */ zzasj zzb;

    public zzasi(zzasj zzasjVar, zzasx zzasxVar) {
        this.zza = zzasxVar;
        Objects.requireNonNull(zzasjVar);
        this.zzb = zzasjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzb().put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
