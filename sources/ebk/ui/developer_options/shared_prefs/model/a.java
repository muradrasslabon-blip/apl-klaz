package ebk.ui.developer_options.shared_prefs.model;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final String b;
    public final b c;

    public a(String str, String str2, b bVar) {
        bVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c == aVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("DevOptionsSharedPrefsData(key=", this.a, ", value=", this.b, ", parent=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
