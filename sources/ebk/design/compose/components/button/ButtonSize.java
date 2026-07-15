package ebk.design.compose.components.button;

import androidx.compose.runtime.Composer;
import io.ktor.http.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ButtonSize {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ButtonSize[] $VALUES;
    public static final ButtonSize Big;
    public static final ButtonSize Large;
    public static final ButtonSize Small;
    public static final ButtonSize Tiny;

    private static final /* synthetic */ ButtonSize[] $values() {
        return new ButtonSize[]{Tiny, Small, Big, Large};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Tiny = new d("Tiny", 0, defaultConstructorMarker);
        Small = new c("Small", 1, defaultConstructorMarker);
        Big = new a("Big", 2, defaultConstructorMarker);
        Large = new b("Large", 3, defaultConstructorMarker);
        ButtonSize[] buttonSizeArr$values = $values();
        $VALUES = buttonSizeArr$values;
        $ENTRIES = g0.d(buttonSizeArr$values);
    }

    public /* synthetic */ ButtonSize(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ButtonSize valueOf(String str) {
        return (ButtonSize) Enum.valueOf(ButtonSize.class, str);
    }

    public static ButtonSize[] values() {
        return (ButtonSize[]) $VALUES.clone();
    }

    public abstract float getHeight(Composer composer, int i);

    private ButtonSize(String str, int i) {
    }
}
