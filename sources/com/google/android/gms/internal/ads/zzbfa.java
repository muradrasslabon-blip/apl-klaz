package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbfa implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzbfe zzb;

    public zzbfa(zzbfe zzbfeVar, View view) {
        this.zza = view;
        Objects.requireNonNull(zzbfeVar);
        this.zzb = zzbfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
