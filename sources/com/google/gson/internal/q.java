package com.google.gson.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q {
    public static final q a;

    static {
        q oVar;
        if (h.a >= 9) {
            try {
                oVar = new o(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
                oVar = null;
            }
        } else {
            oVar = null;
        }
        if (oVar == null) {
            oVar = new p();
        }
        a = oVar;
    }

    public abstract boolean a(Object obj, AccessibleObject accessibleObject);
}
