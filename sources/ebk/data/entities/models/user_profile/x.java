package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.PostAdConstraints", xVar, 5);
        b1Var.k("titleMaxLength", true);
        b1Var.k("descriptionMaxLength", true);
        b1Var.k("contactNameMaxLength", true);
        b1Var.k("maxNumberOfVideoLinks", true);
        b1Var.k("maxNumberOfVirtualTourLinks", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var, j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                iK3 = aVarB.k(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                iK4 = aVarB.k(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK5 = aVarB.k(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new PostAdConstraints(i, iK, iK2, iK3, iK4, iK5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PostAdConstraints postAdConstraints = (PostAdConstraints) obj;
        postAdConstraints.getClass();
        int i = postAdConstraints.e;
        int i2 = postAdConstraints.d;
        int i3 = postAdConstraints.c;
        int i4 = postAdConstraints.b;
        int i5 = postAdConstraints.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i5 != 65) {
            bVarB.w(0, i5, eVar);
        }
        if (bVarB.q(eVar) || i4 != 4000) {
            bVarB.w(1, i4, eVar);
        }
        if (bVarB.q(eVar) || i3 != 30) {
            bVarB.w(2, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(3, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(4, i, eVar);
        }
        bVarB.c(eVar);
    }
}
