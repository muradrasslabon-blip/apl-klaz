package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhpj implements zzhoa {
    public zzhpj(zzhoe zzhoeVar) throws GeneralSecurityException {
        if (zzhkh.zza(2)) {
            return;
        }
        c.m("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }
}
