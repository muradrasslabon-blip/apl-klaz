package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements j {
    public final c[] a;

    public d(c[] cVarArr) {
        this.a = cVarArr;
    }

    @Override // kotlinx.coroutines.j
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (c cVar : this.a) {
            r0 r0Var = cVar.i;
            if (r0Var == null) {
                kotlin.jvm.internal.n.i("handle");
                throw null;
            }
            r0Var.b();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
