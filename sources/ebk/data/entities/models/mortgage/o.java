package ebk.data.entities.models.mortgage;

import androidx.appcompat.app.s;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {
    public static final n Companion = new n();
    public final float a;
    public final float b;
    public final f c;
    public final c d;

    public /* synthetic */ o(int i, float f, float f2, f fVar, c cVar) {
        if (12 != (i & 12)) {
            z0.j(i, 12, m.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.b = f2;
        }
        this.c = fVar;
        this.d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.a, oVar.a) == 0 && Float.compare(this.b, oVar.b) == 0 && kotlin.jvm.internal.n.d(this.c, oVar.c) && kotlin.jvm.internal.n.d(this.d, oVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + s.b(this.b, Float.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "MortgageSettings(additionalCosts=" + this.a + ", equity=" + this.b + ", loanSettings=" + this.c + ", interestRateSettings=" + this.d + ")";
    }
}
