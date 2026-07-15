package com.adyen.checkout.card.internal.util;

import com.adyen.checkout.core.Environment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.w;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final ArrayList b;
    public final Environment a;

    static {
        List listH = w.h(com.adyen.checkout.core.e.CARTEBANCAIRE, com.adyen.checkout.core.e.BCMC, com.adyen.checkout.core.e.DANKORT);
        ArrayList arrayList = new ArrayList(x.o(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.adyen.checkout.core.e) it.next()).a());
        }
        b = arrayList;
    }

    public f(Environment environment) {
        environment.getClass();
        this.a = environment;
    }
}
