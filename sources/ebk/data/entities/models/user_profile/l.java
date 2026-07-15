package ebk.data.entities.models.user_profile;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements kotlinx.serialization.internal.b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.BizCapabilities", lVar, 20);
        b1Var.k("mayUploadMorePictures", true);
        b1Var.k("suppressEmotionSurvey", true);
        b1Var.k("showProHelpCenter", true);
        b1Var.k("showRealEstateHelpCenter", true);
        b1Var.k("showFormalAdOwnerLabel", true);
        b1Var.k("showRealEstateBookingOverview", true);
        b1Var.k("unlimitedAdLifetime", true);
        b1Var.k("useFormalLanguageInBadgeDescriptions", true);
        b1Var.k("eligibleForAdDeactivation", true);
        b1Var.k("eligibleForContinuousTopAd", true);
        b1Var.k("eligibleForContinuousHighlight", true);
        b1Var.k("eligibleForContinuousPriorityAd", true);
        b1Var.k("eligibleForShowcase", true);
        b1Var.k("eligibleForAdDescriptionFormatting", true);
        b1Var.k("eligibleForAdDocuments", true);
        b1Var.k("eligibleForCustomerSupport", true);
        b1Var.k("eligibleForVirtualTour", true);
        b1Var.k("eligibleForVideo", true);
        b1Var.k("eligibleForWatchlistNotifications", true);
        b1Var.k("eligibleForWatchlistNotificationsPreview", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i2 = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        boolean zX4 = false;
        boolean zX5 = false;
        boolean zX6 = false;
        boolean zX7 = false;
        boolean zX8 = false;
        boolean zX9 = false;
        boolean zX10 = false;
        boolean zX11 = false;
        boolean zX12 = false;
        boolean zX13 = false;
        boolean zX14 = false;
        boolean zX15 = false;
        boolean zX16 = false;
        boolean zX17 = false;
        boolean zX18 = false;
        boolean zX19 = false;
        boolean zX20 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    zX = aVarB.x(eVar, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    zX2 = aVarB.x(eVar, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    zX3 = aVarB.x(eVar, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    zX4 = aVarB.x(eVar, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    zX5 = aVarB.x(eVar, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    zX6 = aVarB.x(eVar, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    zX7 = aVarB.x(eVar, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    zX8 = aVarB.x(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    zX9 = aVarB.x(eVar, 8);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                case 9:
                    zX10 = aVarB.x(eVar, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    zX11 = aVarB.x(eVar, 10);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    continue;
                case 11:
                    zX12 = aVarB.x(eVar, 11);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    continue;
                case 12:
                    zX13 = aVarB.x(eVar, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    zX14 = aVarB.x(eVar, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    zX15 = aVarB.x(eVar, 14);
                    i2 |= 16384;
                    continue;
                case 15:
                    zX16 = aVarB.x(eVar, 15);
                    i = 32768;
                    break;
                case 16:
                    zX17 = aVarB.x(eVar, 16);
                    i = 65536;
                    break;
                case 17:
                    zX18 = aVarB.x(eVar, 17);
                    i = 131072;
                    break;
                case 18:
                    zX19 = aVarB.x(eVar, 18);
                    i = 262144;
                    break;
                case 19:
                    zX20 = aVarB.x(eVar, 19);
                    i = 524288;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
            i2 |= i;
        }
        aVarB.c(eVar);
        return new BizCapabilities(i2, zX, zX2, zX3, zX4, zX5, zX6, zX7, zX8, zX9, zX10, zX11, zX12, zX13, zX14, zX15, zX16, zX17, zX18, zX19, zX20);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        boolean z;
        BizCapabilities bizCapabilities = (BizCapabilities) obj;
        bizCapabilities.getClass();
        boolean z2 = bizCapabilities.t;
        boolean z3 = bizCapabilities.s;
        boolean z4 = bizCapabilities.r;
        boolean z5 = bizCapabilities.q;
        boolean z6 = bizCapabilities.p;
        boolean z7 = bizCapabilities.o;
        boolean z8 = bizCapabilities.n;
        boolean z9 = bizCapabilities.m;
        boolean z10 = bizCapabilities.l;
        boolean z11 = bizCapabilities.k;
        boolean z12 = bizCapabilities.j;
        boolean z13 = bizCapabilities.i;
        boolean z14 = bizCapabilities.h;
        boolean z15 = bizCapabilities.g;
        boolean z16 = bizCapabilities.f;
        boolean z17 = bizCapabilities.e;
        boolean z18 = bizCapabilities.d;
        boolean z19 = bizCapabilities.c;
        boolean z20 = bizCapabilities.b;
        boolean z21 = bizCapabilities.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || z21) {
            z = z8;
            bVarB.z(eVar, 0, z21);
        } else {
            z = z8;
        }
        if (bVarB.q(eVar) || z20) {
            bVarB.z(eVar, 1, z20);
        }
        if (bVarB.q(eVar) || z19) {
            bVarB.z(eVar, 2, z19);
        }
        if (bVarB.q(eVar) || z18) {
            bVarB.z(eVar, 3, z18);
        }
        if (bVarB.q(eVar) || z17) {
            bVarB.z(eVar, 4, z17);
        }
        if (bVarB.q(eVar) || z16) {
            bVarB.z(eVar, 5, z16);
        }
        if (bVarB.q(eVar) || z15) {
            bVarB.z(eVar, 6, z15);
        }
        if (bVarB.q(eVar) || z14) {
            bVarB.z(eVar, 7, z14);
        }
        if (bVarB.q(eVar) || z13) {
            bVarB.z(eVar, 8, z13);
        }
        if (bVarB.q(eVar) || z12) {
            bVarB.z(eVar, 9, z12);
        }
        if (bVarB.q(eVar) || z11) {
            bVarB.z(eVar, 10, z11);
        }
        if (bVarB.q(eVar) || !z10) {
            bVarB.z(eVar, 11, z10);
        }
        if (bVarB.q(eVar) || z9) {
            bVarB.z(eVar, 12, z9);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 13, z);
        }
        if (bVarB.q(eVar) || z7) {
            bVarB.z(eVar, 14, z7);
        }
        if (bVarB.q(eVar) || z6) {
            bVarB.z(eVar, 15, z6);
        }
        if (bVarB.q(eVar) || z5) {
            bVarB.z(eVar, 16, z5);
        }
        if (bVarB.q(eVar) || z4) {
            bVarB.z(eVar, 17, z4);
        }
        if (bVarB.q(eVar) || z3) {
            bVarB.z(eVar, 18, z3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 19, z2);
        }
        bVarB.c(eVar);
    }
}
