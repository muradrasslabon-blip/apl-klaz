package com.caverock.androidsvg;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public final f a;
    public final String b;
    public ArrayList c = null;
    public ArrayList d = null;

    public q(f fVar, String str) {
        this.a = null;
        this.b = null;
        this.a = fVar == null ? f.DESCENDANT : fVar;
        this.b = str;
    }

    public final void a(String str, d dVar, String str2) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(new c(str, dVar, str2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        f fVar = f.CHILD;
        f fVar2 = this.a;
        if (fVar2 == fVar) {
            sb.append("> ");
        } else if (fVar2 == f.FOLLOWS) {
            sb.append("+ ");
        }
        String str = this.b;
        if (str == null) {
            str = "*";
        }
        sb.append(str);
        ArrayList<c> arrayList = this.c;
        if (arrayList != null) {
            for (c cVar : arrayList) {
                sb.append('[');
                String str2 = cVar.a;
                String str3 = cVar.c;
                sb.append(str2);
                int i = b.a[cVar.b.ordinal()];
                if (i == 1) {
                    sb.append('=');
                    sb.append(str3);
                } else if (i == 2) {
                    sb.append("~=");
                    sb.append(str3);
                } else if (i == 3) {
                    sb.append("|=");
                    sb.append(str3);
                }
                sb.append(']');
            }
        }
        ArrayList<h> arrayList2 = this.d;
        if (arrayList2 != null) {
            for (h hVar : arrayList2) {
                sb.append(':');
                sb.append(hVar);
            }
        }
        return sb.toString();
    }
}
