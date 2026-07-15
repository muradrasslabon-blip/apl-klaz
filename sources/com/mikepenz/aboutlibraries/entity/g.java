package com.mikepenz.aboutlibraries.entity;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("com.mikepenz.aboutlibraries.entity.Library", gVar, 11);
        b1Var.k("uniqueId", false);
        b1Var.k("artifactVersion", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("website", false);
        b1Var.k("developers", false);
        b1Var.k("organization", false);
        b1Var.k("scm", false);
        b1Var.k("licenses", true);
        b1Var.k("funding", true);
        b1Var.k("tag", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = i.l;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[5].getValue(), io.ktor.utils.io.charsets.b.d(m.a), io.ktor.utils.io.charsets.b.d(p.a), hVarArr[8].getValue(), hVarArr[9].getValue(), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlin.h[] hVarArr;
        boolean z;
        kotlin.h[] hVarArr2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr3 = i.l;
        String str = null;
        kotlinx.collections.immutable.c cVar2 = null;
        kotlinx.collections.immutable.c cVar3 = null;
        boolean z2 = true;
        r rVar = null;
        int i = 0;
        String strM = null;
        String str2 = null;
        String strM2 = null;
        String str3 = null;
        String str4 = null;
        kotlinx.collections.immutable.b bVar = null;
        o oVar = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    hVarArr2 = hVarArr3;
                    z2 = false;
                    hVarArr3 = hVarArr2;
                    break;
                case 0:
                    hVarArr = hVarArr3;
                    z = z2;
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 1:
                    hVarArr = hVarArr3;
                    z = z2;
                    str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                    i |= 2;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 2:
                    hVarArr2 = hVarArr3;
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    hVarArr3 = hVarArr2;
                    break;
                case 3:
                    hVarArr = hVarArr3;
                    z = z2;
                    str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                    i |= 8;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 4:
                    hVarArr = hVarArr3;
                    z = z2;
                    str4 = (String) aVarB.A(eVar, 4, o1.a, str4);
                    i |= 16;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 5:
                    hVarArr = hVarArr3;
                    z = z2;
                    bVar = (kotlinx.collections.immutable.b) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), bVar);
                    i |= 32;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 6:
                    hVarArr = hVarArr3;
                    z = z2;
                    oVar = (o) aVarB.A(eVar, 6, m.a, oVar);
                    i |= 64;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 7:
                    hVarArr = hVarArr3;
                    z = z2;
                    rVar = (r) aVarB.A(eVar, 7, p.a, rVar);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 8:
                    hVarArr = hVarArr3;
                    z = z2;
                    cVar3 = (kotlinx.collections.immutable.c) aVarB.D(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), cVar3);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 9:
                    hVarArr = hVarArr3;
                    z = z2;
                    cVar2 = (kotlinx.collections.immutable.c) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), cVar2);
                    i |= 512;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 10:
                    hVarArr = hVarArr3;
                    z = z2;
                    str = (String) aVarB.A(eVar, 10, o1.a, str);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, strM, str2, strM2, str3, str4, bVar, oVar, rVar, cVar3, cVar2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = i.l;
        String str = iVar.a;
        String str2 = iVar.k;
        kotlinx.collections.immutable.c cVar = iVar.j;
        kotlinx.collections.immutable.c cVar2 = iVar.i;
        bVarB.B(eVar, 0, str);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 1, o1Var, iVar.b);
        bVarB.B(eVar, 2, iVar.c);
        bVarB.k(eVar, 3, o1Var, iVar.d);
        bVarB.k(eVar, 4, o1Var, iVar.e);
        bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), iVar.f);
        bVarB.k(eVar, 6, m.a, iVar.g);
        bVarB.k(eVar, 7, p.a, iVar.h);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(cVar2, kotlinx.collections.immutable.implementations.persistentOrderedSet.b.d)) {
            bVarB.g(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), cVar2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(cVar, kotlinx.collections.immutable.implementations.persistentOrderedSet.b.d)) {
            bVarB.g(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), cVar);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 10, o1Var, str2);
        }
        bVarB.c(eVar);
    }
}
