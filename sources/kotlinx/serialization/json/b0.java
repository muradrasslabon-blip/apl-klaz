package kotlinx.serialization.json;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final a0 a() {
        return new a0(this.a);
    }

    public final n b(String str, n nVar) {
        str.getClass();
        nVar.getClass();
        return (n) this.a.put(str, nVar);
    }
}
