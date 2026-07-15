package ebk.ui.vip.state;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final float a;
    public final String b;
    public final kotlin.ranges.c c;
    public final String d;
    public final String e;
    public final int f;

    public b(float f, String str, kotlin.ranges.c cVar, String str2, String str3, int i) {
        this.a = f;
        this.b = str;
        this.c = cVar;
        this.d = str2;
        this.e = str3;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.a, bVar.a) == 0 && this.b.equals(bVar.b) && this.c.equals(bVar.c) && this.d.equals(bVar.d) && this.e.equals(bVar.e) && this.f == bVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + g1.c(g1.c((this.c.hashCode() + g1.c(Float.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "SliderValues(currentValue=" + this.a + ", currentLabel=" + this.b + ", range=" + this.c + ", minLabel=" + this.d + ", maxLabel=" + this.e + ", amountOfSteps=" + this.f + ")";
    }
}
