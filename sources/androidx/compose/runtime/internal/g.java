package androidx.compose.runtime.internal;

import androidx.camera.camera2.pipe.p;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.b3;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.m;
import androidx.compose.runtime.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.b implements a0 {
    public static final g d = new g(m.e, 0);

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.b, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof o1) {
            return super.containsKey((o1) obj);
        }
        return false;
    }

    @Override // kotlin.collections.g, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof b3) {
            return super.containsValue((b3) obj);
        }
        return false;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.b
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d e() {
        f fVar = new f(this);
        fVar.g = this;
        return fVar;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.b
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d g() {
        f fVar = new f(this);
        fVar.g = this;
        return fVar;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.b, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof o1) {
            return (b3) super.get((o1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof o1) ? obj2 : (b3) super.getOrDefault((o1) obj, (b3) obj2);
    }

    public final g i(o1 o1Var, b3 b3Var) {
        p pVarU = this.a.u(o1Var, o1Var.hashCode(), 0, b3Var);
        return pVarU == null ? this : new g((m) pVarU.c, this.b + pVarU.b);
    }
}
