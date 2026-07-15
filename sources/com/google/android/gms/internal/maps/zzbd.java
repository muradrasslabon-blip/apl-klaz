package com.google.android.gms.internal.maps;

import androidx.appcompat.app.s;
import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbd {
    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            r.c("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            r.c(s.s("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
