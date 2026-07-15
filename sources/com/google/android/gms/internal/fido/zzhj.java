package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhj extends IOException {
    public zzhj(String str, Throwable th) {
        super("Error in decoding CborValue from bytes", th);
    }

    public zzhj(String str) {
        super(str);
    }
}
