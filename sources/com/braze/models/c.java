package com.braze.models;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("com.braze.models.BrazeGeofence", cVar, 12);
        b1Var.k("id", false);
        b1Var.k("latitude", false);
        b1Var.k("longitude", false);
        b1Var.k("radius", false);
        b1Var.k("cooldown_enter", false);
        b1Var.k("cooldown_exit", false);
        b1Var.k("analytics_enabled_enter", false);
        b1Var.k("analytics_enabled_exit", false);
        b1Var.k("enter_events", false);
        b1Var.k("exit_events", false);
        b1Var.k("notification_responsiveness", false);
        b1Var.k("distanceFromGeofenceRefresh", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        u uVar = u.a;
        j0 j0Var = j0.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1.a, uVar, uVar, j0Var, j0Var, j0Var, gVar, gVar, gVar, gVar, j0Var, uVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        boolean zX4 = false;
        int iK4 = 0;
        String strM = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        boolean z = true;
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
                    dC = aVarB.C(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    dC2 = aVarB.C(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK2 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iK3 = aVarB.k(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    zX = aVarB.x(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    zX2 = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    zX3 = aVarB.x(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    zX4 = aVarB.x(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    iK4 = aVarB.k(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    dC3 = aVarB.C(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new BrazeGeofence(i, strM, dC, dC2, iK, iK2, iK3, zX, zX2, zX3, zX4, iK4, dC3, null);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        BrazeGeofence brazeGeofence = (BrazeGeofence) obj;
        dVar.getClass();
        brazeGeofence.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        BrazeGeofence.write$Self$android_sdk_base_release(brazeGeofence, bVarB, eVar);
        bVarB.c(eVar);
    }
}
