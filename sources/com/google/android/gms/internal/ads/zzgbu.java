package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgbu extends zzgbt {
    private static zzgbu zzd;

    private zzgbu(Context context) {
        super(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    public static final zzgbu zzh(Context context) {
        zzgbu zzgbuVar;
        synchronized (zzgbu.class) {
            try {
                if (zzd == null) {
                    zzd = new zzgbu(context);
                }
                zzgbuVar = zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgbuVar;
    }

    public final zzgbq zzi(long j, boolean z) {
        zzgbq zzgbqVarZza;
        synchronized (zzgbu.class) {
            zzgbqVarZza = zza(null, null, j, z);
        }
        return zzgbqVarZza;
    }

    public final zzgbq zzj(String str, String str2, long j, boolean z) {
        zzgbq zzgbqVarZza;
        synchronized (zzgbu.class) {
            zzgbqVarZza = zza(str, str2, j, z);
        }
        return zzgbqVarZza;
    }

    public final void zzk() {
        synchronized (zzgbu.class) {
            zzc(false);
        }
    }

    public final void zzl() {
        synchronized (zzgbu.class) {
            zzc(true);
        }
    }
}
