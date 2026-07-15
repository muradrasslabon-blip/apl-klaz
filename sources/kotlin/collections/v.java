package kotlin.collections;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class v {
    public static kotlin.collections.builders.b a(List list) {
        list.getClass();
        kotlin.collections.builders.b bVar = (kotlin.collections.builders.b) list;
        bVar.i();
        bVar.c = true;
        return bVar.b > 0 ? bVar : kotlin.collections.builders.b.d;
    }

    public static kotlin.collections.builders.b b() {
        return new kotlin.collections.builders.b(10);
    }

    public static List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }
}
