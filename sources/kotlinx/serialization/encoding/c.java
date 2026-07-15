package kotlinx.serialization.encoding;

import kotlinx.serialization.descriptors.e;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    byte E();

    kotlinx.serialization.modules.d a();

    a b(e eVar);

    int f(e eVar);

    int j();

    long l();

    c o(e eVar);

    short p();

    float q();

    double s();

    boolean u();

    char v();

    String w();

    default Object y(kotlinx.serialization.b bVar) {
        bVar.getClass();
        return bVar.deserialize(this);
    }

    boolean z();
}
