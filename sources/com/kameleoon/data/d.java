package com.kameleoon.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a, com.kameleoon.utils.codable.a {
    public Map a;
    public JSONObject b;

    public static List d(Collection collection) {
        if (collection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        TreeMap treeMap = new TreeMap(new androidx.browser.trusted.c(26));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            double d = bVar.b;
            if (!treeMap.containsKey(Double.valueOf(d))) {
                treeMap.put(Double.valueOf(d), new ArrayList());
            }
            List list = (List) treeMap.get(Double.valueOf(d));
            Objects.requireNonNull(list);
            list.add(Integer.valueOf(bVar.a));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = treeMap.values().iterator();
        while (it2.hasNext()) {
            arrayList.add(new c((List) it2.next()));
        }
        return arrayList;
    }

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) {
        c(jSONObject);
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() {
        return this.b;
    }

    public final void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.a = Collections.EMPTY_MAP;
            return;
        }
        this.b = jSONObject;
        HashMap map = new HashMap();
        try {
            HashMap map2 = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Integer numValueOf = Integer.valueOf(Integer.parseInt(next));
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList.add(new b(Integer.parseInt(next2), jSONObject2.optDouble(next2, 0.0d)));
                }
                map2.put(numValueOf, arrayList);
            }
            for (Map.Entry entry : map2.entrySet()) {
                map.put((Integer) entry.getKey(), d((Collection) entry.getValue()));
            }
        } catch (ClassCastException | NumberFormatException | JSONException unused) {
            com.kameleoon.logging.b.f("CB scores has wrong JSON structure: %s", jSONObject.toString());
        }
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return Objects.equals(this.a, ((d) obj).a);
        }
        return false;
    }

    public final String toString() {
        return String.format("CBScores{values: %s}", this.a);
    }
}
