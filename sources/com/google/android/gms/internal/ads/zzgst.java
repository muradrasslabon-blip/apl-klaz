package com.google.android.gms.internal.ads;

import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgst {
    public static Object zza(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        r.c("Both parameters are null");
        return null;
    }

    public static zzgss zzb(Object obj) {
        return new zzgss(obj.getClass().getSimpleName(), null);
    }
}
