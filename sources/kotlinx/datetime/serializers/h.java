package kotlinx.datetime.serializers;

import kotlin.k;
import kotlinx.serialization.MissingFieldException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements kotlinx.serialization.b {
    public static final h a = new h();
    public static final kotlin.h b = kotlin.j.e(k.PUBLICATION, new io.ktor.client.request.c(20));

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = cVar.b(descriptor);
        long jG = 0;
        boolean z = false;
        while (true) {
            h hVar = a;
            int iN = aVarB.n(hVar.getDescriptor());
            if (iN == -1) {
                aVarB.c(descriptor);
                if (z) {
                    return new kotlinx.datetime.i(jG);
                }
                throw new MissingFieldException("nanoseconds", getDescriptor().i());
            }
            if (iN != 0) {
                io.ktor.serialization.kotlinx.json.i.f(iN);
                throw null;
            }
            jG = aVarB.g(hVar.getDescriptor(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return (kotlinx.serialization.descriptors.e) b.getValue();
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlinx.datetime.i iVar = (kotlinx.datetime.i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = dVar.b(descriptor);
        bVarB.E(a.getDescriptor(), 0, iVar.b);
        bVarB.c(descriptor);
    }
}
