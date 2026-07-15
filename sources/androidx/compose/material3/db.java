package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class db {
    public final float a;
    public final float b;
    public final float c;

    public db(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return androidx.compose.ui.unit.f.b(this.a, dbVar.a) && androidx.compose.ui.unit.f.b(this.b, dbVar.b) && androidx.compose.ui.unit.f.b(this.c, dbVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        float f = this.a;
        sb.append((Object) androidx.compose.ui.unit.f.c(f));
        sb.append(", right=");
        float f2 = this.b;
        sb.append((Object) androidx.compose.ui.unit.f.c(f + f2));
        sb.append(", width=");
        sb.append((Object) androidx.compose.ui.unit.f.c(f2));
        sb.append(", contentWidth=");
        sb.append((Object) androidx.compose.ui.unit.f.c(this.c));
        sb.append(')');
        return sb.toString();
    }
}
