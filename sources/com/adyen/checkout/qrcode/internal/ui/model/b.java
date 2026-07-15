package com.adyen.checkout.qrcode.internal.ui.model;

import java.util.Iterator;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static c a(String str) {
        Object next;
        Iterator<E> it = c.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (n.d(((c) next).paymentMethodType, str)) {
                break;
            }
        }
        c cVar = (c) next;
        return cVar == null ? c.DEFAULT : cVar;
    }
}
