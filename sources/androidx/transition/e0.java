package androidx.transition;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.braze.l1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {
    public static final int[] a = {R.attr.interpolator, R.attr.duration, R.attr.startDelay, R.attr.matchOrder};
    public static final int[] b = {R.attr.resizeClip};
    public static final int[] c = {R.attr.transitionVisibilityMode};
    public static final int[] d = {R.attr.fadingMode};
    public static final int[] e = {R.attr.reparent, R.attr.reparentWithOverlay};
    public static final int[] f = {R.attr.slideEdge};
    public static final int[] g = {R.attr.transitionOrdering};
    public static final int[] h = {R.attr.minimumHorizontalAngle, R.attr.minimumVerticalAngle, R.attr.maximumAngle};
    public static final int[] i = {R.attr.patternPathData};
    public static final String[] j = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};
    public static Method k = null;
    public static Method l = null;
    public static boolean m = false;
    public static boolean n = true;
    public static boolean o = true;
    public static Method p = null;
    public static boolean q = false;
    public static boolean r = true;
    public static Field s;
    public static boolean t;

    public static void a(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(imageView, matrix);
            return;
        }
        if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
                return;
            }
            return;
        }
        if (n) {
            try {
                a.a(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                n = false;
            }
        }
    }

    public static ObjectAnimator b(View view, t0 t0Var, int i2, int i3, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, Visibility visibility) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) t0Var.b.getTag(com.ebay.kleinanzeigen.R.id.transition_position)) != null) {
            f2 = (r2[0] - i2) + translationX;
            f3 = (r2[1] - i3) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        u0 u0Var = new u0(view, t0Var.b, translationX, translationY);
        visibility.a(u0Var);
        objectAnimatorOfPropertyValuesHolder.addListener(u0Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static void c(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                a.c(canvas);
                return;
            } else {
                a.b(canvas);
                return;
            }
        }
        if (i2 == 28) {
            l1.a("This method doesn't work on Pie!");
            return;
        }
        if (!m) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                k = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                l = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            m = true;
        }
        if (z) {
            try {
                Method method2 = k;
                if (method2 != null) {
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e2) {
                retrofit2.q0.f(e2.getCause());
                return;
            }
        }
        if (z || (method = l) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static int h(t0 t0Var, int i2) {
        int[] iArr;
        if (t0Var == null || (iArr = (int[]) t0Var.a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i2];
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.j(viewGroup, z);
        } else if (o) {
            try {
                a.j(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                o = false;
            }
        }
    }

    public float d(View view, ViewGroup viewGroup) {
        return view.getTranslationX();
    }

    public float e(View view, ViewGroup viewGroup) {
        return view.getTranslationY();
    }

    public abstract long f(ViewGroup viewGroup, Transition transition, t0 t0Var, t0 t0Var2);

    public float g(View view) {
        if (r) {
            try {
                return a.e(view);
            } catch (NoSuchMethodError unused) {
                r = false;
            }
        }
        return view.getAlpha();
    }

    public abstract Rect i();

    public void j(View view, float f2) {
        if (r) {
            try {
                a.h(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                r = false;
            }
        }
        view.setAlpha(f2);
    }
}
