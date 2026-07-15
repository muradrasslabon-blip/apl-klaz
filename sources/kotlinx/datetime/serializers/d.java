package kotlinx.datetime.serializers;

import io.ktor.http.k0;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.format.n;
import kotlinx.datetime.format.q;
import kotlinx.datetime.l;
import kotlinx.datetime.m;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements kotlinx.serialization.b {
    public static final d a = new d();
    public static final f1 b = io.ktor.utils.io.core.b.a("kotlinx.datetime.Instant");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        l lVar = m.Companion;
        String strW = cVar.w();
        q qVar = kotlinx.datetime.format.m.a;
        lVar.getClass();
        strW.getClass();
        qVar.getClass();
        try {
            return k0.e(n.a((n) qVar.c(strW)));
        } catch (IllegalArgumentException e) {
            throw new DateTimeFormatException("Failed to parse an instant from '" + ((Object) strW) + '\'', e);
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        dVar.F(mVar.toString());
    }
}
