package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhug {
    public static final zzhug zza = new zzhug("SHA256");
    public static final zzhug zzb = new zzhug("SHA384");
    public static final zzhug zzc = new zzhug("SHA512");
    private final String zzd;

    private zzhug(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
