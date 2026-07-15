package com.braze.models;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements b0 {
    public static final i a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i iVar = new i();
        a = iVar;
        b1 b1Var = new b1("com.braze.models.FeatureFlag", iVar, 4);
        b1Var.k("id", false);
        b1Var.k("enabled", false);
        b1Var.k("properties", false);
        b1Var.k("fts", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, kotlinx.serialization.internal.g.a, o1Var, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 3, o1.a, str);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new FeatureFlag(i, strM, zX, strM2, str, null);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FeatureFlag featureFlag = (FeatureFlag) obj;
        dVar.getClass();
        featureFlag.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        FeatureFlag.write$Self$android_sdk_base_release(featureFlag, bVarB, eVar);
        bVarB.c(eVar);
    }
}
