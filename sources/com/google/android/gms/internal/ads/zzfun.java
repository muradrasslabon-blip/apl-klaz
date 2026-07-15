package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfun implements Runnable {
    final /* synthetic */ zzfuo zza;

    public zzfun(zzfuo zzfuoVar) {
        Objects.requireNonNull(zzfuoVar);
        this.zza = zzfuoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfuo zzfuoVar = this.zza;
        AtomicBoolean atomicBooleanZzf = zzfuoVar.zzf();
        float fZzc = zzfuoVar.zzc();
        atomicBooleanZzf.set(false);
        if (((Float) zzfuoVar.zze().getAndSet(Float.valueOf(fZzc))).floatValue() != fZzc) {
            zzfuoVar.zzd().post(new zzfum(this, fZzc));
        }
    }
}
