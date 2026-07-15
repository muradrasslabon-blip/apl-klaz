package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcsc implements zzimi {
    private final zzimr zza;

    private zzcsc(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzcsc zza(zzimr zzimrVar) {
        return new zzcsc(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcsb((DeviceTierManager) this.zza.zzb());
    }
}
