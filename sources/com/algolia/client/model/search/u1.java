package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u1 implements kotlinx.serialization.internal.b0 {
    public static final u1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u1 u1Var = new u1();
        a = u1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.HighlightResultOption", u1Var, 4);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        b1Var.k("matchLevel", false);
        b1Var.k("matchedWords", false);
        b1Var.k("fullyHighlighted", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = w1.e;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, hVarArr[1].getValue(), hVarArr[2].getValue(), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = w1.e;
        boolean z = true;
        int i = 0;
        String strM = null;
        r2 r2Var = null;
        List list = null;
        Boolean bool = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                r2Var = (r2) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), r2Var);
                i |= 2;
            } else if (iN == 2) {
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                bool = (Boolean) aVarB.A(eVar, 3, kotlinx.serialization.internal.g.a, bool);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new w1(i, strM, r2Var, list, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        w1 w1Var = (w1) obj;
        w1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = w1.e;
        String str = w1Var.a;
        Boolean bool = w1Var.d;
        bVarB.B(eVar, 0, str);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), w1Var.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), w1Var.c);
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
