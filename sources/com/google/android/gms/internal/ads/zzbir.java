package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzbir {
    private final Map zza = new HashMap();
    private final zzbit zzb;

    public zzbir(zzbit zzbitVar) {
        this.zzb = zzbitVar;
    }

    public final void zza(String str, zzbiq zzbiqVar) {
        this.zza.put(str, zzbiqVar);
    }

    public final void zzb(String str, String str2, long j) {
        Map map = this.zza;
        zzbiq zzbiqVar = (zzbiq) map.get(str2);
        String[] strArr = {str};
        if (zzbiqVar != null) {
            this.zzb.zzb(zzbiqVar, j, strArr);
        }
        map.put(str, new zzbiq(j, null, null));
    }

    public final zzbit zzc() {
        return this.zzb;
    }
}
