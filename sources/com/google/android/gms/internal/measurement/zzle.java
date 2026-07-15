package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.a1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzle {
    private final a1 zza;

    public zzle(a1 a1Var) {
        this.zza = a1Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        a1 a1Var = uri != null ? (a1) this.zza.get(uri.toString()) : null;
        if (a1Var == null) {
            return null;
        }
        return (String) a1Var.get(str3);
    }
}
