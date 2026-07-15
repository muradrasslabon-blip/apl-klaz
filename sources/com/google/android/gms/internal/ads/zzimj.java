package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzimj implements zzimi, zzimc {
    private static final zzimj zza = new zzimj(null);
    private final Object zzb;

    private zzimj(Object obj) {
        this.zzb = obj;
    }

    public static zzimi zza(Object obj) {
        zzimq.zza(obj, "instance cannot be null");
        return new zzimj(obj);
    }

    public static zzimi zzc(Object obj) {
        return obj == null ? zza : new zzimj(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final Object zzb() {
        return this.zzb;
    }
}
