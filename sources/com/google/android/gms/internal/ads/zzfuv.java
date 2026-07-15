package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfuv {
    private final zzfwj zza;
    private final String zzb;
    private final zzfub zzc;
    private final String zzd = "Ad overlay";

    public zzfuv(View view, zzfub zzfubVar, String str) {
        this.zza = new zzfwj(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzfubVar;
    }

    public final zzfwj zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzfub zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }
}
