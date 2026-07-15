package com.google.gson.internal;

import androidx.transition.l0;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends q {
    public final /* synthetic */ Method b;

    public o(Method method) {
        this.b = method;
    }

    @Override // com.google.gson.internal.q
    public final boolean a(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.b.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e) {
            l0.n("Failed invoking canAccess", e);
            return false;
        }
    }
}
