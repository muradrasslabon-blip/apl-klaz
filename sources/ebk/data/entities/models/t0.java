package ebk.data.entities.models;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t0 implements kotlinx.serialization.internal.b0 {
    public static final t0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t0 t0Var = new t0();
        a = t0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.DependentAttribute", t0Var, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("parentName", false);
        b1Var.k("dependentAttributeMetadata", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(l.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        AttributeMetadata attributeMetadata = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                attributeMetadata = (AttributeMetadata) aVarB.A(eVar, 2, l.a, attributeMetadata);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new DependentAttribute(i, attributeMetadata, str, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        DependentAttribute dependentAttribute = (DependentAttribute) obj;
        dependentAttribute.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        bVarB.k(eVar, 0, o1Var, dependentAttribute.a);
        bVarB.k(eVar, 1, o1Var, dependentAttribute.b);
        bVarB.k(eVar, 2, l.a, dependentAttribute.c);
        bVarB.c(eVar);
    }
}
