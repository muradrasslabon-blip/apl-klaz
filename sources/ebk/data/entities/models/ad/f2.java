package ebk.data.entities.models.ad;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f2 implements kotlinx.serialization.internal.b0 {
    public static final f2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f2 f2Var = new f2();
        a = f2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Children", f2Var, 2);
        b1Var.k("children", true);
        b1Var.k("lastElementCta", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{Children.c[0].getValue(), io.ktor.utils.io.charsets.b.d(s4.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = Children.c;
        boolean z = true;
        int i = 0;
        List list = null;
        LastElementCta lastElementCta = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                lastElementCta = (LastElementCta) aVarB.A(eVar, 1, s4.a, lastElementCta);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new Children(i, list, lastElementCta);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Children children = (Children) obj;
        children.getClass();
        LastElementCta lastElementCta = children.b;
        List list = children.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = Children.c;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || lastElementCta != null) {
            bVarB.k(eVar, 1, s4.a, lastElementCta);
        }
        bVarB.c(eVar);
    }
}
