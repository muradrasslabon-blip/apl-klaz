package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzpz {
    public static final zzpz zza;
    public final String zzb;
    private final zzpy zzc;

    static {
        new zzpz("");
        zza = new zzpz("preload");
    }

    public zzpz(String str) {
        this.zzb = str;
        this.zzc = Build.VERSION.SDK_INT >= 31 ? new zzpy() : null;
    }

    public final synchronized LogSessionId zza() {
        zzpy zzpyVar;
        zzpyVar = this.zzc;
        if (zzpyVar == null) {
            throw null;
        }
        return zzpyVar.zza;
    }

    public final synchronized void zzb(LogSessionId logSessionId) {
        zzpy zzpyVar = this.zzc;
        if (zzpyVar == null) {
            throw null;
        }
        zzgsw.zzi(zzpyVar.zza.equals(LogSessionId.LOG_SESSION_ID_NONE));
        zzpyVar.zza = logSessionId;
    }
}
