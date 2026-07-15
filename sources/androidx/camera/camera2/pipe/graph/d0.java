package androidx.camera.camera2.pipe.graph;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public final androidx.camera.camera2.pipe.a a;
    public final androidx.camera.camera2.pipe.b b;
    public final androidx.camera.camera2.pipe.d c;
    public final androidx.camera.camera2.pipe.i0 d;
    public final List e;
    public final List f;
    public final List g;
    public final Boolean h;
    public final Boolean i;
    public final Boolean j;

    public d0(androidx.camera.camera2.pipe.a aVar, androidx.camera.camera2.pipe.b bVar, androidx.camera.camera2.pipe.d dVar, androidx.camera.camera2.pipe.i0 i0Var, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.a = aVar;
        this.b = bVar;
        this.c = dVar;
        this.d = i0Var;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = bool;
        this.i = bool2;
        this.j = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.n.d(this.a, d0Var.a) && kotlin.jvm.internal.n.d(this.b, d0Var.b) && kotlin.jvm.internal.n.d(this.c, d0Var.c) && kotlin.jvm.internal.n.d(this.d, d0Var.d) && kotlin.jvm.internal.n.d(this.e, d0Var.e) && kotlin.jvm.internal.n.d(this.f, d0Var.f) && kotlin.jvm.internal.n.d(this.g, d0Var.g) && kotlin.jvm.internal.n.d(this.h, d0Var.h) && kotlin.jvm.internal.n.d(this.i, d0Var.i) && kotlin.jvm.internal.n.d(this.j, d0Var.j);
    }

    public final int hashCode() {
        androidx.camera.camera2.pipe.a aVar = this.a;
        int iHashCode = (aVar == null ? 0 : Integer.hashCode(aVar.a)) * 31;
        androidx.camera.camera2.pipe.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : Integer.hashCode(bVar.a))) * 31;
        androidx.camera.camera2.pipe.d dVar = this.c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : Integer.hashCode(dVar.a))) * 31;
        androidx.camera.camera2.pipe.i0 i0Var = this.d;
        int iHashCode4 = (iHashCode3 + (i0Var == null ? 0 : Integer.hashCode(i0Var.a))) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.g;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.j;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "State3A(aeMode=" + this.a + ", afMode=" + this.b + ", awbMode=" + this.c + ", flashMode=" + this.d + ", aeRegions=" + this.e + ", afRegions=" + this.f + ", awbRegions=" + this.g + ", aeLock=" + this.h + ", afLock=" + this.i + ", awbLock=" + this.j + ')';
    }
}
