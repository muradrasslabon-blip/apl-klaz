package ebk.ui.developer_options.shortcuts.dialogs;

import ebk.ui.ces.CESDialogInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements g {
    public final CESDialogInitData a;

    public e(CESDialogInitData cESDialogInitData) {
        this.a = cESDialogInitData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.a.equals(((e) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowCESDialog(initData=" + this.a + ")";
    }
}
