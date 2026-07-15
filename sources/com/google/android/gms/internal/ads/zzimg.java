package com.google.android.gms.internal.ads;

import com.google.gson.internal.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzimg implements zzimi {
    private zzimr zza;

    public static void zza(zzimr zzimrVar, zzimr zzimrVar2) {
        zzimg zzimgVar = (zzimg) zzimrVar;
        if (zzimgVar.zza == null) {
            zzimgVar.zza = zzimrVar2;
        } else {
            b.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final Object zzb() {
        zzimr zzimrVar = this.zza;
        if (zzimrVar != null) {
            return zzimrVar.zzb();
        }
        b.r();
        return null;
    }
}
