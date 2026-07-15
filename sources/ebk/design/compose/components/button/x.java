package ebk.design.compose.components.button;

import androidx.compose.material3.y;
import androidx.compose.runtime.Composer;
import io.ktor.http.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;
    public static final x Critical;
    public static final x Ghost;
    public static final x GhostCritical;
    public static final x Primary;
    public static final x Secondary;

    private static final /* synthetic */ x[] $values() {
        return new x[]{Primary, Secondary, Critical, Ghost, GhostCritical};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Primary = new u("Primary", 0, defaultConstructorMarker);
        Secondary = new v("Secondary", 1, defaultConstructorMarker);
        Critical = new r("Critical", 2, defaultConstructorMarker);
        Ghost = new s("Ghost", 3, defaultConstructorMarker);
        GhostCritical = new t("GhostCritical", 4, defaultConstructorMarker);
        x[] xVarArr$values = $values();
        $VALUES = xVarArr$values;
        $ENTRIES = g0.d(xVarArr$values);
    }

    public /* synthetic */ x(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }

    public abstract y colors$kds_android_compose(boolean z, Composer composer, int i);

    public final boolean shouldUseCriticalRipple$kds_android_compose() {
        int i = w.a[ordinal()];
        return i == 1 || i == 2;
    }

    private x(String str, int i) {
    }
}
