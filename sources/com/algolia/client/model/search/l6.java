package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l6 implements kotlinx.serialization.internal.b0 {
    public static final l6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l6 l6Var = new l6();
        a = l6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.SnippetResultOption", l6Var, 2);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        b1Var.k("matchLevel", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, n6.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n6.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        r2 r2Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                r2Var = (r2) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), r2Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new n6(i, strM, r2Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n6 n6Var = (n6) obj;
        n6Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = n6.c;
        bVarB.B(eVar, 0, n6Var.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), n6Var.b);
        bVarB.c(eVar);
    }
}
