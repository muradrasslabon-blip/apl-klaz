package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class w0 extends e0 {
    public static boolean u = true;
    public static boolean v = true;
    public static boolean w = true;
    public static boolean x = true;
    public static boolean y = true;

    public void l(View view, Matrix matrix) {
        if (u) {
            try {
                a.f(view, matrix);
            } catch (NoSuchMethodError unused) {
                u = false;
            }
        }
    }

    public void m(View view, int i, int i2, int i3, int i4) {
        if (x) {
            try {
                a.g(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                x = false;
            }
        }
    }

    public void n(int i, View view) {
        if (Build.VERSION.SDK_INT != 28) {
            if (y) {
                try {
                    a.i(i, view);
                    return;
                } catch (NoSuchMethodError unused) {
                    y = false;
                    return;
                }
            }
            return;
        }
        if (!e0.t) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                e0.s = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            e0.t = true;
        }
        Field field = e0.s;
        if (field != null) {
            try {
                e0.s.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void o(View view, Matrix matrix) {
        if (v) {
            try {
                a.k(view, matrix);
            } catch (NoSuchMethodError unused) {
                v = false;
            }
        }
    }

    public void p(View view, Matrix matrix) {
        if (w) {
            try {
                a.l(view, matrix);
            } catch (NoSuchMethodError unused) {
                w = false;
            }
        }
    }
}
