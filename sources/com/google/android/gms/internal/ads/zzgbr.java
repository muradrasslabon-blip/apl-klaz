package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgbr {
    private static zzgbr zzb;
    final zzgbs zza;

    private zzgbr(Context context) {
        this.zza = zzgbs.zza(context);
    }

    public static final zzgbr zza(Context context) {
        zzgbr zzgbrVar;
        synchronized (zzgbr.class) {
            try {
                if (zzb == null) {
                    zzb = new zzgbr(context);
                }
                zzgbrVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgbrVar;
    }

    public final void zzb(boolean z) {
        synchronized (zzgbr.class) {
            try {
                zzgbs zzgbsVar = this.zza;
                zzgbsVar.zzb("paidv2_publisher_option", Boolean.valueOf(z));
                if (!z) {
                    zzgbsVar.zzf("paidv2_creation_time");
                    zzgbsVar.zzf("paidv2_id");
                    zzgbsVar.zzf("vendor_scoped_gpid_v2_id");
                    zzgbsVar.zzf("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc() {
        boolean zZze;
        synchronized (zzgbr.class) {
            zZze = this.zza.zze("paidv2_publisher_option", true);
        }
        return zZze;
    }

    public final void zzd(boolean z) {
        synchronized (zzgbr.class) {
            this.zza.zzb("paidv2_user_option", Boolean.valueOf(z));
        }
    }

    public final boolean zze() {
        boolean zZze;
        synchronized (zzgbr.class) {
            zZze = this.zza.zze("paidv2_user_option", true);
        }
        return zZze;
    }
}
