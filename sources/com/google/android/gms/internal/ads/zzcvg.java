package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzcvg {
    private final zzcxf zza;
    private final View zzb;
    private final zzfju zzc;
    private final zzcki zzd;

    public zzcvg(View view, zzcki zzckiVar, zzcxf zzcxfVar, zzfju zzfjuVar) {
        this.zzb = view;
        this.zzd = zzckiVar;
        this.zza = zzcxfVar;
        this.zzc = zzfjuVar;
    }

    public final zzcki zza() {
        return this.zzd;
    }

    public final View zzb() {
        return this.zzb;
    }

    public final zzcxf zzc() {
        return this.zza;
    }

    public final zzfju zzd() {
        return this.zzc;
    }

    public zzddr zze(Set set) {
        return new zzddr(set);
    }
}
