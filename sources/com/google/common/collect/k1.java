package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k1 extends o1 {
    public a a = a.NOT_READY;
    public Object b;
    public final Iterator c;
    public final /* synthetic */ l1 d;

    public k1(l1 l1Var) {
        this.d = l1Var;
        this.c = l1Var.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        a aVar = this.a;
        a aVar2 = a.FAILED;
        if (aVar == aVar2) {
            com.google.gson.internal.b.r();
            return false;
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.a = aVar2;
            while (true) {
                Iterator it = this.c;
                if (!it.hasNext()) {
                    this.a = a.DONE;
                    next = null;
                    break;
                }
                next = it.next();
                if (this.d.b.contains(next)) {
                    break;
                }
            }
            this.b = next;
            if (this.a != a.DONE) {
                this.a = a.READY;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.q0.a();
            return null;
        }
        this.a = a.NOT_READY;
        Object obj = this.b;
        this.b = null;
        return obj;
    }
}
