package com.mikepenz.aboutlibraries.entity;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("com.mikepenz.aboutlibraries.entity.License", jVar, 6);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("url", false);
        b1Var.k("year", true);
        b1Var.k("spdxId", true);
        b1Var.k("licenseContent", true);
        b1Var.k("hash", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) aVarB.A(eVar, 1, o1.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) aVarB.A(eVar, 2, o1.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) aVarB.A(eVar, 4, o1.a, str4);
                    i |= 16;
                    break;
                case 5:
                    strM2 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new l(i, strM, str, str2, str3, str4, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = lVar.a;
        String str2 = lVar.e;
        String str3 = lVar.d;
        String str4 = lVar.c;
        bVarB.B(eVar, 0, str);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 1, o1Var, lVar.b);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 2, o1Var, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 3, o1Var, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 4, o1Var, str2);
        }
        bVarB.B(eVar, 5, lVar.f);
        bVarB.c(eVar);
    }
}
