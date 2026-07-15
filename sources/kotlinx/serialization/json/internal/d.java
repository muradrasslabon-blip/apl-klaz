package kotlinx.serialization.json.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final int a;

    static {
        Object nVar;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            nVar = property != null ? kotlin.text.v.j(10, property) : null;
        } catch (Throwable th) {
            nVar = new kotlin.n(th);
        }
        Integer num = (Integer) (nVar instanceof kotlin.n ? null : nVar);
        a = num != null ? num.intValue() : 2097152;
    }
}
