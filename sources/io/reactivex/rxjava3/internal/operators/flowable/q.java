package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends a {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(io.reactivex.rxjava3.core.b bVar, int i) {
        super(bVar);
        this.c = i;
    }

    @Override // io.reactivex.rxjava3.core.b
    public final void c(io.reactivex.rxjava3.core.c cVar) {
        int i = this.c;
        io.reactivex.rxjava3.core.b bVar = this.b;
        switch (i) {
            case 0:
                bVar.b(new p(cVar));
                break;
            default:
                bVar.b(new r(cVar));
                break;
        }
    }
}
