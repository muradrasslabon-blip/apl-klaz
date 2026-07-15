package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements o0 {
    public o0[] a;

    @Override // androidx.datastore.preferences.protobuf.o0
    public final z0 a(Class cls) {
        for (o0 o0Var : this.a) {
            if (o0Var.b(cls)) {
                return o0Var.a(cls);
            }
        }
        UjDApXYJO.a.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final boolean b(Class cls) {
        for (o0 o0Var : this.a) {
            if (o0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
