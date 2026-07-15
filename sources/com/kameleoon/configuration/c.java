package com.kameleoon.configuration;

import androidx.appcompat.widget.i3;
import androidx.camera.camera2.pipe.graph.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.kameleoon.utils.codable.a {
    public static final i3 p = new i3(1);
    public JSONObject a;
    public long b;
    public Map c;
    public List d;
    public Map e;
    public Map f;
    public String g;
    public i3 h;
    public final String i;
    public long j;
    public Map k;
    public x l;
    public d m;
    public Map n;
    public Map o;

    public c(String str, String str2) {
        Map map = Collections.EMPTY_MAP;
        this.c = map;
        this.d = Collections.EMPTY_LIST;
        this.e = map;
        this.f = map;
        this.k = map;
        this.n = map;
        this.o = map;
        com.kameleoon.logging.b.d("CALL: new DataFile(environment: '%s')", str);
        this.h = p;
        this.i = str;
        this.g = str2;
        this.l = new x(6);
        com.kameleoon.logging.b.d("RETURN: new DataFile(environment: '%s')", str);
    }

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) throws JSONException {
        c(jSONObject);
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final JSONObject b() {
        if (this.a == null) {
            this.a = new JSONObject();
        }
        try {
            this.a.put("androidsdk_datafile_lastmod", this.g);
        } catch (JSONException e) {
            com.kameleoon.logging.b.f("Failed to apply last-modified to a data file json: %s", e);
        }
        return this.a;
    }

    public final void c(JSONObject jSONObject) throws JSONException {
        androidx.core.util.a aVar;
        x xVar;
        i iVarValueOf;
        a aVar2;
        if (jSONObject.has("updateTime")) {
            this.b = jSONObject.getLong("updateTime");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.b = jCurrentTimeMillis;
            jSONObject.put("updateTime", jCurrentTimeMillis);
        }
        String strOptString = this.g;
        if (!jSONObject.isNull("androidsdk_datafile_lastmod")) {
            strOptString = jSONObject.optString("androidsdk_datafile_lastmod");
        }
        this.g = strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("configuration");
        i3 i3Var = new i3(1 == true ? 1 : 0);
        if (jSONObjectOptJSONObject != null) {
            i3Var.b = jSONObjectOptJSONObject.optBoolean("realTimeUpdate", false);
            String strOptString2 = jSONObjectOptJSONObject.isNull("consentType") ? null : jSONObjectOptJSONObject.optString("consentType");
            try {
                iVarValueOf = i.valueOf(strOptString2.toUpperCase());
            } catch (IllegalArgumentException | NullPointerException unused) {
                com.kameleoon.logging.b.i("Unexpected ConsentType '%s'", strOptString2);
                iVarValueOf = i.NOT_REQUIRED;
            }
            i3Var.c = iVarValueOf == i.REQUIRED;
            String strOptString3 = jSONObjectOptJSONObject.optString("consentOptOutBehavior");
            strOptString3.getClass();
            if (strOptString3.equals("FULLY_BLOCK")) {
                aVar2 = a.COMPLETELY_BLOCKED;
            } else if (strOptString3.equals("PARTIALLY_BLOCK")) {
                aVar2 = a.PARTIALLY_BLOCKED;
            } else {
                com.kameleoon.logging.b.f("Unexpected consent blocking type '%s'", strOptString3);
                aVar2 = a.PARTIALLY_BLOCKED;
            }
            i3Var.d = aVar2;
            i3Var.e = jSONObjectOptJSONObject.isNull("dataApiDomain") ? null : jSONObjectOptJSONObject.optString("dataApiDomain");
        }
        this.h = i3Var;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("segments");
        if (jSONArrayOptJSONArray == null) {
            aVar = new androidx.core.util.a(Collections.EMPTY_MAP, Collections.EMPTY_LIST);
        } else {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                com.kameleoon.targeting.c cVarA = com.kameleoon.targeting.c.a(jSONArrayOptJSONArray.getJSONObject(i));
                int i2 = cVarA.a;
                if (i2 != -1) {
                    map.put(Integer.valueOf(i2), cVarA);
                    if (cVarA.c) {
                        arrayList.add(cVarA);
                    }
                }
            }
            aVar = new androidx.core.util.a(map, arrayList);
        }
        this.c = (Map) aVar.a;
        this.d = (List) aVar.b;
        try {
            xVar = new x(jSONObject.optJSONArray("customData"));
        } catch (ClassCastException | NullPointerException e) {
            com.kameleoon.logging.b.e("Failed to parse custom data info: " + e);
            xVar = new x(6);
        }
        this.l = xVar;
        this.j = jSONObject.optLong("dateModified");
        JSONArray jSONArray = jSONObject.getJSONArray("featureFlags");
        Map map2 = this.c;
        x xVar2 = this.l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            e eVar = new e(jSONArray.getJSONObject(i3), map2, xVar2);
            linkedHashMap.put(eVar.b, eVar);
        }
        this.e = linkedHashMap;
        this.m = jSONObject.has("holdout") ? new d(jSONObject.getJSONObject("holdout")) : null;
        this.a = jSONObject;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        for (e eVar2 : this.e.values()) {
            map3.put(Integer.valueOf(eVar2.a), eVar2);
            for (h hVar : eVar2.g) {
                map4.put(Integer.valueOf(hVar.e.a), new b(hVar));
                for (l lVar : hVar.e.b) {
                    map5.put(lVar.b, lVar);
                }
            }
        }
        this.k = Collections.unmodifiableMap(map3);
        this.n = Collections.unmodifiableMap(map4);
        this.o = Collections.unmodifiableMap(map5);
        Map map6 = this.e;
        HashMap map7 = new HashMap();
        for (e eVar3 : map6.values()) {
            String str = eVar3.e;
            if (str != null) {
                List arrayList2 = (List) map7.get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(2);
                    map7.put(str, arrayList2);
                }
                arrayList2.add(eVar3);
            }
        }
        HashMap map8 = new HashMap();
        for (Map.Entry entry : map7.entrySet()) {
            map8.put((String) entry.getKey(), new f((Collection) entry.getValue()));
        }
        this.f = map8;
    }

    public final String toString() {
        return "DataFile{environment:'" + this.i + "',lastModified:'" + this.g + "',featureFlags:" + this.e.size() + ",settings:" + this.h + "}";
    }
}
