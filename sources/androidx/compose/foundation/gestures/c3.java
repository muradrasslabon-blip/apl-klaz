package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c3 extends kotlin.coroutines.jvm.internal.c {
    public long j;
    public /* synthetic */ Object k;
    public final /* synthetic */ d3 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(d3 d3Var, kotlin.coroutines.jvm.internal.c cVar) {
        super(cVar);
        this.l = d3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return this.l.p(0L, 0L, this);
    }
}
