package androidx.palette.graphics;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public d(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iF = androidx.core.graphics.c.f(4.5f, -1, i);
        int iF2 = androidx.core.graphics.c.f(3.0f, -1, i);
        if (iF != -1 && iF2 != -1) {
            this.h = androidx.core.graphics.c.i(-1, iF);
            this.g = androidx.core.graphics.c.i(-1, iF2);
            this.f = true;
            return;
        }
        int iF3 = androidx.core.graphics.c.f(4.5f, -16777216, i);
        int iF4 = androidx.core.graphics.c.f(3.0f, -16777216, i);
        if (iF3 == -1 || iF4 == -1) {
            this.h = iF != -1 ? androidx.core.graphics.c.i(-1, iF) : androidx.core.graphics.c.i(-16777216, iF3);
            this.g = iF2 != -1 ? androidx.core.graphics.c.i(-1, iF2) : androidx.core.graphics.c.i(-16777216, iF4);
            this.f = true;
        } else {
            this.h = androidx.core.graphics.c.i(-16777216, iF3);
            this.g = androidx.core.graphics.c.i(-16777216, iF4);
            this.f = true;
        }
    }

    public final float[] b() {
        if (this.i == null) {
            this.i = new float[3];
        }
        androidx.core.graphics.c.a(this.i, this.a, this.b, this.c);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.e == dVar.e && this.d == dVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(d.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
