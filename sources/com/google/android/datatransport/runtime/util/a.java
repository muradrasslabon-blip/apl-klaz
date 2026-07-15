package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import androidx.appcompat.app.s;
import com.google.android.datatransport.d;
import com.google.firebase.datatransport.c;
import com.google.gson.internal.b;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(d.DEFAULT, 0);
        map.put(d.VERY_LOW, 1);
        map.put(d.HIGHEST, 2);
        for (d dVar : map.keySet()) {
            a.append(((Integer) b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        c.b(dVar, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static d b(int i) {
        d dVar = (d) a.get(i);
        if (dVar != null) {
            return dVar;
        }
        b.n(s.l(i, "Unknown Priority for value "));
        return null;
    }
}
