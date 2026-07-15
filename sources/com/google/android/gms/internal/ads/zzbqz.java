package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbqz implements Runnable {
    final /* synthetic */ zzbrc zza;

    public zzbqz(zzbrc zzbrcVar) {
        Objects.requireNonNull(zzbrcVar);
        this.zza = zzbrcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}
