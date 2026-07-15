package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzieo {
    public static final List zza(Object obj, long j) {
        zzied zziedVar = (zzied) zzigo.zzn(obj, j);
        if (zziedVar.zza()) {
            return zziedVar;
        }
        int size = zziedVar.size();
        zzied zziedVarZzh = zziedVar.zzh(size == 0 ? 10 : size + size);
        zzigo.zzo(obj, j, zziedVarZzh);
        return zziedVarZzh;
    }
}
