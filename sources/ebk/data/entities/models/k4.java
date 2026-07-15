package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k4 {
    public final <T> kotlinx.serialization.b serializer(final kotlinx.serialization.b bVar) {
        bVar.getClass();
        return new kotlinx.serialization.internal.b0() { // from class: ebk.data.entities.models.j4
            private final kotlinx.serialization.descriptors.e descriptor;

            {
                kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.WrappedRange", this, 2);
                b1Var.k("min", true);
                b1Var.k("max", true);
                this.descriptor = b1Var;
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] a() {
                return new kotlinx.serialization.b[]{bVar};
            }

            @Override // kotlinx.serialization.internal.b0
            public final kotlinx.serialization.b[] childSerializers() {
                kotlinx.serialization.b bVar2 = bVar;
                return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(bVar2), io.ktor.utils.io.charsets.b.d(bVar2)};
            }

            @Override // kotlinx.serialization.b
            public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
                boolean z = true;
                int i = 0;
                Object objA = null;
                Object objA2 = null;
                while (z) {
                    int iN = aVarB.n(eVar);
                    if (iN != -1) {
                        kotlinx.serialization.b bVar2 = bVar;
                        if (iN == 0) {
                            objA = aVarB.A(eVar, 0, bVar2, objA);
                            i |= 1;
                        } else {
                            if (iN != 1) {
                                androidx.transition.l0.e(iN);
                                return null;
                            }
                            objA2 = aVarB.A(eVar, 1, bVar2, objA2);
                            i |= 2;
                        }
                    } else {
                        z = false;
                    }
                }
                aVarB.c(eVar);
                return new l4(i, objA, objA2);
            }

            @Override // kotlinx.serialization.b
            public final kotlinx.serialization.descriptors.e getDescriptor() {
                return this.descriptor;
            }

            @Override // kotlinx.serialization.b
            public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
                l4 l4Var = (l4) obj;
                l4Var.getClass();
                Object obj2 = l4Var.b;
                Object obj3 = l4Var.a;
                kotlinx.serialization.descriptors.e eVar = this.descriptor;
                kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
                boolean zQ = bVarB.q(eVar);
                kotlinx.serialization.b bVar2 = bVar;
                if (zQ || obj3 != null) {
                    bVarB.k(eVar, 0, bVar2, obj3);
                }
                if (bVarB.q(eVar) || obj2 != null) {
                    bVarB.k(eVar, 1, bVar2, obj2);
                }
                bVarB.c(eVar);
            }
        };
    }
}
