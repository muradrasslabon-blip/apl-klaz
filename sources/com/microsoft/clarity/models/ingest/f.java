package com.microsoft.clarity.models.ingest;

import java.util.ArrayList;
import kotlin.collections.e0;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final ArrayList a;

    public f() {
        this.a = new ArrayList();
    }

    public void a(ebk.core.tracking.b bVar, boolean z) {
        ArrayList arrayList = this.a;
        if (!z) {
            arrayList.add(bVar);
        } else if (com.microsoft.clarity.models.display.common.b.J(bVar.b)) {
            arrayList.add(bVar);
        }
    }

    public void b(String str, String str2, boolean z) {
        str.getClass();
        a(new ebk.core.tracking.b(str, str2, ":"), z);
    }

    public String c() {
        return x.U(e0.S(this.a, ";", null, null, null, 62), ";");
    }

    public f(ArrayList arrayList) {
        this.a = arrayList;
    }
}
