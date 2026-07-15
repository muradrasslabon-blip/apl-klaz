package kotlin.collections;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class w0 {
    public static kotlin.collections.builders.h a(kotlin.collections.builders.h hVar) {
        kotlin.collections.builders.f fVar = hVar.a;
        fVar.b();
        return fVar.i > 0 ? hVar : kotlin.collections.builders.h.b;
    }

    public static Set b(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }
}
