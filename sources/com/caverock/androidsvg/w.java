package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static final w c = new w(u.none, null);
    public static final w d = new w(u.xMidYMid, v.meet);
    public final u a;
    public final v b;

    public w(u uVar, v vVar) {
        this.a = uVar;
        this.b = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && this.b == wVar.b;
    }

    public final String toString() {
        return this.a + " " + this.b;
    }
}
