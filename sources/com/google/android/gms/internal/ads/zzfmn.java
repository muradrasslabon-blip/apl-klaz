package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfmn implements zzfml {
    private final String zza;

    public zzfmn(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfml
    public final boolean equals(Object obj) {
        if (obj instanceof zzfmn) {
            return this.zza.equals(((zzfmn) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfml
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
