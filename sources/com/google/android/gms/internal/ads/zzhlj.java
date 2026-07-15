package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhlj {
    private final zziam zza;
    private final Class zzb;

    public /* synthetic */ zzhlj(zziam zziamVar, Class cls, byte[] bArr) {
        this.zza = zziamVar;
        this.zzb = cls;
    }

    public static zzhlj zzd(zzhli zzhliVar, zziam zziamVar, Class cls) {
        return new zzhlh(zziamVar, cls, zzhliVar);
    }

    public abstract zzhdc zza(zzhnj zzhnjVar, zzhdx zzhdxVar);

    public final zziam zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
