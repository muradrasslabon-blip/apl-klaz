package de.kleinanzeigen.liberty.utils.serializers;

import de.kleinanzeigen.liberty.model.e;
import de.kleinanzeigen.liberty.model.f;
import java.util.Iterator;
import kotlin.jvm.internal.n;
import kotlinx.serialization.encoding.c;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements kotlinx.serialization.b {
    public static final b a = new b();
    public static final f1 b = io.ktor.utils.io.core.b.a("LayoutNameSerializer");

    @Override // kotlinx.serialization.b
    public final Object deserialize(c cVar) {
        Object next;
        try {
            e eVar = f.Companion;
            String strW = cVar.w();
            eVar.getClass();
            Iterator<E> it = f.a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (n.d(((f) next).b(), strW)) {
                    break;
                }
            }
            f fVar = (f) next;
            return fVar == null ? f.DEFAULT : fVar;
        } catch (IllegalArgumentException unused) {
            return f.DEFAULT;
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        dVar.F(fVar.b());
    }
}
