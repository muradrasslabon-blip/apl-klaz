package com.google.android.gms.ads.nonagon.devicetier;

import com.google.android.gms.internal.ads.zzcng;
import com.google.android.gms.internal.ads.zzimi;
import com.google.android.gms.internal.ads.zzimr;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zza implements zzimi {
    private final zzimr zza;

    private zza(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zza zza(zzimr zzimrVar) {
        return new zza(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new DeviceTierManager(((zzcng) this.zza).zza());
    }
}
