package ebk.ui.search2.srp.entities;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.ui.search2.srp.entities.OverridableDatum;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final <T> kotlinx.serialization.b serializer(final kotlinx.serialization.b bVar) {
        bVar.getClass();
        return new kotlinx.serialization.internal.b0() { // from class: ebk.ui.search2.srp.entities.a
            private final kotlinx.serialization.descriptors.e descriptor;

            {
                kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.OverridableDatum", this, 2);
                b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
                b1Var.k("source", true);
                this.descriptor = b1Var;
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] a() {
                return new kotlinx.serialization.b[]{bVar};
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] childSerializers() {
                return new kotlinx.serialization.b[]{bVar, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) OverridableDatum.c[1].getValue())};
            }

            @Override // kotlinx.serialization.b
            public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
                kotlin.h[] hVarArr = OverridableDatum.c;
                boolean z = true;
                int i = 0;
                Object objD = null;
                OverridableDatum.a aVar = null;
                while (z) {
                    int iN = aVarB.n(eVar);
                    if (iN == -1) {
                        z = false;
                    } else if (iN == 0) {
                        objD = aVarB.D(eVar, 0, bVar, objD);
                        i |= 1;
                    } else {
                        if (iN != 1) {
                            androidx.transition.l0.e(iN);
                            return null;
                        }
                        aVar = (OverridableDatum.a) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), aVar);
                        i |= 2;
                    }
                }
                aVarB.c(eVar);
                return new OverridableDatum(i, objD, aVar);
            }

            @Override // kotlinx.serialization.b
            public final kotlinx.serialization.descriptors.e getDescriptor() {
                return this.descriptor;
            }

            @Override // kotlinx.serialization.b
            public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
                OverridableDatum overridableDatum = (OverridableDatum) obj;
                overridableDatum.getClass();
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
                kotlin.h[] hVarArr = OverridableDatum.c;
                kotlinx.serialization.b bVar2 = bVar;
                Object obj2 = overridableDatum.a;
                OverridableDatum.a aVar = overridableDatum.b;
                bVarB.g(eVar, 0, bVar2, obj2);
                if (bVarB.q(eVar) || aVar != OverridableDatum.a.USER_DEFINED) {
                    bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), aVar);
                }
                bVarB.c(eVar);
            }
        };
    }
}
