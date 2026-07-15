package com.braze.storage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements kotlinx.coroutines.flow.h {
    public final /* synthetic */ kotlinx.coroutines.flow.h a;
    public final /* synthetic */ androidx.datastore.preferences.core.d b;

    public z(kotlinx.coroutines.flow.h hVar, androidx.datastore.preferences.core.d dVar) {
        this.a = hVar;
        this.b = dVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object collect(kotlinx.coroutines.flow.i iVar, Continuation continuation) {
        Object objCollect = this.a.collect(new y(iVar, this.b), continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect : kotlin.c0.a;
    }
}
