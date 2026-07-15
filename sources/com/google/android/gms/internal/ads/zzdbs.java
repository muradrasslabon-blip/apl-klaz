package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdbs implements zzimi {
    private final zzdbp zza;

    private zzdbs(zzdbp zzdbpVar) {
        this.zza = zzdbpVar;
    }

    public static zzdbs zzc(zzdbp zzdbpVar) {
        return new zzdbs(zzdbpVar);
    }

    public final Bundle zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
