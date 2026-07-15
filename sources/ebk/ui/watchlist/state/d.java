package ebk.ui.watchlist.state;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    public d(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a.equals(dVar.a) && this.b.equals(dVar.b) && this.c.equals(dVar.c) && this.d == dVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("WatchlistErrorViewState(title=", this.a, ", text=", this.b, ", buttonText=");
        sbW.append(this.c);
        sbW.append(", animation=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
