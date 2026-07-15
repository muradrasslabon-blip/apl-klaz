package ebk.ui.search2.srp.entities;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.location.SelectedLocation;
import java.util.Map;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.b0 {
    public static final g0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g0 g0Var = new g0();
        a = g0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.SRPQueryData", g0Var, 12);
        b1Var.k("categoryId", true);
        b1Var.k(SearchIntents.EXTRA_QUERY, true);
        b1Var.k("sortType", true);
        b1Var.k("actualQueryText", true);
        b1Var.k("attributes", true);
        b1Var.k("localizedAttributes", true);
        b1Var.k("offerType", true);
        b1Var.k("posterType", true);
        b1Var.k("selectedLocation", true);
        b1Var.k("onlyBuyNow", true);
        b1Var.k("globalShippingType", true);
        b1Var.k("shippingCarrierType", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = SRPQueryData.$childSerializers;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), hVarArr[2].getValue(), o1.a, hVarArr[4].getValue(), hVarArr[5].getValue(), hVarArr[6].getValue(), hVarArr[7].getValue(), ebk.data.entities.models.location.d0.a, kotlinx.serialization.internal.g.a, hVarArr[10].getValue(), hVarArr[11].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlin.h[] hVarArr;
        boolean z;
        kotlin.h[] hVarArr2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr3 = SRPQueryData.$childSerializers;
        v0 v0Var = null;
        g gVar = null;
        SelectedLocation selectedLocation = null;
        boolean z2 = true;
        b0 b0Var = null;
        int i = 0;
        OverridableDatum overridableDatum = null;
        OverridableDatum overridableDatum2 = null;
        OverridableDatum overridableDatum3 = null;
        String strM = null;
        Map map = null;
        Map map2 = null;
        OverridableDatum overridableDatum4 = null;
        int i2 = 1;
        boolean zX = false;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z2 = false;
                    i2 = 1;
                    break;
                case 0:
                    kotlin.h[] hVarArr4 = hVarArr3;
                    overridableDatum = (OverridableDatum) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr4[0].getValue(), overridableDatum);
                    i |= 1;
                    hVarArr3 = hVarArr4;
                    z2 = z2;
                    i2 = 1;
                    break;
                case 1:
                    hVarArr = hVarArr3;
                    z = z2;
                    overridableDatum2 = (OverridableDatum) aVarB.D(eVar, i2, (kotlinx.serialization.b) hVarArr[i2].getValue(), overridableDatum2);
                    i |= 2;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 2:
                    hVarArr = hVarArr3;
                    z = z2;
                    overridableDatum3 = (OverridableDatum) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), overridableDatum3);
                    i |= 4;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 3:
                    hVarArr2 = hVarArr3;
                    strM = aVarB.m(eVar, 3);
                    i |= 8;
                    hVarArr3 = hVarArr2;
                    break;
                case 4:
                    hVarArr = hVarArr3;
                    z = z2;
                    map = (Map) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
                    i |= 16;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 5:
                    hVarArr = hVarArr3;
                    z = z2;
                    map2 = (Map) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map2);
                    i |= 32;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 6:
                    hVarArr = hVarArr3;
                    z = z2;
                    overridableDatum4 = (OverridableDatum) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), overridableDatum4);
                    i |= 64;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 7:
                    hVarArr = hVarArr3;
                    z = z2;
                    b0Var = (b0) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), b0Var);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 8:
                    hVarArr = hVarArr3;
                    z = z2;
                    selectedLocation = (SelectedLocation) aVarB.D(eVar, 8, ebk.data.entities.models.location.d0.a, selectedLocation);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 9:
                    hVarArr2 = hVarArr3;
                    zX = aVarB.x(eVar, 9);
                    i |= 512;
                    hVarArr3 = hVarArr2;
                    break;
                case 10:
                    hVarArr = hVarArr3;
                    z = z2;
                    gVar = (g) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), gVar);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 11:
                    hVarArr = hVarArr3;
                    z = z2;
                    v0Var = (v0) aVarB.D(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), v0Var);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new SRPQueryData(i, overridableDatum, overridableDatum2, overridableDatum3, strM, map, map2, overridableDatum4, b0Var, selectedLocation, zX, gVar, v0Var, (j1) null);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SRPQueryData sRPQueryData = (SRPQueryData) obj;
        sRPQueryData.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        SRPQueryData.write$Self$data(sRPQueryData, bVarB, eVar);
        bVarB.c(eVar);
    }
}
