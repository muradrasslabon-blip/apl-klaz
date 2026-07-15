package com.caverock.androidsvg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements h {
    public final boolean a;
    public final String b;

    public n(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    @Override // com.caverock.androidsvg.h
    public final boolean a(o1 o1Var) {
        int i;
        boolean z = this.a;
        String strN = this.b;
        if (z && strN == null) {
            strN = o1Var.n();
        }
        m1 m1Var = o1Var.b;
        if (m1Var != null) {
            Iterator it = m1Var.e().iterator();
            i = 0;
            while (it.hasNext()) {
                o1 o1Var2 = (o1) ((q1) it.next());
                if (strN == null || o1Var2.n().equals(strN)) {
                    i++;
                }
            }
        } else {
            i = 1;
        }
        return i == 1;
    }

    public final String toString() {
        return this.a ? androidx.appcompat.app.s.s("only-of-type <", this.b, ">") : "only-child";
    }
}
