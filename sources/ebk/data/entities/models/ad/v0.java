package ebk.data.entities.models.ad;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements kotlinx.serialization.internal.b0 {
    public static final v0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AdViewport", v0Var, 4);
        b1Var.k("marginLeft", true);
        b1Var.k("marginTop", true);
        b1Var.k("marginRight", true);
        b1Var.k("marginBottom", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.a0 a0Var = kotlinx.serialization.internal.a0.a;
        return new kotlinx.serialization.b[]{a0Var, a0Var, a0Var, a0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                fR = aVarB.r(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                fR2 = aVarB.r(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                fR3 = aVarB.r(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                fR4 = aVarB.r(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new AdViewport(fR, fR2, fR3, fR4, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AdViewport adViewport = (AdViewport) obj;
        adViewport.getClass();
        float f = adViewport.d;
        float f2 = adViewport.c;
        float f3 = adViewport.b;
        float f4 = adViewport.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || Float.compare(f4, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 0, f4);
        }
        if (bVarB.q(eVar) || Float.compare(f3, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 1, f3);
        }
        if (bVarB.q(eVar) || Float.compare(f2, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 2, f2);
        }
        if (bVarB.q(eVar) || Float.compare(f, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 3, f);
        }
        bVarB.c(eVar);
    }
}
