package androidx.compose.foundation.text.contextmenu.data;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c b = new c(g0.a);
    public final List a;

    public c(List list) {
        this.a = list;
    }

    public final String toString() {
        return s.k(')', "TextContextMenuData(components=", androidx.compose.ui.util.a.b(this.a, "\n\t", null, 56));
    }
}
