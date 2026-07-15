package com.braze.events.internal.dispatchmanager;

import androidx.appcompat.app.s;
import com.braze.models.q;
import com.braze.requests.o;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final a e = new a();
    public final b a;
    public final List b;
    public final q c;
    public final o d;

    public c(b bVar, List list, q qVar, com.braze.requests.b bVar2, int i) {
        list = (i & 2) != 0 ? g0.a : list;
        qVar = (i & 4) != 0 ? null : qVar;
        bVar2 = (i & 8) != 0 ? null : bVar2;
        bVar.getClass();
        list.getClass();
        this.a = bVar;
        this.b = list;
        this.c = qVar;
        this.d = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && n.d(this.b, cVar.b) && n.d(this.c, cVar.c) && n.d(this.d, cVar.d);
    }

    public final int hashCode() {
        int iD = s.d(this.a.hashCode() * 31, 31, this.b);
        q qVar = this.c;
        int iHashCode = (iD + (qVar == null ? 0 : qVar.a.hashCode())) * 31;
        o oVar = this.d;
        return iHashCode + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "DispatchCommandEvent(commandType=" + this.a + ", brazeEvents=" + this.b + ", sessionId=" + this.c + ", brazeRequest=" + this.d + ")";
    }
}
