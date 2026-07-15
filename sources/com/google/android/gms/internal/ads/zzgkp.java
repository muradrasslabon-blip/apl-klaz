package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgkp extends RuntimeException {
    public zzgkp(int i) {
        super(i.c(i, "r: ", new StringBuilder(String.valueOf(i).length() + 3)));
    }

    public zzgkp() {
        this(0);
    }

    public zzgkp(int i, Throwable th) {
        super("r: 2", th);
    }
}
