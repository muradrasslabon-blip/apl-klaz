package com.google.android.gms.internal.ads;

import com.google.android.ads.mediationtestsuite.dataobjects.AdUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcxx {
    private final zzfke zza;
    private final zzfjt zzb;
    private final String zzc;

    public zzcxx(zzfke zzfkeVar, zzfjt zzfjtVar, String str) {
        this.zza = zzfkeVar;
        this.zzb = zzfjtVar;
        this.zzc = str == null ? AdUnit.GOOGLE_ADAPTER_CLASS : str;
    }

    public final zzfke zza() {
        return this.zza;
    }

    public final zzfjt zzb() {
        return this.zzb;
    }

    public final zzfjw zzc() {
        return this.zza.zzb.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }
}
