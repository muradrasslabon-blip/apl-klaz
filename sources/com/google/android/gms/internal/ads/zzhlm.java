package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhlm {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhlm(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzhlm zzd(zzhll zzhllVar, Class cls, Class cls2) {
        return new zzhlk(cls, cls2, zzhllVar);
    }

    public abstract zzhnj zza(zzhdc zzhdcVar, zzhdx zzhdxVar);

    public final Class zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
