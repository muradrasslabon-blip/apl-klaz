package ebk.data.entities.serializers;

import ebk.data.entities.models.ad.a8;
import ebk.data.entities.models.ad.y7;
import kotlinx.serialization.internal.f1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements kotlinx.serialization.b {
    public static final a a = new a();
    public static final f1 b = io.ktor.utils.io.core.b.a("AdPriceTypeAsString");

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        y7 y7Var = a8.Companion;
        String strW = cVar.w();
        y7Var.getClass();
        return y7.a(strW);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a8 a8Var = (a8) obj;
        a8Var.getClass();
        dVar.F(a8Var.toString());
    }
}
