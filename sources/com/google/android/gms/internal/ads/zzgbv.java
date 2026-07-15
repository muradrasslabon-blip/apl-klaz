package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgbv extends zzgbt {
    private static zzgbv zzd;

    private zzgbv(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzgbv zzh(Context context) {
        zzgbv zzgbvVar;
        synchronized (zzgbv.class) {
            try {
                if (zzd == null) {
                    zzd = new zzgbv(context);
                }
                zzgbvVar = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgbvVar;
    }

    public final zzgbq zzi(long j, boolean z) {
        synchronized (zzgbv.class) {
            try {
                if (this.zzc.zzc()) {
                    return zza(null, null, j, z);
                }
                return new zzgbq();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzj() {
        synchronized (zzgbv.class) {
            try {
                if (zzg(false)) {
                    zzc(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
