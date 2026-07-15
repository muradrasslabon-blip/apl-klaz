package ebk.util.serializers;

import java.math.BigDecimal;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.c;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {
    public static final a a = new a();
    public static final f1 b = io.ktor.utils.io.core.b.a("BigDecimalSerializer");

    @Override // kotlinx.serialization.b
    public final Object deserialize(c cVar) {
        return new BigDecimal(cVar.w());
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        BigDecimal bigDecimal = (BigDecimal) obj;
        bigDecimal.getClass();
        String plainString = bigDecimal.toPlainString();
        plainString.getClass();
        dVar.F(plainString);
    }
}
