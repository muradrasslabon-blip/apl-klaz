package io.ktor.http;

import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 implements kotlinx.serialization.b {
    public static final p0 a = new p0();
    public static final f1 b = io.ktor.utils.io.core.b.a("io.ktor.http.Url");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String strW = cVar.w();
        strW.getClass();
        f0 f0Var = new f0();
        if (!kotlin.text.x.K(strW)) {
            try {
                h0.b(f0Var, strW);
            } catch (Throwable th) {
                throw new URLParserException("Fail to parse url: ".concat(strW), th);
            }
        }
        return f0Var.b();
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n0 n0Var = (n0) obj;
        n0Var.getClass();
        dVar.F(n0Var.f);
    }
}
