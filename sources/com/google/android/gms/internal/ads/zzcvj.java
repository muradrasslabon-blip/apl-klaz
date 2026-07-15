package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcvj implements zzimi {
    private final zzcvg zza;

    private zzcvj(zzcvg zzcvgVar) {
        this.zza = zzcvgVar;
    }

    public static zzcvj zzc(zzcvg zzcvgVar) {
        return new zzcvj(zzcvgVar);
    }

    public static zzfju zzd(zzcvg zzcvgVar) {
        zzfju zzfjuVarZzd = zzcvgVar.zzd();
        zzimq.zzb(zzfjuVarZzd);
        return zzfjuVarZzd;
    }

    public final zzfju zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
