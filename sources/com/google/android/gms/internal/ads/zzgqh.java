package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.icy.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgqh extends zzgri {
    private final int zza;
    private final String zzb;
    private final int zzc;

    public /* synthetic */ zzgqh(int i, String str, int i2, byte[] bArr) {
        this.zza = i;
        this.zzb = str;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgri) {
            zzgri zzgriVar = (zzgri) obj;
            if (this.zza == zzgriVar.zza() && ((str = this.zzb) != null ? str.equals(zzgriVar.zzb()) : zzgriVar.zzb() == null) && this.zzc == zzgriVar.zzc()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        return this.zzc ^ (((str == null ? 0 : str.hashCode()) ^ ((this.zza ^ 1000003) * 1000003)) * 1000003);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(b.d(length, 46, length2, 9, String.valueOf(i2).length()) + 1);
        sb.append("OverlayDisplayState{statusCode=");
        sb.append(i);
        sb.append(", sessionToken=");
        sb.append(str);
        return b.o(sb, ", uiMode=", i2, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final int zzc() {
        return this.zzc;
    }
}
