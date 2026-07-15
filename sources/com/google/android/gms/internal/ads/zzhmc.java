package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhmc {
    private static final zzhmc zzb = new zzhmc();
    private final Map zza = new HashMap();

    public static zzhmc zza() {
        return zzb;
    }

    public final synchronized void zzb(zzhmb zzhmbVar, Class cls) {
        try {
            Map map = this.zza;
            zzhmb zzhmbVar2 = (zzhmb) map.get(cls);
            if (zzhmbVar2 != null && !zzhmbVar2.equals(zzhmbVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            map.put(cls, zzhmbVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
