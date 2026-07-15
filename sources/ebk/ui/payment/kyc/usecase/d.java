package ebk.ui.payment.kyc.usecase;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d URI_CONVERSION_FAILED = new d("URI_CONVERSION_FAILED", 0);
    public static final d FILE_NOT_FOUND = new d("FILE_NOT_FOUND", 1);
    public static final d FILE_NOT_READABLE = new d("FILE_NOT_READABLE", 2);
    public static final d INVALID_FILE_TYPE = new d("INVALID_FILE_TYPE", 3);
    public static final d FILE_TOO_LARGE = new d("FILE_TOO_LARGE", 4);
    public static final d NETWORK_ERROR = new d("NETWORK_ERROR", 5);
    public static final d UPLOAD_TOKEN_FAILED = new d("UPLOAD_TOKEN_FAILED", 6);
    public static final d SERVER_REJECTED = new d("SERVER_REJECTED", 7);
    public static final d UNKNOWN = new d("UNKNOWN", 8);

    private static final /* synthetic */ d[] $values() {
        return new d[]{URI_CONVERSION_FAILED, FILE_NOT_FOUND, FILE_NOT_READABLE, INVALID_FILE_TYPE, FILE_TOO_LARGE, NETWORK_ERROR, UPLOAD_TOKEN_FAILED, SERVER_REJECTED, UNKNOWN};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
