package com.microsoft.clarity.models.display.paints.shaders;

import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final long a;
    public final long b;
    public final ArrayList c;
    public final List d;
    public final List e;

    public b(long j, long j2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = j;
        this.b = j2;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c.equals(bVar.c) && n.d(this.d, bVar.d) && n.d(this.e, bVar.e);
    }

    public final int hashCode() {
        int iD = g1.d(this.c, g1.a(Long.hashCode(this.a) * 31, 31, this.b), 31);
        List list = this.d;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.e;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "GradientShaderDescriptor(tileMode=" + this.a + ", gradFlags=" + this.b + ", colors=" + this.c + ", pos=" + this.d + ", localMatrix=" + this.e + ')';
    }
}
