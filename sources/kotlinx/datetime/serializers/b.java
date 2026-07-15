package kotlinx.datetime.serializers;

import kotlin.jvm.internal.k0;
import kotlin.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends kotlinx.serialization.internal.b {
    public static final b a = new b();
    public static final kotlin.h b = kotlin.j.e(k.PUBLICATION, new io.ktor.client.request.c(17));

    @Override // kotlinx.serialization.internal.b
    public final kotlinx.serialization.b b(kotlinx.serialization.encoding.a aVar, String str) {
        return ((kotlinx.serialization.f) b.getValue()).b(aVar, str);
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlinx.serialization.b c(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlinx.datetime.j jVar = (kotlinx.datetime.j) obj;
        jVar.getClass();
        return ((kotlinx.serialization.f) b.getValue()).c(dVar, jVar);
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlin.jvm.internal.f d() {
        return k0.a(kotlinx.datetime.j.class);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return ((kotlinx.serialization.f) b.getValue()).getDescriptor();
    }
}
