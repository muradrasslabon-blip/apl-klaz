package ebk.data.entities.models.mortgage;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l {
    public static final k Companion = new k();
    public final float a;
    public final String b;

    public /* synthetic */ l(String str, int i, float f) {
        if (3 != (i & 3)) {
            z0.j(i, 3, j.a.getDescriptor());
            throw null;
        }
        this.a = f;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.a, lVar.a) == 0 && kotlin.jvm.internal.n.d(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MortgagePostResponse(monthlyPayment=" + this.a + ", url=" + this.b + ")";
    }
}
