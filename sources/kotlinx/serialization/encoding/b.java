package kotlinx.serialization.encoding;

import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.d1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    void B(e eVar, int i, String str);

    void D(e eVar, int i, double d);

    void E(e eVar, int i, long j);

    void c(e eVar);

    void f(d1 d1Var, int i, char c);

    void g(e eVar, int i, kotlinx.serialization.b bVar, Object obj);

    void i(d1 d1Var, int i, byte b);

    void k(e eVar, int i, kotlinx.serialization.b bVar, Object obj);

    d l(d1 d1Var, int i);

    default boolean q(e eVar) {
        eVar.getClass();
        return true;
    }

    void t(d1 d1Var, int i, short s);

    void v(e eVar, int i, float f);

    void w(int i, int i2, e eVar);

    void z(e eVar, int i, boolean z);
}
