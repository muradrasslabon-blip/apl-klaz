package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzerd {
    private final zzdmu zza;

    public zzerd(zzdmu zzdmuVar) {
        this.zza = zzdmuVar;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfke zzfkeVar, zzfjt zzfjtVar, View view, zzeqz zzeqzVar) {
        zzerb zzerbVar = new zzerb(this, new zzera(this, zzfjtVar));
        zzdlo zzdloVarZzd = this.zza.zzd(new zzcxx(zzfkeVar, zzfjtVar, null), zzerbVar);
        zzeqzVar.zzd(new zzerc(this, zzdloVarZzd));
        return zzdloVarZzd.zzh();
    }
}
