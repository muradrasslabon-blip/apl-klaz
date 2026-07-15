package kotlinx.datetime.format;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b1 {
    void D(Integer num);

    Integer E();

    void a(g gVar);

    Integer f();

    Integer g();

    default void k(kotlinx.datetime.internal.a aVar) {
        r(aVar != null ? Integer.valueOf(aVar.a(9)) : null);
    }

    Integer l();

    void m(Integer num);

    g o();

    void q(Integer num);

    void r(Integer num);

    Integer t();

    void u(Integer num);

    default kotlinx.datetime.internal.a w() {
        Integer numF = f();
        if (numF != null) {
            return new kotlinx.datetime.internal.a(numF.intValue(), 9);
        }
        return null;
    }
}
