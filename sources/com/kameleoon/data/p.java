package com.kameleoon.data;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements a, com.kameleoon.utils.codable.a {
    public ArrayDeque a;
    public int b;

    @Override // com.kameleoon.utils.codable.a
    public final /* bridge */ /* synthetic */ Object a(JSONObject jSONObject) {
        d(jSONObject);
        return this;
    }

    @Override // com.kameleoon.utils.codable.a
    public final synchronized JSONObject b() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("visitNumber", this.b);
            ArrayList arrayList = new ArrayList(this.a.size());
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                arrayList.add(((o) it.next()).b());
            }
            jSONObject.put("visits", new JSONArray((Collection) arrayList));
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final synchronized void c() {
        try {
            if (this.a.size() == 26) {
                this.a.removeLast();
            }
            ArrayDeque arrayDeque = this.a;
            o oVar = new o();
            long jCurrentTimeMillis = System.currentTimeMillis();
            oVar.b = jCurrentTimeMillis;
            oVar.a = jCurrentTimeMillis;
            arrayDeque.addFirst(oVar);
            if (this.a.size() > 1) {
                this.b++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(JSONObject jSONObject) {
        try {
            this.a.clear();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("prevVisitTimestamps");
            int i = 0;
            if (jSONArrayOptJSONArray != null) {
                int iMin = Math.min(jSONArrayOptJSONArray.length(), 26);
                while (i < iMin) {
                    long j = jSONArrayOptJSONArray.getLong(i);
                    this.a.add(new o(j, j));
                    i++;
                }
                this.b = this.a.size();
                return;
            }
            this.b = jSONObject.getInt("visitNumber");
            JSONArray jSONArray = jSONObject.getJSONArray("visits");
            int iMin2 = Math.min(jSONArray.length(), 26);
            while (i < iMin2) {
                ArrayDeque arrayDeque = this.a;
                o oVar = new o(0L, 0L);
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                oVar.a = jSONObject2.getLong("timeStarted");
                oVar.b = jSONObject2.getLong("timeLastActivity");
                arrayDeque.add(oVar);
                i++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long e() {
        if (this.a.size() < 2) {
            return 0L;
        }
        Iterator it = this.a.iterator();
        return Math.max(((o) it.next()).a - ((o) it.next()).b, 1800000L);
    }

    public final synchronized boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        synchronized (pVar) {
            if (this.b == pVar.b && this.a.size() == pVar.a.size()) {
                Iterator it = this.a.iterator();
                Iterator it2 = pVar.a.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    if (!Objects.equals(it.next(), it2.next())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
    }

    public final synchronized String toString() {
        return "VisitorVisits{visitNumber:" + this.b + ",visits:" + this.a + '}';
    }
}
