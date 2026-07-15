package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgss {
    private final String zza;
    private final zzgsr zzb;
    private zzgsr zzc;

    public /* synthetic */ zzgss(String str, byte[] bArr) {
        zzgsr zzgsrVar = new zzgsr();
        this.zzb = zzgsrVar;
        this.zzc = zzgsrVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzgsr zzgsrVar = this.zzb.zzb;
        String str = "";
        while (zzgsrVar != null) {
            Object obj = zzgsrVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
            }
            zzgsrVar = zzgsrVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzgss zza(Object obj) {
        zzgsr zzgsrVar = new zzgsr();
        this.zzc.zzb = zzgsrVar;
        this.zzc = zzgsrVar;
        zzgsrVar.zza = obj;
        return this;
    }
}
