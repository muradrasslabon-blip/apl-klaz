package kotlinx.serialization.descriptors;

import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface e {
    default boolean b() {
        return false;
    }

    int c(String str);

    io.ktor.websocket.a d();

    int e();

    String f(int i);

    List g(int i);

    default List getAnnotations() {
        return g0.a;
    }

    e h(int i);

    String i();

    default boolean isInline() {
        return false;
    }

    boolean j(int i);
}
