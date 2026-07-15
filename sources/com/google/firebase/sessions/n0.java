package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends kotlin.coroutines.jvm.internal.c {
    public o0 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ o0 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var, kotlin.coroutines.jvm.internal.c cVar) {
        super(cVar);
        this.l = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return o0.a(this.l, this);
    }
}
