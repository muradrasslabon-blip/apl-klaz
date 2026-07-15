package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzczj implements zzdia, zzddt {
    private final Clock zza;
    private final zzczl zzb;
    private final zzfkm zzc;
    private final String zzd;

    public zzczj(Clock clock, zzczl zzczlVar, zzfkm zzfkmVar, String str) {
        this.zza = clock;
        this.zzb = zzczlVar;
        this.zzc = zzfkmVar;
        this.zzd = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdia
    public final void zza() {
        this.zzb.zzd(this.zzd, this.zza.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.ads.zzddt
    public final void zzg() {
        Clock clock = this.zza;
        this.zzb.zze(this.zzc.zzg, this.zzd, clock.elapsedRealtime());
    }
}
