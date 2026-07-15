package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhhu extends zzhel {
    private final zzhht zza;
    private final int zzb;

    private zzhhu(zzhht zzhhtVar, int i) {
        this.zza = zzhhtVar;
        this.zzb = i;
    }

    public static zzhhu zzb(zzhht zzhhtVar, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new zzhhu(zzhhtVar, i);
        }
        c.m("Salt size must be between 8 and 12 bytes");
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhhu)) {
            return false;
        }
        zzhhu zzhhuVar = (zzhhu) obj;
        return zzhhuVar.zza == this.zza && zzhhuVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhhu.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 48 + String.valueOf(i).length() + 1);
        i.A(sb, "X-AES-GCM Parameters (variant: ", string, "salt_size_bytes: ", i);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhdt
    public final boolean zza() {
        return this.zza != zzhht.zzb;
    }

    public final zzhht zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }
}
