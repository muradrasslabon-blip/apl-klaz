package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzajl extends zzajh {
    public final String zza;
    public final byte[] zzb;

    public zzajl(String str, byte[] bArr) {
        super("PRIV");
        this.zza = str;
        this.zzb = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajl.class == obj.getClass()) {
            zzajl zzajlVar = (zzajl) obj;
            if (Objects.equals(this.zza, zzajlVar.zza) && Arrays.equals(this.zzb, zzajlVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() + 527;
        return Arrays.hashCode(this.zzb) + (iHashCode * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzajh
    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        String str2 = this.zza;
        return c.k(new StringBuilder(str2.length() + length + 8), str, ": owner=", str2);
    }
}
