package com.microsoft.clarity.fontbox;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public int a;
    public HashMap b;
    public Set c;

    public final synchronized com.microsoft.clarity.fontbox.tables.e a(String str) {
        com.microsoft.clarity.fontbox.tables.e eVar;
        eVar = (com.microsoft.clarity.fontbox.tables.e) this.b.get(str);
        if (eVar != null && !eVar.e) {
            eVar.a(this);
        }
        return eVar;
    }
}
