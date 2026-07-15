package com.google.gson.internal;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends x {
    public final /* synthetic */ Method b;

    public v(Method method) {
        this.b = method;
    }

    @Override // com.google.gson.internal.x
    public final Object a(Class cls) {
        String strO = androidx.camera.camera2.internal.b.o(cls);
        if (strO == null) {
            return this.b.invoke(null, cls, Object.class);
        }
        okhttp3.internal.f.f("UnsafeAllocator is used for non-instantiable type: ".concat(strO));
        return null;
    }
}
