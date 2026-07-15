package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.braze.l1;
import com.google.gson.internal.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfvs {
    public static void zza() {
        if (zzfts.zzb()) {
            return;
        }
        l1.a("Method called before OM SDK activation");
    }

    public static void zzb(Object obj, String str) {
        if (obj != null) {
            return;
        }
        b.n(str);
    }

    public static void zzc(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            b.n(str2);
        }
    }

    public static void zzd(String str, int i, String str2) {
        if (str.length() <= 256) {
            return;
        }
        b.n("CustomReferenceData is greater than 256 characters");
    }
}
