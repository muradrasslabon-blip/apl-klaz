package ebk.ui.category.category_bottom_sheet.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements h {
    public final String a;

    public e(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.a.equals(((e) obj).a);
    }

    @Override // ebk.ui.category.category_bottom_sheet.state.h
    public final String getKey() {
        return "selectable_entries_button";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("SelectableFiltersButton(title=", this.a, ")");
    }
}
