package com.auth0.android.dpop;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final AtomicReference a = new AtomicReference(null);

    public static boolean a(String str, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        if (w.r(str, "/token", false)) {
            Object obj = linkedHashMap.get("grant_type");
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null && !str2.equals("refresh_token")) {
                return true;
            }
        }
        return e.g();
    }
}
