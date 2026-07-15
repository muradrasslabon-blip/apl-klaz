package com.kameleoon.targeting.condition;

import java.util.Calendar;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends i {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(JSONObject jSONObject, Comparable comparable, int i) {
        super(jSONObject, comparable);
        this.f = i;
    }

    @Override // com.kameleoon.targeting.condition.q
    public final boolean a(Object obj) {
        int i = this.f;
        int i2 = 0;
        Comparable comparable = this.d;
        switch (i) {
            case 0:
                if ((obj != null && !(obj instanceof com.kameleoon.data.p)) || ((Integer) comparable).intValue() == Integer.MIN_VALUE) {
                    return false;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                long timeInMillis = calendar.getTimeInMillis();
                Iterator it = ((com.kameleoon.data.p) obj).a.iterator();
                while (it.hasNext() && ((com.kameleoon.data.o) it.next()).a >= timeInMillis) {
                    i2++;
                }
                return c(Integer.valueOf(i2));
            default:
                if ((obj == null || (obj instanceof com.kameleoon.data.p)) && ((Integer) comparable).intValue() != Integer.MIN_VALUE) {
                    return c(Integer.valueOf(((com.kameleoon.data.p) obj).a.size()));
                }
                return false;
        }
    }
}
