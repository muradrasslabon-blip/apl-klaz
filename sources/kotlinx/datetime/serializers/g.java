package kotlinx.datetime.serializers;

import kotlin.k;
import kotlinx.serialization.MissingFieldException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements kotlinx.serialization.b {
    public static final g a = new g();
    public static final kotlin.h b = kotlin.j.e(k.PUBLICATION, new io.ktor.client.request.c(19));

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = cVar.b(descriptor);
        boolean z = false;
        int iK = 0;
        while (true) {
            g gVar = a;
            int iN = aVarB.n(gVar.getDescriptor());
            if (iN == -1) {
                aVarB.c(descriptor);
                if (z) {
                    return new kotlinx.datetime.g(iK);
                }
                throw new MissingFieldException("months", getDescriptor().i());
            }
            if (iN != 0) {
                io.ktor.serialization.kotlinx.json.i.f(iN);
                throw null;
            }
            iK = aVarB.k(gVar.getDescriptor(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return (kotlinx.serialization.descriptors.e) b.getValue();
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlinx.datetime.g gVar = (kotlinx.datetime.g) obj;
        gVar.getClass();
        kotlinx.serialization.descriptors.e descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = dVar.b(descriptor);
        bVarB.w(0, gVar.b, a.getDescriptor());
        bVarB.c(descriptor);
    }
}
