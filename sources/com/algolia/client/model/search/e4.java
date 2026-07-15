package com.algolia.client.model.search;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e4 implements kotlinx.serialization.internal.b0 {
    public static final e4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e4 e4Var = new e4();
        a = e4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.RankingInfo", e4Var, 13);
        b1Var.k("firstMatchedWord", false);
        b1Var.k("geoDistance", false);
        b1Var.k("nbExactWords", false);
        b1Var.k("nbTypos", false);
        b1Var.k("userScore", false);
        b1Var.k("filters", true);
        b1Var.k("geoPrecision", true);
        b1Var.k("matchedGeoLocation", true);
        b1Var.k("personalization", true);
        b1Var.k("promoted", true);
        b1Var.k("proximityDistance", true);
        b1Var.k("words", true);
        b1Var.k("promotedByReRanking", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(s2.a);
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(v3.a);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, j0Var, j0Var, j0Var, bVarD, bVarD2, bVarD3, bVarD4, io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(gVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        int i2;
        int i3;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Integer num = null;
        Integer num2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        x3 x3Var = null;
        int i4 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        Integer num3 = null;
        Integer num4 = null;
        u2 u2Var = null;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    i = iK2;
                    z = false;
                    iK2 = i;
                    break;
                case 0:
                    i = iK2;
                    i4 |= 1;
                    iK = aVarB.k(eVar, 0);
                    iK2 = i;
                    break;
                case 1:
                    i3 = iK;
                    iK2 = aVarB.k(eVar, 1);
                    i4 |= 2;
                    iK = i3;
                    break;
                case 2:
                    i3 = iK;
                    iK3 = aVarB.k(eVar, 2);
                    i4 |= 4;
                    iK = i3;
                    break;
                case 3:
                    i3 = iK;
                    iK4 = aVarB.k(eVar, 3);
                    i4 |= 8;
                    iK = i3;
                    break;
                case 4:
                    i3 = iK;
                    iK5 = aVarB.k(eVar, 4);
                    i4 |= 16;
                    iK = i3;
                    break;
                case 5:
                    i2 = iK;
                    i = iK2;
                    num3 = (Integer) aVarB.A(eVar, 5, kotlinx.serialization.internal.j0.a, num3);
                    i4 |= 32;
                    iK = i2;
                    iK2 = i;
                    break;
                case 6:
                    i2 = iK;
                    i = iK2;
                    num4 = (Integer) aVarB.A(eVar, 6, kotlinx.serialization.internal.j0.a, num4);
                    i4 |= 64;
                    iK = i2;
                    iK2 = i;
                    break;
                case 7:
                    i2 = iK;
                    i = iK2;
                    u2Var = (u2) aVarB.A(eVar, 7, s2.a, u2Var);
                    i4 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    iK = i2;
                    iK2 = i;
                    break;
                case 8:
                    i2 = iK;
                    i = iK2;
                    x3Var = (x3) aVarB.A(eVar, 8, v3.a, x3Var);
                    i4 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    iK = i2;
                    iK2 = i;
                    break;
                case 9:
                    i2 = iK;
                    i = iK2;
                    bool = (Boolean) aVarB.A(eVar, 9, kotlinx.serialization.internal.g.a, bool);
                    i4 |= 512;
                    iK = i2;
                    iK2 = i;
                    break;
                case 10:
                    i2 = iK;
                    i = iK2;
                    num2 = (Integer) aVarB.A(eVar, 10, kotlinx.serialization.internal.j0.a, num2);
                    i4 |= UserVerificationMethods.USER_VERIFY_ALL;
                    iK = i2;
                    iK2 = i;
                    break;
                case 11:
                    i2 = iK;
                    i = iK2;
                    num = (Integer) aVarB.A(eVar, 11, kotlinx.serialization.internal.j0.a, num);
                    i4 |= APSEvent.EXCEPTION_LOG_SIZE;
                    iK = i2;
                    iK2 = i;
                    break;
                case 12:
                    i2 = iK;
                    i = iK2;
                    bool2 = (Boolean) aVarB.A(eVar, 12, kotlinx.serialization.internal.g.a, bool2);
                    i4 |= 4096;
                    iK = i2;
                    iK2 = i;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new g4(i4, iK, iK2, iK3, iK4, iK5, num3, num4, u2Var, x3Var, bool, num2, num, bool2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g4 g4Var = (g4) obj;
        g4Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        int i = g4Var.a;
        Boolean bool = g4Var.m;
        Integer num = g4Var.l;
        Integer num2 = g4Var.k;
        Boolean bool2 = g4Var.j;
        x3 x3Var = g4Var.i;
        u2 u2Var = g4Var.h;
        Integer num3 = g4Var.g;
        Integer num4 = g4Var.f;
        bVarB.w(0, i, eVar);
        bVarB.w(1, g4Var.b, eVar);
        bVarB.w(2, g4Var.c, eVar);
        bVarB.w(3, g4Var.d, eVar);
        bVarB.w(4, g4Var.e, eVar);
        if (bVarB.q(eVar) || num4 != null) {
            bVarB.k(eVar, 5, kotlinx.serialization.internal.j0.a, num4);
        }
        if (bVarB.q(eVar) || num3 != null) {
            bVarB.k(eVar, 6, kotlinx.serialization.internal.j0.a, num3);
        }
        if (bVarB.q(eVar) || u2Var != null) {
            bVarB.k(eVar, 7, s2.a, u2Var);
        }
        if (bVarB.q(eVar) || x3Var != null) {
            bVarB.k(eVar, 8, v3.a, x3Var);
        }
        if (bVarB.q(eVar) || bool2 != null) {
            bVarB.k(eVar, 9, kotlinx.serialization.internal.g.a, bool2);
        }
        if (bVarB.q(eVar) || num2 != null) {
            bVarB.k(eVar, 10, kotlinx.serialization.internal.j0.a, num2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 11, kotlinx.serialization.internal.j0.a, num);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 12, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
