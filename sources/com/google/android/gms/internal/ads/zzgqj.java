package com.google.android.gms.internal.ads;

import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgqj extends zzgrl {
    private final String zza;
    private final String zzb;

    public /* synthetic */ zzgqj(String str, String str2, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgrl) {
            zzgrl zzgrlVar = (zzgrl) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzgrlVar.zza()) : zzgrlVar.zza() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzgrlVar.zzb()) : zzgrlVar.zzb() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 49 + String.valueOf(str2).length() + 1);
        c.A(sb, "OverlayDisplayUpdateRequest{sessionToken=", str, ", appId=", str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgrl
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgrl
    public final String zzb() {
        return this.zzb;
    }
}
