package com.google.android.gms.internal.ads;

import com.braze.l1;
import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzimq {
    public static Object zza(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        r.c(str);
        return null;
    }

    public static Object zzb(Object obj) {
        if (obj != null) {
            return obj;
        }
        r.c("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public static void zzc(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        l1.a(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
