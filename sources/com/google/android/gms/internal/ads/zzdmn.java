package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdmn implements zzimi {
    private final zzdlr zza;
    private final zzimr zzb;

    private zzdmn(zzdlr zzdlrVar, zzimr zzimrVar) {
        this.zza = zzdlrVar;
        this.zzb = zzimrVar;
    }

    public static zzdmn zza(zzdlr zzdlrVar, zzimr zzimrVar) {
        return new zzdmn(zzdlrVar, zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return this.zza.zzg((Executor) this.zzb.zzb());
    }
}
