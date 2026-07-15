package org.prebid.mobile.api.data;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class InitializationStatus {
    private static final /* synthetic */ InitializationStatus[] $VALUES;
    public static final InitializationStatus FAILED;
    public static final InitializationStatus SERVER_STATUS_WARNING;
    public static final InitializationStatus SUCCEEDED;
    private String description;

    static {
        InitializationStatus initializationStatus = new InitializationStatus("SUCCEEDED", 0);
        SUCCEEDED = initializationStatus;
        InitializationStatus initializationStatus2 = new InitializationStatus("SERVER_STATUS_WARNING", 1);
        SERVER_STATUS_WARNING = initializationStatus2;
        InitializationStatus initializationStatus3 = new InitializationStatus("FAILED", 2);
        FAILED = initializationStatus3;
        $VALUES = new InitializationStatus[]{initializationStatus, initializationStatus2, initializationStatus3};
    }

    public static InitializationStatus valueOf(String str) {
        return (InitializationStatus) Enum.valueOf(InitializationStatus.class, str);
    }

    public static InitializationStatus[] values() {
        return (InitializationStatus[]) $VALUES.clone();
    }

    public final void a(String str) {
        this.description = str;
    }
}
