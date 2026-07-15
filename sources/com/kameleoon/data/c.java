package com.kameleoon.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final Collection a;

    public c(List list) {
        if (list.isEmpty()) {
            this.a = list;
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        Collection collection = ((c) obj).a;
        Collection collection2 = this.a;
        return collection2 != null ? collection2.equals(collection) : collection == null;
    }

    public final int hashCode() {
        Collection collection = this.a;
        return 59 + (collection == null ? 43 : collection.hashCode());
    }

    public final String toString() {
        return "CBScores.VarGroup(ids=" + this.a + ")";
    }
}
