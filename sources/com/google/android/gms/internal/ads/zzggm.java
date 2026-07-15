package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzggm implements zzimi {
    private final zzimr zza;

    private zzggm(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzggm zza(zzimr zzimrVar) {
        return new zzggm(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        DisplayMetrics displayMetrics = ((Context) this.zza.zzb()).getResources().getDisplayMetrics();
        zzimq.zzb(displayMetrics);
        return displayMetrics;
    }
}
