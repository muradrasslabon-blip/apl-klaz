package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zziex {
    public static final boolean zza(Object obj) {
        return !((zziew) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zziew zziewVarZzc = (zziew) obj;
        zziew zziewVar = (zziew) obj2;
        if (!zziewVar.isEmpty()) {
            if (!zziewVarZzc.zze()) {
                zziewVarZzc = zziewVarZzc.zzc();
            }
            zziewVarZzc.zzb(zziewVar);
        }
        return zziewVarZzc;
    }
}
