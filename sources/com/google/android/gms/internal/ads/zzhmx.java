package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhmx {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhmx(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzhmx zzd(zzhmw zzhmwVar, Class cls, Class cls2) {
        return new zzhmv(cls, cls2, zzhmwVar);
    }

    public abstract Object zza(zzhdc zzhdcVar);

    public final Class zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
