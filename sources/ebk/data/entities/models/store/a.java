package ebk.data.entities.models.store;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.user_profile.GaUserAccountType;
import java.util.List;
import kotlin.h;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.store.Store", aVar, 26);
        b1Var.k("id", true);
        b1Var.k("userId", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("logoUrl", true);
        b1Var.k("headerImageUrl", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, true);
        b1Var.k("externalUrl", true);
        b1Var.k("commercial", true);
        b1Var.k("phoneNumber", true);
        b1Var.k("phoneNumber2", true);
        b1Var.k("imprint", true);
        b1Var.k("webUrl", true);
        b1Var.k("street", true);
        b1Var.k("zipCode", true);
        b1Var.k("locationName", true);
        b1Var.k("radius", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("openingHours", true);
        b1Var.k("imageUrls", true);
        b1Var.k("summary", true);
        b1Var.k("usps", true);
        b1Var.k("contactPerson", true);
        b1Var.k("userAccountType", true);
        b1Var.k("hasAdShowcase", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = Store.A;
        o1 o1Var = o1.a;
        g gVar = g.a;
        u uVar = u.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, gVar, o1Var, gVar, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, uVar, uVar, hVarArr[19].getValue(), hVarArr[20].getValue(), o1Var, hVarArr[22].getValue(), io.ktor.utils.io.charsets.b.d(c.a), hVarArr[24].getValue(), gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        h[] hVarArr;
        int i;
        h[] hVarArr2;
        boolean z;
        int i2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr3 = Store.A;
        double dC = 0.0d;
        double dC2 = 0.0d;
        GaUserAccountType gaUserAccountType = null;
        StoreContactPerson storeContactPerson = null;
        List list = null;
        boolean z2 = true;
        List list2 = null;
        List list3 = null;
        int i3 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        boolean zX = false;
        String strM7 = null;
        boolean zX2 = false;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        String strM13 = null;
        String strM14 = null;
        String strM15 = null;
        String strM16 = null;
        boolean zX3 = false;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z2 = false;
                    break;
                case 0:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    strM = aVarB.m(eVar, 0);
                    i3 |= 1;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 1:
                    hVarArr = hVarArr3;
                    strM2 = aVarB.m(eVar, 1);
                    i3 |= 2;
                    hVarArr3 = hVarArr;
                    break;
                case 2:
                    hVarArr = hVarArr3;
                    strM3 = aVarB.m(eVar, 2);
                    i3 |= 4;
                    hVarArr3 = hVarArr;
                    break;
                case 3:
                    hVarArr = hVarArr3;
                    strM4 = aVarB.m(eVar, 3);
                    i3 |= 8;
                    hVarArr3 = hVarArr;
                    break;
                case 4:
                    hVarArr = hVarArr3;
                    strM5 = aVarB.m(eVar, 4);
                    i3 |= 16;
                    hVarArr3 = hVarArr;
                    break;
                case 5:
                    hVarArr = hVarArr3;
                    strM6 = aVarB.m(eVar, 5);
                    i3 |= 32;
                    hVarArr3 = hVarArr;
                    break;
                case 6:
                    hVarArr = hVarArr3;
                    zX = aVarB.x(eVar, 6);
                    i3 |= 64;
                    hVarArr3 = hVarArr;
                    break;
                case 7:
                    hVarArr = hVarArr3;
                    strM7 = aVarB.m(eVar, 7);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    hVarArr3 = hVarArr;
                    break;
                case 8:
                    hVarArr = hVarArr3;
                    zX2 = aVarB.x(eVar, 8);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    hVarArr3 = hVarArr;
                    break;
                case 9:
                    hVarArr = hVarArr3;
                    strM8 = aVarB.m(eVar, 9);
                    i3 |= 512;
                    hVarArr3 = hVarArr;
                    break;
                case 10:
                    hVarArr = hVarArr3;
                    strM9 = aVarB.m(eVar, 10);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    hVarArr3 = hVarArr;
                    break;
                case 11:
                    hVarArr = hVarArr3;
                    strM10 = aVarB.m(eVar, 11);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    hVarArr3 = hVarArr;
                    break;
                case 12:
                    hVarArr = hVarArr3;
                    strM11 = aVarB.m(eVar, 12);
                    i3 |= 4096;
                    hVarArr3 = hVarArr;
                    break;
                case 13:
                    hVarArr = hVarArr3;
                    strM12 = aVarB.m(eVar, 13);
                    i3 |= 8192;
                    hVarArr3 = hVarArr;
                    break;
                case 14:
                    hVarArr = hVarArr3;
                    strM13 = aVarB.m(eVar, 14);
                    i3 |= 16384;
                    hVarArr3 = hVarArr;
                    break;
                case 15:
                    hVarArr = hVarArr3;
                    strM14 = aVarB.m(eVar, 15);
                    i = 32768;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                case 16:
                    hVarArr = hVarArr3;
                    strM15 = aVarB.m(eVar, 16);
                    i = 65536;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                case 17:
                    hVarArr = hVarArr3;
                    dC = aVarB.C(eVar, 17);
                    i = 131072;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                case 18:
                    hVarArr = hVarArr3;
                    dC2 = aVarB.C(eVar, 18);
                    i = 262144;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                case 19:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    list2 = (List) aVarB.D(eVar, 19, (kotlinx.serialization.b) hVarArr2[19].getValue(), list2);
                    i2 = 524288;
                    i3 |= i2;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 20:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    list3 = (List) aVarB.D(eVar, 20, (kotlinx.serialization.b) hVarArr2[20].getValue(), list3);
                    i2 = 1048576;
                    i3 |= i2;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 21:
                    hVarArr = hVarArr3;
                    strM16 = aVarB.m(eVar, 21);
                    i = 2097152;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                case 22:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    list = (List) aVarB.D(eVar, 22, (kotlinx.serialization.b) hVarArr2[22].getValue(), list);
                    i2 = 4194304;
                    i3 |= i2;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 23:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    storeContactPerson = (StoreContactPerson) aVarB.A(eVar, 23, c.a, storeContactPerson);
                    i2 = 8388608;
                    i3 |= i2;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 24:
                    hVarArr2 = hVarArr3;
                    z = z2;
                    gaUserAccountType = (GaUserAccountType) aVarB.D(eVar, 24, (kotlinx.serialization.b) hVarArr2[24].getValue(), gaUserAccountType);
                    i2 = 16777216;
                    i3 |= i2;
                    hVarArr3 = hVarArr2;
                    z2 = z;
                    break;
                case 25:
                    hVarArr = hVarArr3;
                    zX3 = aVarB.x(eVar, 25);
                    i = 33554432;
                    i3 |= i;
                    hVarArr3 = hVarArr;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new Store(i3, strM, strM2, strM3, strM4, strM5, strM6, zX, strM7, zX2, strM8, strM9, strM10, strM11, strM12, strM13, strM14, strM15, dC, dC2, list2, list3, strM16, list, storeContactPerson, gaUserAccountType, zX3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x026e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017a  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r32, java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.store.a.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
