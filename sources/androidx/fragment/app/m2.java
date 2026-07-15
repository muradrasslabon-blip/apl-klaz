package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {
    private static final /* synthetic */ m2[] $VALUES;
    public static final k2 Companion;
    public static final m2 GONE;
    public static final m2 INVISIBLE;
    public static final m2 REMOVED;
    public static final m2 VISIBLE;

    static {
        m2 m2Var = new m2("REMOVED", 0);
        REMOVED = m2Var;
        m2 m2Var2 = new m2("VISIBLE", 1);
        VISIBLE = m2Var2;
        m2 m2Var3 = new m2("GONE", 2);
        GONE = m2Var3;
        m2 m2Var4 = new m2("INVISIBLE", 3);
        INVISIBLE = m2Var4;
        $VALUES = new m2[]{m2Var, m2Var2, m2Var3, m2Var4};
        Companion = new k2();
    }

    public static m2 valueOf(String str) {
        return (m2) Enum.valueOf(m2.class, str);
    }

    public static m2[] values() {
        return (m2[]) $VALUES.clone();
    }

    public final void a(View view, ViewGroup viewGroup) {
        view.getClass();
        viewGroup.getClass();
        FragmentManager.L(2);
        int i = l2.a[ordinal()];
        if (i == 1) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (FragmentManager.L(2)) {
                    view.toString();
                    viewGroup2.toString();
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (i == 2) {
            if (FragmentManager.L(2)) {
                view.toString();
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (FragmentManager.L(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (i == 3) {
            if (FragmentManager.L(2)) {
                view.toString();
            }
            view.setVisibility(8);
        } else {
            if (i != 4) {
                return;
            }
            if (FragmentManager.L(2)) {
                view.toString();
            }
            view.setVisibility(4);
        }
    }
}
