package ebk.design.compose.components.checkbox.internal;

import androidx.compose.runtime.Composer;
import io.ktor.http.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final b Companion;
    public static final i Indeterminate;
    public static final i IndeterminateDisabled;
    public static final i Selected;
    public static final i SelectedDisabled;
    public static final i Unselected;
    public static final i UnselectedDisabled;

    private static final /* synthetic */ i[] $values() {
        return new i[]{Unselected, Selected, UnselectedDisabled, SelectedDisabled, Indeterminate, IndeterminateDisabled};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Unselected = new g("Unselected", 0, defaultConstructorMarker);
        Selected = new e("Selected", 1, defaultConstructorMarker);
        UnselectedDisabled = new h("UnselectedDisabled", 2, defaultConstructorMarker);
        SelectedDisabled = new f("SelectedDisabled", 3, defaultConstructorMarker);
        Indeterminate = new c("Indeterminate", 4, defaultConstructorMarker);
        IndeterminateDisabled = new d("IndeterminateDisabled", 5, defaultConstructorMarker);
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = g0.d(iVarArr$values);
        Companion = new b();
    }

    public /* synthetic */ i(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public abstract long getBackgroundColor(Composer composer, int i);

    public abstract long getBorderColor(Composer composer, int i);

    public abstract long getCheckmarkColor(Composer composer, int i);

    public abstract float getOpacity(Composer composer, int i);

    public abstract long getTextColor(Composer composer, int i);

    private i(String str, int i) {
    }
}
