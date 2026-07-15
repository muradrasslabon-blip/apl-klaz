package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zziaj {
    public static String zza(zzhzv zzhzvVar) throws GeneralSecurityException {
        zziak.zzb(zzhzvVar);
        return zzhzvVar.toString().concat("withECDSA");
    }

    public static String zzb(zzhzv zzhzvVar) throws GeneralSecurityException {
        int iOrdinal = zzhzvVar.ordinal();
        if (iOrdinal == 0) {
            return "SHA-1";
        }
        if (iOrdinal == 1) {
            return "SHA-224";
        }
        if (iOrdinal == 2) {
            return "SHA-256";
        }
        if (iOrdinal == 3) {
            return "SHA-384";
        }
        if (iOrdinal == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(zzhzvVar.toString()));
    }
}
