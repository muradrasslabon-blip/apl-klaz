package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static a0 a(long j, Object obj) {
        a0 a0Var = (a0) m1.c.h(j, obj);
        if (((y0) a0Var).a) {
            return a0Var;
        }
        y0 y0Var = (y0) a0Var;
        int i = y0Var.c;
        y0 y0VarD = y0Var.d(i == 0 ? 10 : i * 2);
        m1.o(obj, j, y0VarD);
        return y0VarD;
    }
}
