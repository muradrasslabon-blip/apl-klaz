package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzasn implements Runnable {
    private final zzasx zza;
    private final zzatd zzb;
    private final Runnable zzc;

    public zzasn(zzasx zzasxVar, zzatd zzatdVar, Runnable runnable) {
        this.zza = zzasxVar;
        this.zzb = zzatdVar;
        this.zzc = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzasx zzasxVar = this.zza;
        zzasxVar.zzl();
        zzatd zzatdVar = this.zzb;
        if (zzatdVar.zzc()) {
            zzasxVar.zzs(zzatdVar.zza);
        } else {
            zzasxVar.zzt(zzatdVar.zzc);
        }
        if (zzatdVar.zzd) {
            zzasxVar.zzc("intermediate-response");
        } else {
            zzasxVar.zzd("done");
        }
        Runnable runnable = this.zzc;
        if (runnable != null) {
            runnable.run();
        }
    }
}
