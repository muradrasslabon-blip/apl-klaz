package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {
    public static final zzbn zza = new zzbn(zzgvz.zzi());
    private final zzgvz zzb;

    static {
        String str = zzfk.zza;
        Integer.toString(0, 36);
    }

    public zzbn(List list) {
        this.zzb = zzgvz.zzq(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbn.class != obj.getClass()) {
            return false;
        }
        return this.zzb.equals(((zzbn) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final zzgvz zza() {
        return this.zzb;
    }

    public final boolean zzb(int i) {
        int i2 = 0;
        while (true) {
            zzgvz zzgvzVar = this.zzb;
            if (i2 >= zzgvzVar.size()) {
                return false;
            }
            zzbm zzbmVar = (zzbm) zzgvzVar.get(i2);
            if (zzbmVar.zzb() && zzbmVar.zzd() == i) {
                return true;
            }
            i2++;
        }
    }
}
