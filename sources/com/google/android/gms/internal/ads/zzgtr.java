package com.google.android.gms.internal.ads;

import androidx.compose.material.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgtr implements zzgto {
    private static final zzgto zzb = zzgtq.zza;
    private final zzgtv zza = new zzgtv();
    private volatile zzgto zzc;
    private Object zzd;

    public zzgtr(zzgto zzgtoVar) {
        this.zzc = zzgtoVar;
    }

    public final String toString() {
        Object objK = this.zzc;
        if (objK == zzb) {
            String strValueOf = String.valueOf(this.zzd);
            objK = c.k(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String strValueOf2 = String.valueOf(objK);
        return c.k(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgto
    public final Object zza() {
        zzgto zzgtoVar = this.zzc;
        zzgto zzgtoVar2 = zzb;
        if (zzgtoVar != zzgtoVar2) {
            synchronized (this.zza) {
                try {
                    if (this.zzc != zzgtoVar2) {
                        Object objZza = this.zzc.zza();
                        this.zzd = objZza;
                        this.zzc = zzgtoVar2;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzd;
    }
}
