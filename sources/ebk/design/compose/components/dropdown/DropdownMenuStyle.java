package ebk.design.compose.components.dropdown;

import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class DropdownMenuStyle {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ DropdownMenuStyle[] $VALUES;
    public static final DropdownMenuStyle Popover = new DropdownMenuStyle("Popover", 0);
    public static final DropdownMenuStyle BottomSheet = new DropdownMenuStyle("BottomSheet", 1);

    private static final /* synthetic */ DropdownMenuStyle[] $values() {
        return new DropdownMenuStyle[]{Popover, BottomSheet};
    }

    static {
        DropdownMenuStyle[] dropdownMenuStyleArr$values = $values();
        $VALUES = dropdownMenuStyleArr$values;
        $ENTRIES = g0.d(dropdownMenuStyleArr$values);
    }

    private DropdownMenuStyle(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static DropdownMenuStyle valueOf(String str) {
        return (DropdownMenuStyle) Enum.valueOf(DropdownMenuStyle.class, str);
    }

    public static DropdownMenuStyle[] values() {
        return (DropdownMenuStyle[]) $VALUES.clone();
    }
}
