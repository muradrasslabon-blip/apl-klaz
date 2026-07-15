package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgbw {
    private static zzgbw zzb;
    final zzgbs zza;

    private zzgbw(Context context) {
        this.zza = zzgbs.zza(context);
        zzgbr.zza(context);
    }

    public static final zzgbw zza(Context context) {
        zzgbw zzgbwVar;
        synchronized (zzgbw.class) {
            try {
                if (zzb == null) {
                    zzb = new zzgbw(context);
                }
                zzgbwVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgbwVar;
    }

    public final void zzb(zzgbq zzgbqVar) {
        synchronized (zzgbw.class) {
            zzgbs zzgbsVar = this.zza;
            zzgbsVar.zzf("vendor_scoped_gpid_v2_id");
            zzgbsVar.zzf("vendor_scoped_gpid_v2_creation_time");
        }
    }
}
