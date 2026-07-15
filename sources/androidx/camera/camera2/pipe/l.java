package androidx.camera.camera2.pipe;

import com.adyen.checkout.components.core.Address;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final String a;
    public final List b;
    public final List c;
    public final ArrayList d;
    public final c0 e;
    public final int f;
    public final Map g;
    public final int h;
    public final int i;
    public final Map j;
    public final List k;
    public final List l;
    public final Map m;
    public final v0 n;
    public final n o;

    public l(String str, List list, List list2, ArrayList arrayList, c0 c0Var, int i, LinkedHashMap linkedHashMap, int i2, kotlin.collections.builders.f fVar, List list3, List list4, n nVar) {
        v0 v0Var = new v0();
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = arrayList;
        this.e = c0Var;
        this.f = i;
        this.g = linkedHashMap;
        this.h = i2;
        this.i = 1;
        this.j = fVar;
        this.k = list3;
        this.l = list4;
        this.m = kotlin.collections.h0.a;
        this.n = v0Var;
        this.o = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.n.d(this.a, lVar.a) && kotlin.jvm.internal.n.d(this.b, lVar.b) && kotlin.jvm.internal.n.d(this.c, lVar.c) && kotlin.jvm.internal.n.d(this.d, lVar.d) && kotlin.jvm.internal.n.d(this.e, lVar.e) && this.f == lVar.f && kotlin.jvm.internal.n.d(this.g, lVar.g) && this.h == lVar.h && this.i == lVar.i && kotlin.jvm.internal.n.d(this.j, lVar.j) && kotlin.jvm.internal.n.d(this.k, lVar.k) && kotlin.jvm.internal.n.d(this.l, lVar.l) && kotlin.jvm.internal.n.d(this.m, lVar.m) && kotlin.jvm.internal.n.d(this.n, lVar.n) && kotlin.jvm.internal.n.d(this.o, lVar.o);
    }

    public final int hashCode() {
        int iD = androidx.appcompat.app.s.d(androidx.appcompat.app.s.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        ArrayList arrayList = this.d;
        int iHashCode = (iD + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        c0 c0Var = this.e;
        return (this.o.hashCode() + ((this.n.hashCode() + androidx.appcompat.app.s.f(androidx.appcompat.app.s.d(androidx.appcompat.app.s.d(androidx.appcompat.app.s.f(androidx.appcompat.app.s.c(this.i, androidx.appcompat.app.s.c(this.h, androidx.appcompat.app.s.f(androidx.appcompat.app.s.c(this.f, (iHashCode + (c0Var != null ? c0Var.hashCode() : 0)) * 31, 31), this.g, 31), 31), 31), this.j, 31), 31, this.k), 31, this.l), this.m, 29791)) * 31)) * 31;
    }

    public final String toString() {
        return "Config(camera=" + ((Object) r.b(this.a)) + ", streams=" + this.b + ", exclusiveStreamGroups=" + this.c + ", input=" + this.d + ", postviewStream=" + this.e + ", sessionTemplate=" + ((Object) m1.b(this.f)) + ", sessionParameters=" + this.g + ", sessionMode=" + ((Object) org.chromium.support_lib_boundary.util.a.Y(this.h)) + ", defaultTemplate=" + ((Object) m1.b(this.i)) + ", defaultParameters=" + this.j + ", defaultListeners=" + this.k + ", graphStateListeners=" + this.l + ", requiredParameters=" + this.m + ", cameraBackendId=" + ((Object) Address.ADDRESS_NULL_PLACEHOLDER) + ", customCameraBackend=null, metadataTransform=" + this.n + ", flags=" + this.o + ", sessionColorSpace=" + ((Object) Address.ADDRESS_NULL_PLACEHOLDER) + ')';
    }
}
