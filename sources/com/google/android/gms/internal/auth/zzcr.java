package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcr {
    private static final f zza = new f(0);

    public static synchronized Uri zza(String str) {
        f fVar = zza;
        Uri uri = (Uri) fVar.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        fVar.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
