package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdbp {
    private final Context zza;
    private final zzfkm zzb;
    private final Bundle zzc;
    private final zzfkf zzd;
    private final zzdbi zze;
    private final zzell zzf;

    public /* synthetic */ zzdbp(zzdbo zzdboVar, byte[] bArr) {
        this.zza = zzdboVar.zzh();
        this.zzb = zzdboVar.zzi();
        this.zzc = zzdboVar.zzj();
        this.zzd = zzdboVar.zzk();
        this.zze = zzdboVar.zzl();
        this.zzf = zzdboVar.zzm();
    }

    public final zzdbo zza() {
        zzdbo zzdboVar = new zzdbo();
        zzdboVar.zza(this.zza);
        zzdboVar.zzb(this.zzb);
        zzdboVar.zzc(this.zzc);
        zzdboVar.zzd(this.zze);
        zzdboVar.zzg(this.zzf);
        return zzdboVar;
    }

    public final zzfkm zzb() {
        return this.zzb;
    }

    public final zzfkf zzc() {
        return this.zzd;
    }

    public final Bundle zzd() {
        return this.zzc;
    }

    public final zzdbi zze() {
        return this.zze;
    }

    public final Context zzf(Context context) {
        return this.zza;
    }

    public final zzell zzg(String str) {
        zzell zzellVar = this.zzf;
        return zzellVar != null ? zzellVar : new zzell(str);
    }
}
