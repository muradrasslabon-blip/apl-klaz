package com.google.android.gms.internal.common;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                r.c(i.c(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
                return null;
            }
        }
        return objArr;
    }
}
