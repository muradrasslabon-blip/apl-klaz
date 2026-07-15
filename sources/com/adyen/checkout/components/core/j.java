package com.adyen.checkout.components.core;

import com.adyen.checkout.core.exception.CheckoutException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static k a(String str) {
        k.Companion.getClass();
        if (!b(str)) {
            throw new CheckoutException(androidx.appcompat.app.s.s("Currency ", str, " not supported"), null);
        }
        k kVar = (k) k.CURRENCIES_HASHMAP.get(str);
        if (kVar != null) {
            return kVar;
        }
        throw new CheckoutException("Currency not found.", null);
    }

    public static boolean b(String str) {
        return str != null && str.length() > 0 && k.CURRENCIES_HASHMAP.containsKey(str);
    }
}
