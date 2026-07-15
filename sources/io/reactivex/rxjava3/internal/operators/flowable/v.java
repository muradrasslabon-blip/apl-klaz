package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends a {
    public final io.reactivex.rxjava3.core.j c;
    public final boolean d;

    public v(io.reactivex.rxjava3.core.b bVar, io.reactivex.rxjava3.core.j jVar) {
        super(bVar);
        this.c = jVar;
        this.d = true;
    }

    @Override // io.reactivex.rxjava3.core.b
    public final void c(io.reactivex.rxjava3.core.c cVar) {
        io.reactivex.rxjava3.core.i iVarA = this.c.a();
        u uVar = new u(cVar, iVarA, this.b, this.d);
        cVar.a(uVar);
        iVarA.c(uVar);
    }
}
