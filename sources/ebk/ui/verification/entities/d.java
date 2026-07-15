package ebk.ui.verification.entities;

import com.amazon.device.ads.DtbDeviceDataRetriever;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private final String backendAction;
    private final String rawValue;
    public static final d UNKNOWN = new d("UNKNOWN", 0, DtbDeviceDataRetriever.ORIENTATION_UNKNOWN, "UNKNOWN");
    public static final d USER_SETTINGS = new d("USER_SETTINGS", 1, "user_settings", "SETTINGS_PAGE");
    public static final d USER_REGISTRATION = new d("USER_REGISTRATION", 2, "user_registration", "REGISTRATION");
    public static final d POST_AD = new d("POST_AD", 3, "restricted_category_post_listing", "POST_AD");
    public static final d SEND_MESSAGE = new d("SEND_MESSAGE", 4, "restricted_category_message_send", "POST_MESSAGE");

    private static final /* synthetic */ d[] $values() {
        return new d[]{UNKNOWN, USER_SETTINGS, USER_REGISTRATION, POST_AD, SEND_MESSAGE};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = g0.d(dVarArr$values);
    }

    private d(String str, int i, String str2, String str3) {
        this.rawValue = str2;
        this.backendAction = str3;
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

    public final String getBackendAction() {
        return this.backendAction;
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
