package org.prebid.mobile.http;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpErrorCode {
    private static final /* synthetic */ HttpErrorCode[] $VALUES;
    public static final HttpErrorCode CONNECTION_FAILURE;
    public static final HttpErrorCode HTTP_PROTOCOL_ERROR;
    public static final HttpErrorCode NO_HTTP_RESPONSE;
    public static final HttpErrorCode TRANSPORT_ERROR;
    public static final HttpErrorCode UNKNOWN_ERROR;
    public static final HttpErrorCode URI_SYNTAX_ERROR;

    static {
        HttpErrorCode httpErrorCode = new HttpErrorCode("CONNECTION_FAILURE", 0);
        CONNECTION_FAILURE = httpErrorCode;
        HttpErrorCode httpErrorCode2 = new HttpErrorCode("URI_SYNTAX_ERROR", 1);
        URI_SYNTAX_ERROR = httpErrorCode2;
        HttpErrorCode httpErrorCode3 = new HttpErrorCode("NO_HTTP_RESPONSE", 2);
        NO_HTTP_RESPONSE = httpErrorCode3;
        HttpErrorCode httpErrorCode4 = new HttpErrorCode("HTTP_PROTOCOL_ERROR", 3);
        HTTP_PROTOCOL_ERROR = httpErrorCode4;
        HttpErrorCode httpErrorCode5 = new HttpErrorCode("TRANSPORT_ERROR", 4);
        TRANSPORT_ERROR = httpErrorCode5;
        HttpErrorCode httpErrorCode6 = new HttpErrorCode("UNKNOWN_ERROR", 5);
        UNKNOWN_ERROR = httpErrorCode6;
        $VALUES = new HttpErrorCode[]{httpErrorCode, httpErrorCode2, httpErrorCode3, httpErrorCode4, httpErrorCode5, httpErrorCode6};
    }

    public static HttpErrorCode valueOf(String str) {
        return (HttpErrorCode) Enum.valueOf(HttpErrorCode.class, str);
    }

    public static HttpErrorCode[] values() {
        return (HttpErrorCode[]) $VALUES.clone();
    }
}
