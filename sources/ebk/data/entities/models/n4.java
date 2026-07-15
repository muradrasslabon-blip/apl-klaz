package ebk.data.entities.models;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n4 {
    public final <T> kotlinx.serialization.b serializer(final kotlinx.serialization.b bVar) {
        bVar.getClass();
        return new kotlinx.serialization.internal.b0() { // from class: ebk.data.entities.models.m4
            private final kotlinx.serialization.descriptors.e descriptor;

            {
                kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.WrappedValue", this, 1);
                b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
                this.descriptor = b1Var;
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] a() {
                return new kotlinx.serialization.b[]{bVar};
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] childSerializers() {
                return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(bVar)};
            }

            @Override // kotlinx.serialization.b
            public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
                boolean z = true;
                int i = 0;
                Object objA = null;
                while (z) {
                    int iN = aVarB.n(eVar);
                    if (iN == -1) {
                        z = false;
                    } else {
                        if (iN != 0) {
                            androidx.transition.l0.e(iN);
                            return null;
                        }
                        objA = aVarB.A(eVar, 0, bVar, objA);
                        i = 1;
                    }
                }
                aVarB.c(eVar);
                return new o4(i, objA);
            }

            @Override // kotlinx.serialization.b
            public final kotlinx.serialization.descriptors.e getDescriptor() {
                return this.descriptor;
            }

            @Override // kotlinx.serialization.b
            public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
                o4 o4Var = (o4) obj;
                o4Var.getClass();
                Object obj2 = o4Var.a;
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
                if (bVarB.q(eVar) || obj2 != null) {
                    bVarB.k(eVar, 0, bVar, obj2);
                }
                bVarB.c(eVar);
            }
        };
    }
}
