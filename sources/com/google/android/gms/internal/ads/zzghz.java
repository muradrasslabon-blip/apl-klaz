package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzghz extends zzgik {
    private static volatile Long zza;
    private static final Object zzb = new Object();

    public zzghz(zzaxf zzaxfVar, zzghg zzghgVar, zzgpu zzgpuVar) {
        super("gq7wVzpH4PA7QYqAIJHaD8z8vNhLTT1MWlA6dHiOlNZFVbInjfwqq07T3Yaw95dW", "MjrNeq7DqxoL90oV2N4Wjq8mKFeExL5fhG0EADlH1Ok=", zzaxfVar, zzghgVar, zzgpuVar.zza(117));
    }

    @Override // com.google.android.gms.internal.ads.zzgik
    public final void zza(Method method, zzaxf zzaxfVar) {
        if (zza == null) {
            synchronized (zzb) {
                try {
                    if (zza == null) {
                        Long l = (Long) method.invoke("", null);
                        if (l == null) {
                            throw null;
                        }
                        zza = l;
                    }
                } finally {
                }
            }
        }
        synchronized (zzaxfVar) {
            try {
                if (zza != null) {
                    zzaxfVar.zzm(zza.longValue());
                }
            } finally {
            }
        }
    }
}
