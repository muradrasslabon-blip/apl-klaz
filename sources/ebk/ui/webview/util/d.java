package ebk.ui.webview.util;

import androidx.camera.camera2.adapter.b0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final int a;
    public final String[] b;
    public final String c;

    public d(String str, String[] strArr, int i) {
        this.a = i;
        this.b = strArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        d dVar = (d) obj;
        return this.a == dVar.a && Arrays.equals(this.b, dVar.b) && this.c.equals(dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (((this.a * 31) + Arrays.hashCode(this.b)) * 31);
    }

    public final String toString() {
        return b0.d(this.c, ")", androidx.room.coroutines.f.p("Params(mode=", ", acceptTypes=", Arrays.toString(this.b), ", title=", this.a));
    }
}
