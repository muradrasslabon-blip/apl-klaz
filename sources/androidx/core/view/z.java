package androidx.core.view;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final PointerIcon a;

    public z(PointerIcon pointerIcon) {
        this.a = pointerIcon;
    }

    public static z b(Context context, int i) {
        return new z(PointerIcon.getSystemIcon(context, i));
    }

    public Object a() {
        return this.a;
    }
}
