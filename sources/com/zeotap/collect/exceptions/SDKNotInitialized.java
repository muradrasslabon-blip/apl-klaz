package com.zeotap.collect.exceptions;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class SDKNotInitialized extends RuntimeException {
    public SDKNotInitialized() {
        super(getMessage("Please call the initialize method of SDK Manager"));
    }

    private static String getMessage(String str) {
        return s.r("SDK is not initialized : ", str);
    }

    public SDKNotInitialized(String str) {
        super(getMessage(str));
    }
}
