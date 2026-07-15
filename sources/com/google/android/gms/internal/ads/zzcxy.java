package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcxy implements zzimi {
    private final zzcxx zza;

    private zzcxy(zzcxx zzcxxVar) {
        this.zza = zzcxxVar;
    }

    public static zzcxy zzc(zzcxx zzcxxVar) {
        return new zzcxy(zzcxxVar);
    }

    public static zzfjt zzd(zzcxx zzcxxVar) {
        zzfjt zzfjtVarZzb = zzcxxVar.zzb();
        zzimq.zzb(zzfjtVarZzb);
        return zzfjtVarZzb;
    }

    public final zzfjt zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
