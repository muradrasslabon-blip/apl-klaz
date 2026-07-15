package com.facebook.ads.redexgen.core;

import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C0663Py {
    public final Object A00;

    public C0663Py(Object obj) {
        this.A00 = obj;
    }

    public static C0663Py A00(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0663Py(obj);
    }

    public static Object A01(C0663Py c0663Py) {
        if (c0663Py == null) {
            return null;
        }
        return c0663Py.A00;
    }

    public final int A02() {
        return ((WindowInsets) this.A00).getSystemWindowInsetBottom();
    }

    public final int A03() {
        return ((WindowInsets) this.A00).getSystemWindowInsetLeft();
    }

    public final int A04() {
        return ((WindowInsets) this.A00).getSystemWindowInsetRight();
    }

    public final int A05() {
        return ((WindowInsets) this.A00).getSystemWindowInsetTop();
    }

    public final C0663Py A06(int i, int i2, int i3, int i4) {
        return new C0663Py(((WindowInsets) this.A00).replaceSystemWindowInsets(i, i2, i3, i4));
    }

    public final boolean A07() {
        return ((WindowInsets) this.A00).isConsumed();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0663Py c0663Py = (C0663Py) obj;
        return this.A00 == null ? c0663Py.A00 == null : this.A00.equals(c0663Py.A00);
    }

    public final int hashCode() {
        if (this.A00 == null) {
            return 0;
        }
        return this.A00.hashCode();
    }
}
