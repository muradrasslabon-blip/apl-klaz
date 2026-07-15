package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzaso {
    private final Executor zza;

    public zzaso(Handler handler) {
        this.zza = new zzasm(this, handler);
    }

    public final void zza(zzasx zzasxVar, zzatd zzatdVar, Runnable runnable) {
        zzasxVar.zzp();
        zzasxVar.zzc("post-response");
        ((zzasm) this.zza).zza.post(new zzasn(zzasxVar, zzatdVar, runnable));
    }

    public final void zzb(zzasx zzasxVar, zzatg zzatgVar) {
        zzasxVar.zzc("post-error");
        ((zzasm) this.zza).zza.post(new zzasn(zzasxVar, zzatd.zzb(zzatgVar), null));
    }
}
