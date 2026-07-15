package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzasv implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzasx zzc;

    public zzasv(zzasx zzasxVar, String str, long j) {
        this.zza = str;
        this.zzb = j;
        Objects.requireNonNull(zzasxVar);
        this.zzc = zzasxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzasx zzasxVar = this.zzc;
        zzasxVar.zzx().zza(this.zza, this.zzb);
        zzasxVar.zzx().zzb(zzasxVar.toString());
    }
}
