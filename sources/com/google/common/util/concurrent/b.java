package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    @Override // com.google.common.util.concurrent.c
    public final Object h(Object obj, Throwable th) {
        return ((com.google.common.base.f) obj).apply(th);
    }

    @Override // com.google.common.util.concurrent.c
    public final void i(Object obj) {
        set(obj);
    }
}
