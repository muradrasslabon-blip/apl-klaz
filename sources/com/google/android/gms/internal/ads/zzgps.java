package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.braze.l1;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgps {
    private final zzgeq zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private long zzc = -1;
    private long zzd = -1;
    private Throwable zze = null;
    private final int zzf;

    public zzgps(int i, zzgbx zzgbxVar, zzgeq zzgeqVar) {
        this.zzf = i;
        this.zza = zzgeqVar;
    }

    public final void zza() {
        if (this.zzb.get()) {
            l1.a("Finished trace.");
        } else {
            this.zzc = SystemClock.uptimeMillis();
        }
    }

    public final void zzb(Throwable th) {
        if (this.zzb.get()) {
            l1.a("Finished trace.");
        } else {
            this.zze = th;
        }
    }

    public final void zzc() {
        AtomicBoolean atomicBoolean = this.zzb;
        if (atomicBoolean.getAndSet(true)) {
            l1.a("Finished trace.");
            return;
        }
        this.zzd = SystemClock.uptimeMillis();
        this.zza.zzb(this.zzf - 1, atomicBoolean.get() ? this.zzd - this.zzc : -1L, this.zze, null);
    }
}
