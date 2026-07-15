package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdnr implements zzimi {
    private final zzimr zza;

    private zzdnr(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzdnr zza(zzimr zzimrVar) {
        return new zzdnr(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((zzdno) this.zza).zza().zzd() != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
        zzimq.zzb(setSingleton);
        return setSingleton;
    }
}
