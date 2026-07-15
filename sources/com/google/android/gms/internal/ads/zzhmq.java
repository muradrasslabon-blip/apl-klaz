package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhmq {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhmq(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzhmq zzd(zzhmp zzhmpVar, Class cls, Class cls2) {
        return new zzhmo(cls, cls2, zzhmpVar);
    }

    public abstract zzhnj zza(zzhdt zzhdtVar);

    public final Class zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
