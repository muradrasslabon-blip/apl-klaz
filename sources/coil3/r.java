package coil3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.coroutines.jvm.internal.c {
    public coil3.request.o j;
    public coil3.request.h k;
    public f l;
    public k m;
    public /* synthetic */ Object n;
    public final /* synthetic */ s o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, kotlin.coroutines.jvm.internal.c cVar) {
        super(cVar);
        this.o = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.b(null, 0, this);
    }
}
