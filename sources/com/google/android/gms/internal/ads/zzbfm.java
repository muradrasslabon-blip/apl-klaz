package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbfm {
    final long zza;
    final String zzb;
    final int zzc;

    public zzbfm(long j, String str, int i) {
        this.zza = j;
        this.zzb = str;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbfm)) {
            return false;
        }
        zzbfm zzbfmVar = (zzbfm) obj;
        return zzbfmVar.zza == this.zza && zzbfmVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
