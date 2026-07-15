package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdlw implements zzimi {
    private final zzdlr zza;

    private zzdlw(zzdlr zzdlrVar) {
        this.zza = zzdlrVar;
    }

    public static zzdlw zzc(zzdlr zzdlrVar) {
        return new zzdlw(zzdlrVar);
    }

    public final View zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
