package ebk.ui.plp.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final int a;
    public final Integer b;
    public final int c;

    public g(int i, int i2, Integer num) {
        this.a = i;
        this.b = num;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && kotlin.jvm.internal.n.d(this.b, gVar.b) && this.c == gVar.c;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PLPV2ProTierFeatureBottomSheetViewState(titleResId=");
        sb.append(this.a);
        sb.append(", descriptionResId=");
        sb.append(this.b);
        sb.append(", imageResId=");
        return androidx.appcompat.app.s.n(this.c, ")", sb);
    }
}
