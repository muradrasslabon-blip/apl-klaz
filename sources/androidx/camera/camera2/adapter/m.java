package androidx.camera.camera2.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final androidx.camera.core.impl.h0 a;
    public final androidx.camera.core.e b;

    public m(androidx.camera.core.impl.h0 h0Var, androidx.camera.core.e eVar) {
        h0Var.getClass();
        this.a = h0Var;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && kotlin.jvm.internal.n.d(this.b, mVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        androidx.camera.core.e eVar = this.b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "CombinedCameraState(state=" + this.a + ", error=" + this.b + ')';
    }
}
