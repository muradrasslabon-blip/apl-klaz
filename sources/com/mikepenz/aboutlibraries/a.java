package com.mikepenz.aboutlibraries;

import androidx.transition.l0;
import kotlin.h;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("com.mikepenz.aboutlibraries.Libs", aVar, 2);
        b1Var.k("libraries", false);
        b1Var.k("licenses", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = d.c;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = d.c;
        boolean z = true;
        int i = 0;
        kotlinx.collections.immutable.b bVar = null;
        kotlinx.collections.immutable.c cVar2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                bVar = (kotlinx.collections.immutable.b) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), bVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                cVar2 = (kotlinx.collections.immutable.c) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), cVar2);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new d(i, bVar, cVar2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d dVar2 = (d) obj;
        dVar2.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = d.c;
        bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), dVar2.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), dVar2.b);
        bVarB.c(eVar);
    }
}
