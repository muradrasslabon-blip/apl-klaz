package kotlinx.serialization.encoding;

import kotlinx.serialization.descriptors.e;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface d {
    default void A(kotlinx.serialization.b bVar, Object obj) {
        bVar.getClass();
        if (bVar.getDescriptor().b()) {
            o(bVar, obj);
        } else if (obj == null) {
            r();
        } else {
            o(bVar, obj);
        }
    }

    void C(int i);

    void F(String str);

    kotlinx.serialization.modules.d a();

    b b(e eVar);

    void e(double d);

    void h(byte b);

    void m(e eVar, int i);

    d n(e eVar);

    default void o(kotlinx.serialization.b bVar, Object obj) {
        bVar.getClass();
        bVar.serialize(this, obj);
    }

    void p(long j);

    void r();

    void s(short s);

    void u(boolean z);

    void x(float f);

    void y(char c);
}
