package org.prebid.mobile.api.data;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class FetchDemandResult {
    private static final /* synthetic */ FetchDemandResult[] $VALUES;
    public static final FetchDemandResult INVALID_ACCOUNT_ID;
    public static final FetchDemandResult INVALID_AD_OBJECT;
    public static final FetchDemandResult INVALID_CONFIG_ID;
    public static final FetchDemandResult INVALID_CONTEXT;
    public static final FetchDemandResult INVALID_HOST_URL;
    public static final FetchDemandResult INVALID_SIZE;
    public static final FetchDemandResult NETWORK_ERROR;
    public static final FetchDemandResult NO_BIDS;
    public static final String NO_BIDS_MESSAGE = "Failed to parse bids. No winning bids were found.";
    public static final FetchDemandResult SERVER_ERROR;
    public static final FetchDemandResult SUCCESS;
    public static final FetchDemandResult TIMEOUT;

    static {
        FetchDemandResult fetchDemandResult = new FetchDemandResult("SUCCESS", 0);
        SUCCESS = fetchDemandResult;
        FetchDemandResult fetchDemandResult2 = new FetchDemandResult("INVALID_ACCOUNT_ID", 1);
        INVALID_ACCOUNT_ID = fetchDemandResult2;
        FetchDemandResult fetchDemandResult3 = new FetchDemandResult("INVALID_CONFIG_ID", 2);
        INVALID_CONFIG_ID = fetchDemandResult3;
        FetchDemandResult fetchDemandResult4 = new FetchDemandResult("INVALID_SIZE", 3);
        INVALID_SIZE = fetchDemandResult4;
        FetchDemandResult fetchDemandResult5 = new FetchDemandResult("INVALID_CONTEXT", 4);
        INVALID_CONTEXT = fetchDemandResult5;
        FetchDemandResult fetchDemandResult6 = new FetchDemandResult("INVALID_AD_OBJECT", 5);
        INVALID_AD_OBJECT = fetchDemandResult6;
        FetchDemandResult fetchDemandResult7 = new FetchDemandResult("INVALID_HOST_URL", 6);
        INVALID_HOST_URL = fetchDemandResult7;
        FetchDemandResult fetchDemandResult8 = new FetchDemandResult("NETWORK_ERROR", 7);
        NETWORK_ERROR = fetchDemandResult8;
        FetchDemandResult fetchDemandResult9 = new FetchDemandResult("TIMEOUT", 8);
        TIMEOUT = fetchDemandResult9;
        FetchDemandResult fetchDemandResult10 = new FetchDemandResult("NO_BIDS", 9);
        NO_BIDS = fetchDemandResult10;
        FetchDemandResult fetchDemandResult11 = new FetchDemandResult("SERVER_ERROR", 10);
        SERVER_ERROR = fetchDemandResult11;
        $VALUES = new FetchDemandResult[]{fetchDemandResult, fetchDemandResult2, fetchDemandResult3, fetchDemandResult4, fetchDemandResult5, fetchDemandResult6, fetchDemandResult7, fetchDemandResult8, fetchDemandResult9, fetchDemandResult10, fetchDemandResult11};
    }

    public static FetchDemandResult valueOf(String str) {
        return (FetchDemandResult) Enum.valueOf(FetchDemandResult.class, str);
    }

    public static FetchDemandResult[] values() {
        return (FetchDemandResult[]) $VALUES.clone();
    }
}
