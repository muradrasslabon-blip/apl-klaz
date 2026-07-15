package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    public static l0 a(Object obj, Object obj2) {
        l0 l0VarB = (l0) obj;
        l0 l0Var = (l0) obj2;
        if (!l0Var.isEmpty()) {
            if (!l0VarB.a) {
                l0VarB = l0VarB.b();
            }
            l0VarB.a();
            if (!l0Var.isEmpty()) {
                l0VarB.putAll(l0Var);
            }
        }
        return l0VarB;
    }
}
