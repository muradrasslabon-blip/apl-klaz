package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgib extends zzgik {
    private final Map zza;

    public zzgib(zzaxf zzaxfVar, zzghg zzghgVar, Map map, zzgpu zzgpuVar) {
        super("tbIKq6FOiOfxdW8ZfvJyrn0iZTQEuEsM8aeex4vhphuLvDBk2MG5LCqWKXzBm1MV", "oRl8qE5oXqOacbiOMIzOiRlot6BynopML8fxeJkSvog=", zzaxfVar, zzghgVar, zzgpuVar.zza(118));
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgik
    public final void zza(Method method, zzaxf zzaxfVar) {
        Map map = this.zza;
        Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("vs"), (Long) map.get(ApsMetricsDataMap.APSMETRICS_FIELD_VIDEOFLAG));
        objArr.getClass();
        synchronized (zzaxfVar) {
            try {
                zzaxfVar.zzf(((Long) objArr[0]).longValue());
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    zzaxfVar.zzW(jLongValue);
                }
                long jLongValue2 = ((Long) objArr[2]).longValue();
                if (jLongValue2 >= 0) {
                    zzaxfVar.zzX(jLongValue2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
