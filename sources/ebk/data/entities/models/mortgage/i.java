package ebk.data.entities.models.mortgage;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public final int a;
    public final int b;
    public final float c;

    public /* synthetic */ i(float f, int i, int i2, int i3) {
        if (7 != (i & 7)) {
            z0.j(i, 7, g.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b && Float.compare(this.c, iVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + s.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return g1.l(this.c, ")", g1.u("MortgagePostBody(principle=", this.a, ", numberOfPeriodsInYears=", this.b, ", interestRate="));
    }

    public i(int i, int i2, float f) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }
}
