package ebk.ui.post_ad.entities;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f PENDING = new f("PENDING", 0);
    public static final f UPLOADING = new f("UPLOADING", 1);
    public static final f UPLOADED = new f("UPLOADED", 2);
    public static final f FAILED = new f("FAILED", 3);

    private static final /* synthetic */ f[] $values() {
        return new f[]{PENDING, UPLOADING, UPLOADED, FAILED};
    }

    static {
        f[] fVarArr$values = $values();
        $VALUES = fVarArr$values;
        $ENTRIES = g0.d(fVarArr$values);
    }

    private f(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
