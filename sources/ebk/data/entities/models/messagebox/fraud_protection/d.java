package ebk.data.entities.models.messagebox.fraud_protection;

import java.util.Iterator;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements kotlinx.serialization.b {
    public static final d a = new d();
    public static final f1 b = io.ktor.utils.io.core.b.a("FraudProtectionWarningTypeAsString");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Object next;
        try {
            b bVar = c.Companion;
            String strW = cVar.w();
            bVar.getClass();
            Iterator<E> it = c.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (n.d(((c) next).getErrorType(), strW)) {
                    break;
                }
            }
            c cVar2 = (c) next;
            return cVar2 == null ? c.Unknown : cVar2;
        } catch (IllegalArgumentException unused) {
            return c.Unknown;
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        dVar.F(cVar.getErrorType());
    }
}
