package ebk.data.entities.models.biz_subscription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u CONSUMER_GOODS = new u("CONSUMER_GOODS", 0);
    public static final u SERVICES = new u("SERVICES", 1);
    public static final u JOBS = new u("JOBS", 2);
    public static final u MOTORS = new u("MOTORS", 3);
    public static final u VEHICLE_PARTS = new u("VEHICLE_PARTS", 4);

    private static final /* synthetic */ u[] $values() {
        return new u[]{CONSUMER_GOODS, SERVICES, JOBS, MOTORS, VEHICLE_PARTS};
    }

    static {
        u[] uVarArr$values = $values();
        $VALUES = uVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(uVarArr$values);
    }

    private u(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
