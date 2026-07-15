package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h7 implements kotlinx.serialization.internal.b0 {
    public static final h7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h7 h7Var = new h7();
        a = h7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.PostAdImage", h7Var, 7);
        b1Var.k("storagePath", true);
        b1Var.k("originalPath", true);
        b1Var.k("url", true);
        b1Var.k("isLibraryImage", true);
        b1Var.k("viewport", true);
        b1Var.k("title", true);
        b1Var.k("id", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(v0.a), io.ktor.utils.io.charsets.b.d(o1Var), o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        AdViewport adViewport = null;
        String str = null;
        String strM4 = null;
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
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    zX = aVarB.x(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    adViewport = (AdViewport) aVarB.A(eVar, 4, v0.a, adViewport);
                    i |= 16;
                    break;
                case 5:
                    str = (String) aVarB.A(eVar, 5, kotlinx.serialization.internal.o1.a, str);
                    i |= 32;
                    break;
                case 6:
                    strM4 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new j7(i, strM, strM2, strM3, zX, adViewport, str, strM4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r9, java.lang.Object r10) {
        /*
            r8 = this;
            ebk.data.entities.models.ad.j7 r10 = (ebk.data.entities.models.ad.j7) r10
            r10.getClass()
            java.lang.String r8 = r10.g
            java.lang.String r0 = r10.f
            ebk.data.entities.models.ad.AdViewport r1 = r10.e
            boolean r2 = r10.d
            java.lang.String r3 = r10.c
            java.lang.String r4 = r10.b
            java.lang.String r10 = r10.a
            kotlinx.serialization.descriptors.e r5 = ebk.data.entities.models.ad.h7.descriptor
            kotlinx.serialization.encoding.b r9 = r9.b(r5)
            boolean r6 = r9.q(r5)
            java.lang.String r7 = ""
            if (r6 == 0) goto L22
            goto L28
        L22:
            boolean r6 = kotlin.jvm.internal.n.d(r10, r7)
            if (r6 != 0) goto L2c
        L28:
            r6 = 0
            r9.B(r5, r6, r10)
        L2c:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L33
            goto L39
        L33:
            boolean r10 = kotlin.jvm.internal.n.d(r4, r7)
            if (r10 != 0) goto L3d
        L39:
            r10 = 1
            r9.B(r5, r10, r4)
        L3d:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L44
            goto L4a
        L44:
            boolean r10 = kotlin.jvm.internal.n.d(r3, r7)
            if (r10 != 0) goto L4e
        L4a:
            r10 = 2
            r9.B(r5, r10, r3)
        L4e:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L55
            goto L57
        L55:
            if (r2 == 0) goto L5b
        L57:
            r10 = 3
            r9.z(r5, r10, r2)
        L5b:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L62
            goto L64
        L62:
            if (r1 == 0) goto L6a
        L64:
            ebk.data.entities.models.ad.v0 r10 = ebk.data.entities.models.ad.v0.a
            r2 = 4
            r9.k(r5, r2, r10, r1)
        L6a:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L71
            goto L73
        L71:
            if (r0 == 0) goto L79
        L73:
            kotlinx.serialization.internal.o1 r10 = kotlinx.serialization.internal.o1.a
            r1 = 5
            r9.k(r5, r1, r10, r0)
        L79:
            boolean r10 = r9.q(r5)
            if (r10 == 0) goto L80
            goto L91
        L80:
            java.util.UUID r10 = java.util.UUID.randomUUID()
            java.lang.String r10 = r10.toString()
            r10.getClass()
            boolean r10 = kotlin.jvm.internal.n.d(r8, r10)
            if (r10 != 0) goto L95
        L91:
            r10 = 6
            r9.B(r5, r10, r8)
        L95:
            r9.c(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.ad.h7.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
