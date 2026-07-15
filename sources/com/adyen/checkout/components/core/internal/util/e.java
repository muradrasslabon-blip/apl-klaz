package com.adyen.checkout.components.core.internal.util;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final Pattern a;
    public static final Pattern b;

    static {
        Pattern.compile("^(([a-z0-9!#$%&'*+\\-/=?^_`{|}~]+(\\.[a-z0-9!#$%&'*+\\-/=?^_`{|}~]+)*)|(\".+\"))@((\\[((25[0-5]|(2[0-4]|1\\d|[1-9]|)\\d)\\.?\\b){4}])|((?!-)[a-z0-9-]{1,63}(?<!-)(\\.[a-z0-9-]{1,63}(?<!-))*\\.[a-z]{2,}))$", 2);
        Pattern.compile("^\\D*(\\d\\D*){9,14}$");
        a = Pattern.compile("test_([a-zA-Z0-9]){32}");
        b = Pattern.compile("live_([a-zA-Z0-9]){32}");
    }
}
