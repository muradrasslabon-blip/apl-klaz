package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdis implements zzimi {
    private final zzdif zza;

    private zzdis(zzdif zzdifVar) {
        this.zza = zzdifVar;
    }

    public static zzdis zza(zzdif zzdifVar) {
        return new zzdis(zzdifVar);
    }

    public static Set zzc(zzdif zzdifVar) {
        return zzdifVar.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return this.zza.zzm();
    }
}
