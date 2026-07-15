package ebk.data.entities.models.messagebox;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 NO_TYPE = new z0("NO_TYPE", 0);
    public static final z0 MESSAGE = new z0(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 1);
    public static final z0 INFO = new z0("INFO", 2);
    public static final z0 SYSTEM_MESSAGE = new z0("SYSTEM_MESSAGE", 3);
    public static final z0 SYSTEM = new z0("SYSTEM", 4);
    public static final z0 PAYMENT_AND_SHIPPING_MESSAGE = new z0("PAYMENT_AND_SHIPPING_MESSAGE", 5);
    public static final z0 INTERACTION_RATING = new z0("INTERACTION_RATING", 6);

    private static final /* synthetic */ z0[] $values() {
        return new z0[]{NO_TYPE, MESSAGE, INFO, SYSTEM_MESSAGE, SYSTEM, PAYMENT_AND_SHIPPING_MESSAGE, INTERACTION_RATING};
    }

    static {
        z0[] z0VarArr$values = $values();
        $VALUES = z0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(z0VarArr$values);
    }

    private z0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}
