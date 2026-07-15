package com.kameleoon.targeting.condition;

import java.util.ArrayDeque;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends i {
    public final boolean f;

    public u(JSONObject jSONObject) {
        super(jSONObject, Long.valueOf(jSONObject.optLong("countInMillis", Long.MIN_VALUE)));
        this.f = r.FIRST_VISIT.toString().equals(this.a);
    }

    @Override // com.kameleoon.targeting.condition.q
    public final boolean a(Object obj) {
        long j;
        if ((obj == null || (obj instanceof com.kameleoon.data.p)) && ((Long) this.d).longValue() != Long.MIN_VALUE) {
            com.kameleoon.data.p pVar = (com.kameleoon.data.p) obj;
            if (pVar.a.size() >= 2) {
                ArrayDeque arrayDeque = pVar.a;
                if (this.f) {
                    j = ((com.kameleoon.data.o) arrayDeque.getLast()).a;
                } else {
                    Iterator it = arrayDeque.iterator();
                    it.next();
                    j = ((com.kameleoon.data.o) it.next()).a;
                }
                return c(Long.valueOf(System.currentTimeMillis() - j));
            }
        }
        return false;
    }
}
