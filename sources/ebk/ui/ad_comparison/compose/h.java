package ebk.ui.ad_comparison.compose;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends j {
    public final float b;

    public h(float f) {
        super(f);
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && androidx.compose.ui.unit.f.b(this.b, ((h) obj).b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return s.s("SingleAd(width=", androidx.compose.ui.unit.f.c(this.b), ")");
    }
}
