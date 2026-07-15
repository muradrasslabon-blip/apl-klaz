package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzia extends zzhy {
    public final int zzc;

    public zzia(int i, String str, IOException iOException, Map map, zzhn zzhnVar, byte[] bArr) {
        super(i.c(i, "Response code: ", new StringBuilder(String.valueOf(i).length() + 15)), iOException, zzhnVar, AdError.INTERNAL_ERROR_2004, 1);
        this.zzc = i;
    }
}
