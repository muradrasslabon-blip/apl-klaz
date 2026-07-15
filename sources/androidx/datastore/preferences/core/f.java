package androidx.datastore.preferences.core;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public abstract Map a();

    public abstract Object b(d dVar);

    public final a c() {
        return new a(new LinkedHashMap(a()), false);
    }
}
