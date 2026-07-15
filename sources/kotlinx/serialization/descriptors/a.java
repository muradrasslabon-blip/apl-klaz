package kotlinx.serialization.descriptors;

import androidx.camera.camera2.adapter.b0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final String a;
    public List b = g0.a;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public a(String str) {
        this.a = str;
    }

    public final void a(String str, e eVar, boolean z) {
        str.getClass();
        eVar.getClass();
        if (!this.d.add(str)) {
            StringBuilder sbG = b0.g("Element with name '", str, "' is already registered in ");
            sbG.append(this.a);
            throw new IllegalArgumentException(sbG.toString().toString());
        }
        this.c.add(str);
        this.e.add(eVar);
        this.f.add(g0.a);
        this.g.add(Boolean.valueOf(z));
    }
}
