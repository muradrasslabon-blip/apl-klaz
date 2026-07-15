package kotlinx.datetime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.b.class)
public abstract class j {
    public static final a Companion = new a();
    public static final e a;

    static {
        new i(1L).b(1000).b(1000).b(1000).b(60).b(60);
        a = new e(1);
        new e(Math.multiplyExact(1, 7));
        new g(1);
        new g(Math.multiplyExact(1, 3));
        int iMultiplyExact = Math.multiplyExact(1, 12);
        new g(iMultiplyExact);
        new g(Math.multiplyExact(iMultiplyExact, 100));
    }

    public static String a(int i, String str) {
        if (i == 1) {
            return str;
        }
        return i + '-' + str;
    }
}
