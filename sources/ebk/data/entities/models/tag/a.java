package ebk.data.entities.models.tag;

import androidx.transition.l0;
import kotlin.h;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.tag.Tag", aVar, 2);
        b1Var.k("text", false);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, Tag.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = Tag.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        TagType tagType = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                tagType = (TagType) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), tagType);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new Tag(i, strM, tagType);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        Tag tag = (Tag) obj;
        tag.getClass();
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = Tag.c;
        String str = tag.a;
        TagType tagType = tag.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || tagType != TagType.Neutral) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), tagType);
        }
        bVarB.c(eVar);
    }
}
