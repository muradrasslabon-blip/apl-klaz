package org.prebid.mobile;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ResultCode {
    private static final /* synthetic */ ResultCode[] $VALUES;
    public static final ResultCode INVALID_ACCOUNT_ID;
    public static final ResultCode INVALID_AD_OBJECT;
    public static final ResultCode INVALID_CONFIG_ID;
    public static final ResultCode INVALID_CONTEXT;
    public static final ResultCode INVALID_HOST_URL;
    public static final ResultCode INVALID_NATIVE_REQUEST;
    public static final ResultCode INVALID_PREBID_REQUEST_OBJECT;
    public static final ResultCode INVALID_SIZE;
    public static final ResultCode NETWORK_ERROR;
    public static final ResultCode NO_BIDS;
    public static final ResultCode PREBID_SERVER_ERROR;
    public static final ResultCode SUCCESS;
    public static final ResultCode TIMEOUT;

    static {
        ResultCode resultCode = new ResultCode("SUCCESS", 0);
        SUCCESS = resultCode;
        ResultCode resultCode2 = new ResultCode("INVALID_ACCOUNT_ID", 1);
        INVALID_ACCOUNT_ID = resultCode2;
        ResultCode resultCode3 = new ResultCode("INVALID_CONFIG_ID", 2);
        INVALID_CONFIG_ID = resultCode3;
        ResultCode resultCode4 = new ResultCode("INVALID_HOST_URL", 3);
        INVALID_HOST_URL = resultCode4;
        ResultCode resultCode5 = new ResultCode("INVALID_SIZE", 4);
        INVALID_SIZE = resultCode5;
        ResultCode resultCode6 = new ResultCode("INVALID_CONTEXT", 5);
        INVALID_CONTEXT = resultCode6;
        ResultCode resultCode7 = new ResultCode("INVALID_AD_OBJECT", 6);
        INVALID_AD_OBJECT = resultCode7;
        ResultCode resultCode8 = new ResultCode("NETWORK_ERROR", 7);
        NETWORK_ERROR = resultCode8;
        ResultCode resultCode9 = new ResultCode("TIMEOUT", 8);
        TIMEOUT = resultCode9;
        ResultCode resultCode10 = new ResultCode("NO_BIDS", 9);
        NO_BIDS = resultCode10;
        ResultCode resultCode11 = new ResultCode("PREBID_SERVER_ERROR", 10);
        PREBID_SERVER_ERROR = resultCode11;
        ResultCode resultCode12 = new ResultCode("INVALID_NATIVE_REQUEST", 11);
        INVALID_NATIVE_REQUEST = resultCode12;
        ResultCode resultCode13 = new ResultCode("INVALID_PREBID_REQUEST_OBJECT", 12);
        INVALID_PREBID_REQUEST_OBJECT = resultCode13;
        $VALUES = new ResultCode[]{resultCode, resultCode2, resultCode3, resultCode4, resultCode5, resultCode6, resultCode7, resultCode8, resultCode9, resultCode10, resultCode11, resultCode12, resultCode13};
    }

    public static ResultCode valueOf(String str) {
        return (ResultCode) Enum.valueOf(ResultCode.class, str);
    }

    public static ResultCode[] values() {
        return (ResultCode[]) $VALUES.clone();
    }
}
