package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcnf implements zzimi {
    private final zzimr zza;

    private zzcnf(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzcnf zza(zzimr zzimrVar) {
        return new zzcnf(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        ApplicationInfo applicationInfo = ((zzcng) this.zza).zza().getApplicationInfo();
        zzimq.zzb(applicationInfo);
        return applicationInfo;
    }
}
