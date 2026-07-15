package com.braze.storage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements kotlinx.coroutines.flow.h {
    public final /* synthetic */ kotlinx.coroutines.flow.h a;
    public final /* synthetic */ androidx.datastore.preferences.core.d b;
    public final /* synthetic */ Object c;

    public e0(kotlinx.coroutines.flow.h hVar, androidx.datastore.preferences.core.d dVar, Object obj) {
        this.a = hVar;
        this.b = dVar;
        this.c = obj;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object collect(kotlinx.coroutines.flow.i iVar, Continuation continuation) {
        Object objCollect = this.a.collect(new d0(iVar, this.b, this.c), continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect : kotlin.c0.a;
    }
}
