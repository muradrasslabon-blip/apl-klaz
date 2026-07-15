package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zziev {
    private final zzieu zza;

    private zziev(zzigu zziguVar, Object obj, zzigu zziguVar2, Object obj2) {
        this.zza = new zzieu(zziguVar, "", zziguVar2, obj2);
    }

    public static zziev zza(zzigu zziguVar, Object obj, zzigu zziguVar2, Object obj2) {
        return new zziev(zziguVar, "", zziguVar2, obj2);
    }

    public static void zzb(zzicw zzicwVar, zzieu zzieuVar, Object obj, Object obj2) {
        zzidg.zzf(zzicwVar, zzieuVar.zza, 1, obj);
        zzidg.zzf(zzicwVar, zzieuVar.zzc, 2, obj2);
    }

    public static int zzc(zzieu zzieuVar, Object obj, Object obj2) {
        return zzidg.zzh(zzieuVar.zza, 1, obj) + zzidg.zzh(zzieuVar.zzc, 2, obj2);
    }

    public final int zzd(int i, Object obj, Object obj2) {
        zzieu zzieuVar = this.zza;
        int iZzF = zzicw.zzF(i << 3);
        int iZzc = zzc(zzieuVar, obj, obj2);
        return b.b(iZzc, iZzc, iZzF);
    }

    public final zzieu zze() {
        return this.zza;
    }
}
