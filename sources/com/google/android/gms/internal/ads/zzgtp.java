package com.google.android.gms.internal.ads;

import androidx.compose.material.c;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgtp implements Serializable, zzgto {
    final zzgto zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzgtv zzd = new zzgtv();

    public zzgtp(zzgto zzgtoVar) {
        this.zza = zzgtoVar;
    }

    public final String toString() {
        Object objK;
        if (this.zzb) {
            String strValueOf = String.valueOf(this.zzc);
            objK = c.k(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        } else {
            objK = this.zza;
        }
        String string = objK.toString();
        return c.k(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgto
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
