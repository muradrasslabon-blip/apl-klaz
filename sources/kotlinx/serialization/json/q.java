package kotlinx.serialization.json;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements kotlinx.serialization.descriptors.e {
    public final kotlin.r a;

    public q(Function0 function0) {
        this.a = new kotlin.r(function0);
    }

    public final kotlinx.serialization.descriptors.e a() {
        return (kotlinx.serialization.descriptors.e) this.a.getValue();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int c(String str) {
        str.getClass();
        return a().c(str);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final io.ktor.websocket.a d() {
        return a().d();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final int e() {
        return a().e();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String f(int i) {
        return a().f(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final List g(int i) {
        return a().g(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final kotlinx.serialization.descriptors.e h(int i) {
        return a().h(i);
    }

    @Override // kotlinx.serialization.descriptors.e
    public final String i() {
        return a().i();
    }

    @Override // kotlinx.serialization.descriptors.e
    public final boolean j(int i) {
        return a().j(i);
    }
}
