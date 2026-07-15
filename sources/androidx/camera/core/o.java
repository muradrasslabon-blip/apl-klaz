package androidx.camera.core;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final ArrayList a;
    public final androidx.camera.core.impl.k b;

    public o(ArrayList arrayList, androidx.camera.core.impl.k kVar) {
        this.a = arrayList;
        this.b = kVar;
        androidx.core.util.e.b("Camera ID set cannot be empty.", !arrayList.isEmpty());
    }

    public final String a() {
        ArrayList arrayList = this.a;
        androidx.core.util.e.g("getInternalId() is only available for single-camera identifiers.", arrayList.size() == 1);
        return (String) kotlin.collections.e0.K(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a.equals(oVar.a) && kotlin.jvm.internal.n.d(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        androidx.camera.core.impl.k kVar = this.b;
        return iHashCode + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraIdentifier{cameraIds=");
        sb.append(kotlin.collections.e0.S(this.a, ",", null, null, null, 62));
        androidx.camera.core.impl.k kVar = this.b;
        if (kVar != null) {
            str = ", compatId=" + kVar;
        } else {
            str = "";
        }
        return androidx.appcompat.app.s.v(sb, str, '}');
    }
}
