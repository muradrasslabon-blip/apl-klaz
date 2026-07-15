package ebk.design.android.custom_views.rich_editor;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RichStyleStatus {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ RichStyleStatus[] $VALUES;
    public static final RichStyleStatus ACTIVE = new RichStyleStatus("ACTIVE", 0);
    public static final RichStyleStatus INACTIVE = new RichStyleStatus("INACTIVE", 1);
    public static final RichStyleStatus DISABLED = new RichStyleStatus("DISABLED", 2);

    private static final /* synthetic */ RichStyleStatus[] $values() {
        return new RichStyleStatus[]{ACTIVE, INACTIVE, DISABLED};
    }

    static {
        RichStyleStatus[] richStyleStatusArr$values = $values();
        $VALUES = richStyleStatusArr$values;
        $ENTRIES = g0.d(richStyleStatusArr$values);
    }

    private RichStyleStatus(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static RichStyleStatus valueOf(String str) {
        return (RichStyleStatus) Enum.valueOf(RichStyleStatus.class, str);
    }

    public static RichStyleStatus[] values() {
        return (RichStyleStatus[]) $VALUES.clone();
    }
}
