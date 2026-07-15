package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.facebook.ads.AdError;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcjs extends zzhy {
    public zzcjs(int i, Map map, zzhn zzhnVar, int i2) {
        super(i.c(i, "Response code: ", new StringBuilder(String.valueOf(i).length() + 15)), zzhnVar, AdError.SERVER_ERROR_CODE, i2);
    }
}
