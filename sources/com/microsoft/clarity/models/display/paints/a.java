package com.microsoft.clarity.models.display.paints;

import androidx.appcompat.app.s;
import com.microsoft.clarity.models.i;
import com.microsoft.clarity.protomodels.mutationpayload.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements i {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public a(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final j a() {
        com.microsoft.clarity.protomodels.mutationpayload.i iVarA = j.A();
        iVarA.h();
        j.w((j) iVarA.b, this.d);
        iVarA.h();
        j.x((j) iVarA.b, this.c);
        iVarA.h();
        j.y((j) iVarA.b, this.b);
        iVarA.h();
        j.z((j) iVarA.b, this.a);
        return (j) iVarA.g();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.a, aVar.a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + s.b(this.c, s.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Color4f(r=");
        sb.append(this.a);
        sb.append(", g=");
        sb.append(this.b);
        sb.append(", b=");
        sb.append(this.c);
        sb.append(", a=");
        return s.t(sb, this.d, ')');
    }
}
