package com.microsoft.clarity.helpers;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final com.microsoft.clarity.models.viewhierarchy.b a;
    public final boolean b;
    public final ArrayList c;
    public final int d;

    public b(com.microsoft.clarity.models.viewhierarchy.b bVar, int i, boolean z) {
        bVar.getClass();
        this.a = bVar;
        this.b = z;
        this.c = new ArrayList();
        this.d = bVar.g * bVar.f;
        a(bVar.a, i, bVar.b);
    }

    public final void a(int i, int i2, String str) {
        str.getClass();
        ArrayList arrayList = this.c;
        if (i == -1) {
            arrayList.add(0, "/" + str + '[' + i2 + ']');
            return;
        }
        arrayList.add(0, "/" + str + '#' + i + '[' + i2 + ']');
    }
}
