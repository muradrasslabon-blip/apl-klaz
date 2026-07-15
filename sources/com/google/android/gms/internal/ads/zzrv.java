package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzrv extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzv zzc;

    public zzrv(int i, zzv zzvVar, boolean z) {
        super(i.c(i, "AudioTrack write failed: ", new StringBuilder(String.valueOf(i).length() + 25)));
        this.zzb = z;
        this.zza = i;
        this.zzc = zzvVar;
    }
}
