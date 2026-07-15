package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhex {
    public static final zzhex zza = new zzhex("SHA1");
    public static final zzhex zzb = new zzhex("SHA224");
    public static final zzhex zzc = new zzhex("SHA256");
    public static final zzhex zzd = new zzhex("SHA384");
    public static final zzhex zze = new zzhex("SHA512");
    private final String zzf;

    private zzhex(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
