package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhwd {
    public static final zzhwd zza = new zzhwd("SHA256");
    public static final zzhwd zzb = new zzhwd("SHA384");
    public static final zzhwd zzc = new zzhwd("SHA512");
    private final String zzd;

    private zzhwd(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
