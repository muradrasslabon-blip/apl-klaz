package org.prebid.mobile.addendum;

import org.prebid.mobile.PrebidMobile;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class PbFindSizeErrorFactory {
    public static final PbFindSizeError a;
    public static final PbFindSizeError b;
    public static final PbFindSizeError c;
    public static final PbFindSizeError d;
    public static final PbFindSizeError e;

    static {
        PrebidMobile.LogLevel logLevel = PrebidMobile.LogLevel.WARN;
        logLevel.a();
        a = new PbFindSizeError(210, "The view doesn't include WebView", logLevel.a());
        b = new PbFindSizeError(230, "The WebView doesn't have HTML", PrebidMobile.LogLevel.ERROR.a());
        c = new PbFindSizeError(240, "The HTML does not appear to be a Prebid Universal Creative, as it does not contain an hb_size snippet.", PrebidMobile.LogLevel.DEBUG.a());
        d = new PbFindSizeError(250, "The size object doesn't contain a value", logLevel.a());
        e = new PbFindSizeError(260, "The size value has a wrong format", logLevel.a());
    }
}
