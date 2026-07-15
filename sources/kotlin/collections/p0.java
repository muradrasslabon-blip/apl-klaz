package kotlin.collections;

import androidx.camera.camera2.pipe.g1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class p0 extends o0 {
    public static Object b(Map map, Object obj) {
        map.getClass();
        if (map instanceof m0) {
            return ((m0) map).f();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        com.google.gson.internal.b.t(g1.o(obj, "Key ", " is missing in the map."));
        return null;
    }

    public static HashMap c(kotlin.m... mVarArr) {
        HashMap map = new HashMap(o0.a(mVarArr.length));
        l(map, mVarArr);
        return map;
    }

    public static Map d(kotlin.m... mVarArr) {
        if (mVarArr.length <= 0) {
            return h0.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(mVarArr.length));
        l(linkedHashMap, mVarArr);
        return linkedHashMap;
    }

    public static Map e(Map map, Iterable iterable) {
        map.getClass();
        iterable.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        setKeySet.removeAll(b0.t(iterable));
        return h(linkedHashMap);
    }

    public static Map f(Map map, Object obj) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        return h(linkedHashMap);
    }

    public static LinkedHashMap g(kotlin.m... mVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(mVarArr.length));
        l(linkedHashMap, mVarArr);
        return linkedHashMap;
    }

    public static final Map h(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return h0.a;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap i(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map j(Map map, List list) {
        map.getClass();
        if (map.isEmpty()) {
            return m(list);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        k(linkedHashMap, list);
        return linkedHashMap;
    }

    public static void k(Map map, Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            kotlin.m mVar = (kotlin.m) it.next();
            map.put(mVar.a, mVar.b);
        }
    }

    public static void l(Map map, kotlin.m[] mVarArr) {
        map.getClass();
        for (kotlin.m mVar : mVarArr) {
            map.put(mVar.a, mVar.b);
        }
    }

    public static Map m(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            k(linkedHashMap, iterable);
            return h(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h0.a;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(collection.size()));
            k(linkedHashMap2, iterable);
            return linkedHashMap2;
        }
        kotlin.m mVar = (kotlin.m) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        mVar.getClass();
        Map mapSingletonMap = Collections.singletonMap(mVar.a, mVar.b);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map n(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return h0.a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap o(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
