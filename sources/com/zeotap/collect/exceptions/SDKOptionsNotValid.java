package com.zeotap.collect.exceptions;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class SDKOptionsNotValid extends RuntimeException {
    public SDKOptionsNotValid() {
        super(getMessage("Please provide valid SDK Options"));
    }

    private static String getMessage(String str) {
        return s.r("SDK options invalid : ", str);
    }

    public SDKOptionsNotValid(String str) {
        super(getMessage(str));
    }
}
