package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcvi implements zzimi {
    private final zzcvg zza;

    private zzcvi(zzcvg zzcvgVar) {
        this.zza = zzcvgVar;
    }

    public static zzcvi zzc(zzcvg zzcvgVar) {
        return new zzcvi(zzcvgVar);
    }

    public static View zzd(zzcvg zzcvgVar) {
        View viewZzb = zzcvgVar.zzb();
        zzimq.zzb(viewZzb);
        return viewZzb;
    }

    public final View zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
