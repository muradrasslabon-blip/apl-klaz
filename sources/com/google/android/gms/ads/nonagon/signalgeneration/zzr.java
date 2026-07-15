package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdky;
import com.google.android.gms.internal.ads.zzdyu;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzr implements zzdky {
    private final zzdyu zza;
    private final zzq zzb;
    private final String zzc;

    public zzr(zzdyu zzdyuVar, zzq zzqVar, String str) {
        this.zza = zzdyuVar;
        this.zzb = zzqVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    public final void zzd(zzbc zzbcVar) {
        if (zzbcVar == null) {
            return;
        }
        this.zzb.zza(this.zzc, zzbcVar.zzb, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    public final void zze(String str) {
    }
}
