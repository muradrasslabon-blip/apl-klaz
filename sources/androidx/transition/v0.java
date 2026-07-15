package androidx.transition;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.e3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {
    public static final w0 a;
    public static final e3 b;
    public static final e3 c;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new x0();
        } else {
            a = new w0();
        }
        b = new e3("translationAlpha", 9, Float.class);
        c = new e3("clipBounds", 10, Rect.class);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.m(view, i, i2, i3, i4);
    }

    public static void b(View view, float f) {
        a.j(view, f);
    }

    public static void c(int i, View view) {
        a.n(i, view);
    }
}
