package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements b1 {
    static {
        if (k.a == null) {
            synchronized (k.class) {
                try {
                    if (k.a == null) {
                        Class cls = j.a;
                        k kVar = null;
                        if (cls != null) {
                            try {
                                kVar = (k) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (kVar == null) {
                            kVar = k.b;
                        }
                        k.a = kVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
