package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.a1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzci {
    private final a1 zza;

    public zzci(a1 a1Var) {
        this.zza = a1Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        a1 a1Var;
        if (uri != null) {
            a1Var = (a1) this.zza.get(uri.toString());
        } else {
            a1Var = null;
        }
        if (a1Var == null) {
            return null;
        }
        return (String) a1Var.get("".concat(str3));
    }
}
