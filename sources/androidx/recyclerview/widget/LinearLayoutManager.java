package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends l1 implements i0, x1 {
    public final l0 A;
    public final m0 B;
    public final int C;
    public final int[] D;
    public int p;
    public n0 q;
    public androidx.emoji2.text.g r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public SavedState z;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new o0();
        public int a;
        public int b;
        public boolean c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new l0();
        this.B = new m0();
        this.C = 2;
        this.D = new int[2];
        k1 k1VarS = l1.S(context, attributeSet, i, i2);
        r1(k1VarS.a);
        boolean z = k1VarS.c;
        m(null);
        if (z != this.t) {
            this.t = z;
            B0();
        }
        s1(k1VarS.d);
    }

    @Override // androidx.recyclerview.widget.l1
    public final View B(int i) {
        int iG = G();
        if (iG == 0) {
            return null;
        }
        int iR = i - l1.R(F(0));
        if (iR >= 0 && iR < iG) {
            View viewF = F(iR);
            if (l1.R(viewF) == i) {
                return viewF;
            }
        }
        return super.B(i);
    }

    @Override // androidx.recyclerview.widget.l1
    public RecyclerView.LayoutParams C() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.l1
    public int C0(int i, s1 s1Var, z1 z1Var) {
        if (this.p == 1) {
            return 0;
        }
        return p1(i, s1Var, z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void D0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.l1
    public int E0(int i, s1 s1Var, z1 z1Var) {
        if (this.p == 0) {
            return 0;
        }
        return p1(i, s1Var, z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean L0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iG = G();
            for (int i = 0; i < iG; i++) {
                ViewGroup.LayoutParams layoutParams = F(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.l1
    public void N0(RecyclerView recyclerView, int i) {
        p0 p0Var = new p0(recyclerView.getContext());
        p0Var.a = i;
        O0(p0Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public boolean P0() {
        return this.z == null && this.s == this.v;
    }

    public void Q0(z1 z1Var, int[] iArr) {
        int i;
        int iN = z1Var.a != -1 ? this.r.n() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iN;
            iN = 0;
        }
        iArr[0] = iN;
        iArr[1] = i;
    }

    public void R0(z1 z1Var, n0 n0Var, androidx.compose.runtime.changelist.m0 m0Var) {
        int i = n0Var.d;
        if (i < 0 || i >= z1Var.b()) {
            return;
        }
        m0Var.b(i, Math.max(0, n0Var.g));
    }

    public final int S0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        androidx.emoji2.text.g gVar = this.r;
        boolean z = !this.w;
        return c.d(z1Var, gVar, Z0(z), Y0(z), this, this.w);
    }

    public final int T0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        androidx.emoji2.text.g gVar = this.r;
        boolean z = !this.w;
        return c.e(z1Var, gVar, Z0(z), Y0(z), this, this.w, this.u);
    }

    public final int U0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        W0();
        androidx.emoji2.text.g gVar = this.r;
        boolean z = !this.w;
        return c.f(z1Var, gVar, Z0(z), Y0(z), this, this.w);
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean V() {
        return true;
    }

    public final int V0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE : this.p == 0 ? 1 : Integer.MIN_VALUE : this.p == 1 ? -1 : Integer.MIN_VALUE : this.p == 0 ? -1 : Integer.MIN_VALUE : (this.p != 1 && j1()) ? -1 : 1 : (this.p != 1 && j1()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean W() {
        return this.t;
    }

    public final void W0() {
        if (this.q == null) {
            n0 n0Var = new n0();
            n0Var.a = true;
            n0Var.h = 0;
            n0Var.i = 0;
            n0Var.k = null;
            this.q = n0Var;
        }
    }

    public final int X0(s1 s1Var, n0 n0Var, z1 z1Var, boolean z) {
        int i;
        int i2 = n0Var.c;
        int i3 = n0Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                n0Var.g = i3 + i2;
            }
            m1(s1Var, n0Var);
        }
        int i4 = n0Var.c + n0Var.h;
        while (true) {
            if ((!n0Var.l && i4 <= 0) || (i = n0Var.d) < 0 || i >= z1Var.b()) {
                break;
            }
            m0 m0Var = this.B;
            m0Var.a = 0;
            m0Var.b = false;
            m0Var.c = false;
            m0Var.d = false;
            k1(s1Var, z1Var, n0Var, m0Var);
            if (!m0Var.b) {
                int i5 = n0Var.b;
                int i6 = m0Var.a;
                n0Var.b = (n0Var.f * i6) + i5;
                if (!m0Var.c || n0Var.k != null || !z1Var.g) {
                    n0Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = n0Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    n0Var.g = i8;
                    int i9 = n0Var.c;
                    if (i9 < 0) {
                        n0Var.g = i8 + i9;
                    }
                    m1(s1Var, n0Var);
                }
                if (z && m0Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - n0Var.c;
    }

    public final View Y0(boolean z) {
        return this.u ? d1(0, G(), z, true) : d1(G() - 1, -1, z, true);
    }

    public final View Z0(boolean z) {
        return this.u ? d1(G() - 1, -1, z, true) : d1(0, G(), z, true);
    }

    @Override // androidx.recyclerview.widget.x1
    public final PointF a(int i) {
        if (G() == 0) {
            return null;
        }
        int i2 = (i < l1.R(F(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, BitmapDescriptorFactory.HUE_RED) : new PointF(BitmapDescriptorFactory.HUE_RED, i2);
    }

    public final int a1() {
        View viewD1 = d1(0, G(), false, true);
        if (viewD1 == null) {
            return -1;
        }
        return l1.R(viewD1);
    }

    public final int b1() {
        View viewD1 = d1(G() - 1, -1, false, true);
        if (viewD1 == null) {
            return -1;
        }
        return l1.R(viewD1);
    }

    public final View c1(int i, int i2) {
        int i3;
        int i4;
        W0();
        if (i2 <= i && i2 >= i) {
            return F(i);
        }
        if (this.r.g(F(i)) < this.r.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.o(i, i2, i3, i4) : this.d.o(i, i2, i3, i4);
    }

    public final View d1(int i, int i2, boolean z, boolean z2) {
        W0();
        int i3 = DtbConstants.DEFAULT_PLAYER_WIDTH;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return this.p == 0 ? this.c.o(i, i2, i4, i3) : this.d.o(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.l1
    public View e0(View view, int i, s1 s1Var, z1 z1Var) {
        int iV0;
        o1();
        if (G() != 0 && (iV0 = V0(i)) != Integer.MIN_VALUE) {
            W0();
            t1(iV0, (int) (this.r.n() * 0.33333334f), false, z1Var);
            n0 n0Var = this.q;
            n0Var.g = Integer.MIN_VALUE;
            n0Var.a = false;
            X0(s1Var, n0Var, z1Var, true);
            boolean z = this.u;
            View viewC1 = iV0 == -1 ? z ? c1(G() - 1, -1) : c1(0, G()) : z ? c1(0, G()) : c1(G() - 1, -1);
            View viewI1 = iV0 == -1 ? i1() : h1();
            if (!viewI1.hasFocusable()) {
                return viewC1;
            }
            if (viewC1 != null) {
                return viewI1;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View e1(androidx.recyclerview.widget.s1 r17, androidx.recyclerview.widget.z1 r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r0.W0()
            int r1 = r0.G()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.G()
            int r1 = r1 - r3
            r4 = -1
            r5 = r4
            goto L18
        L15:
            r4 = r1
            r1 = r2
            r5 = r3
        L18:
            int r6 = r18.b()
            androidx.emoji2.text.g r7 = r0.r
            int r7 = r7.m()
            androidx.emoji2.text.g r8 = r0.r
            int r8 = r8.i()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7c
            android.view.View r12 = r0.F(r1)
            int r13 = androidx.recyclerview.widget.l1.R(r12)
            androidx.emoji2.text.g r14 = r0.r
            int r14 = r14.g(r12)
            androidx.emoji2.text.g r15 = r0.r
            int r15 = r15.d(r12)
            if (r13 < 0) goto L7a
            if (r13 >= r6) goto L7a
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$LayoutParams r13 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r13
            androidx.recyclerview.widget.d2 r13 = r13.a
            boolean r13 = r13.isRemoved()
            if (r13 == 0) goto L57
            if (r11 != 0) goto L7a
            r11 = r12
            goto L7a
        L57:
            if (r15 > r7) goto L5d
            if (r14 >= r7) goto L5d
            r13 = r3
            goto L5e
        L5d:
            r13 = r2
        L5e:
            if (r14 < r8) goto L64
            if (r15 <= r8) goto L64
            r14 = r3
            goto L65
        L64:
            r14 = r2
        L65:
            if (r13 != 0) goto L6b
            if (r14 == 0) goto L6a
            goto L6b
        L6a:
            return r12
        L6b:
            if (r19 == 0) goto L73
            if (r14 == 0) goto L70
            goto L75
        L70:
            if (r9 != 0) goto L7a
            goto L79
        L73:
            if (r13 == 0) goto L77
        L75:
            r10 = r12
            goto L7a
        L77:
            if (r9 != 0) goto L7a
        L79:
            r9 = r12
        L7a:
            int r1 = r1 + r5
            goto L2b
        L7c:
            if (r9 == 0) goto L7f
            return r9
        L7f:
            if (r10 == 0) goto L82
            return r10
        L82:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.e1(androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1, boolean, boolean):android.view.View");
    }

    @Override // androidx.recyclerview.widget.l1
    public final void f0(AccessibilityEvent accessibilityEvent) {
        super.f0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(a1());
            accessibilityEvent.setToIndex(b1());
        }
    }

    public final int f1(int i, s1 s1Var, z1 z1Var, boolean z) {
        int i2;
        int i3 = this.r.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -p1(-i3, s1Var, z1Var);
        int i5 = i + i4;
        if (!z || (i2 = this.r.i() - i5) <= 0) {
            return i4;
        }
        this.r.r(i2);
        return i2 + i4;
    }

    @Override // androidx.recyclerview.widget.l1
    public void g0(s1 s1Var, z1 z1Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.g0(s1Var, z1Var, accessibilityNodeInfoCompat);
        a1 a1Var = this.b.m;
        if (a1Var == null || a1Var.getItemCount() <= 0) {
            return;
        }
        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.B);
    }

    public final int g1(int i, s1 s1Var, z1 z1Var, boolean z) {
        int iM;
        int iM2 = i - this.r.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -p1(iM2, s1Var, z1Var);
        int i3 = i + i2;
        if (!z || (iM = i3 - this.r.m()) <= 0) {
            return i2;
        }
        this.r.r(-iM);
        return i2 - iM;
    }

    public final View h1() {
        return F(this.u ? 0 : G() - 1);
    }

    public final View i1() {
        return F(this.u ? G() - 1 : 0);
    }

    public final boolean j1() {
        return this.b.getLayoutDirection() == 1;
    }

    public void k1(s1 s1Var, z1 z1Var, n0 n0Var, m0 m0Var) {
        int i;
        int iF;
        int i2;
        int iF2;
        View viewB = n0Var.b(s1Var);
        if (viewB == null) {
            m0Var.b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        List list = n0Var.k;
        boolean z = this.u;
        int i3 = n0Var.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                l(viewB, -1, false);
            } else {
                l(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                l(viewB, -1, true);
            } else {
                l(viewB, 0, true);
            }
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        Rect rectP = this.b.P(viewB);
        int i4 = rectP.left + rectP.right;
        int i5 = rectP.top + rectP.bottom;
        int iH = l1.H(this.n, this.l, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).width, o());
        int iH2 = l1.H(this.o, this.m, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) layoutParams2).height, p());
        if (K0(viewB, iH, iH2, layoutParams2)) {
            viewB.measure(iH, iH2);
        }
        m0Var.a = this.r.e(viewB);
        if (this.p == 1) {
            if (j1()) {
                iF2 = this.n - getPaddingRight();
                iF = iF2 - this.r.f(viewB);
            } else {
                int paddingLeft = getPaddingLeft();
                iF2 = this.r.f(viewB) + paddingLeft;
                iF = paddingLeft;
            }
            int i6 = n0Var.f;
            i2 = n0Var.b;
            int i7 = m0Var.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iF3 = this.r.f(viewB) + paddingTop;
            int i9 = n0Var.f;
            int i10 = n0Var.b;
            int i11 = m0Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iF2 = i10;
                i2 = paddingTop;
                i = iF3;
                iF = i12;
            } else {
                int i13 = i10 + i11;
                i = iF3;
                iF = i10;
                i2 = paddingTop;
                iF2 = i13;
            }
        }
        l1.Y(viewB, iF, i2, iF2, i);
        if (layoutParams.a.isRemoved() || layoutParams.a.isUpdated()) {
            m0Var.c = true;
        }
        m0Var.d = viewB.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.l1
    public final void m(String str) {
        if (this.z == null) {
            super.m(str);
        }
    }

    public final void m1(s1 s1Var, n0 n0Var) {
        if (!n0Var.a || n0Var.l) {
            return;
        }
        int i = n0Var.g;
        int i2 = n0Var.i;
        if (n0Var.f == -1) {
            int iG = G();
            if (i < 0) {
                return;
            }
            int iH = (this.r.h() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iG; i3++) {
                    View viewF = F(i3);
                    if (this.r.g(viewF) < iH || this.r.q(viewF) < iH) {
                        n1(s1Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iG - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewF2 = F(i5);
                if (this.r.g(viewF2) < iH || this.r.q(viewF2) < iH) {
                    n1(s1Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iG2 = G();
        if (!this.u) {
            for (int i7 = 0; i7 < iG2; i7++) {
                View viewF3 = F(i7);
                if (this.r.d(viewF3) > i6 || this.r.p(viewF3) > i6) {
                    n1(s1Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iG2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewF4 = F(i9);
            if (this.r.d(viewF4) > i6 || this.r.p(viewF4) > i6) {
                n1(s1Var, i8, i9);
                return;
            }
        }
    }

    public final void n1(s1 s1Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewF = F(i);
                if (F(i) != null) {
                    this.a.O(i);
                }
                s1Var.i(viewF);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewF2 = F(i3);
            if (F(i3) != null) {
                this.a.O(i3);
            }
            s1Var.i(viewF2);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean o() {
        return this.p == 0;
    }

    public final void o1() {
        if (this.p == 1 || !j1()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean p() {
        return this.p == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0183  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // androidx.recyclerview.widget.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p0(androidx.recyclerview.widget.s1 r18, androidx.recyclerview.widget.z1 r19) {
        /*
            Method dump skipped, instruction units count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.p0(androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1):void");
    }

    public final int p1(int i, s1 s1Var, z1 z1Var) {
        if (G() != 0 && i != 0) {
            W0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            t1(i2, iAbs, true, z1Var);
            n0 n0Var = this.q;
            int iX0 = X0(s1Var, n0Var, z1Var, false) + n0Var.g;
            if (iX0 >= 0) {
                if (iAbs > iX0) {
                    i = i2 * iX0;
                }
                this.r.r(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.l1
    public void q0(z1 z1Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void q1(int i, int i2) {
        this.x = i;
        this.y = i2;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.l1
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.z = savedState;
            if (this.x != -1) {
                savedState.a = -1;
            }
            B0();
        }
    }

    public final void r1(int i) {
        if (i != 0 && i != 1) {
            com.google.gson.internal.b.n(androidx.appcompat.app.s.l(i, "invalid orientation:"));
            return;
        }
        m(null);
        if (i != this.p || this.r == null) {
            androidx.emoji2.text.g gVarB = androidx.emoji2.text.g.b(this, i);
            this.r = gVarB;
            this.A.a = gVarB;
            this.p = i;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void s(int i, int i2, z1 z1Var, androidx.compose.runtime.changelist.m0 m0Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        W0();
        t1(i > 0 ? 1 : -1, Math.abs(i), true, z1Var);
        R0(z1Var, this.q, m0Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final Parcelable s0() {
        SavedState savedState = this.z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            savedState2.c = savedState.c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (G() <= 0) {
            savedState3.a = -1;
            return savedState3;
        }
        W0();
        boolean z = this.s ^ this.u;
        savedState3.c = z;
        if (z) {
            View viewH1 = h1();
            savedState3.b = this.r.i() - this.r.d(viewH1);
            savedState3.a = l1.R(viewH1);
            return savedState3;
        }
        View viewI1 = i1();
        savedState3.a = l1.R(viewI1);
        savedState3.b = this.r.g(viewI1) - this.r.m();
        return savedState3;
    }

    public void s1(boolean z) {
        m(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        B0();
    }

    @Override // androidx.recyclerview.widget.l1
    public final void t(int i, androidx.compose.runtime.changelist.m0 m0Var) {
        boolean z;
        int i2;
        SavedState savedState = this.z;
        if (savedState == null || (i2 = savedState.a) < 0) {
            o1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = savedState.c;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            m0Var.b(i2, 0);
            i2 += i3;
        }
    }

    public final void t1(int i, int i2, boolean z, z1 z1Var) {
        int iM;
        this.q.l = this.r.k() == 0 && this.r.h() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        Q0(z1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        n0 n0Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        n0Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        n0Var.i = iMax;
        if (z2) {
            n0Var.h = this.r.j() + i3;
            View viewH1 = h1();
            n0 n0Var2 = this.q;
            n0Var2.e = this.u ? -1 : 1;
            int iR = l1.R(viewH1);
            n0 n0Var3 = this.q;
            n0Var2.d = iR + n0Var3.e;
            n0Var3.b = this.r.d(viewH1);
            iM = this.r.d(viewH1) - this.r.i();
        } else {
            View viewI1 = i1();
            n0 n0Var4 = this.q;
            n0Var4.h = this.r.m() + n0Var4.h;
            n0 n0Var5 = this.q;
            n0Var5.e = this.u ? 1 : -1;
            int iR2 = l1.R(viewI1);
            n0 n0Var6 = this.q;
            n0Var5.d = iR2 + n0Var6.e;
            n0Var6.b = this.r.g(viewI1);
            iM = (-this.r.g(viewI1)) + this.r.m();
        }
        n0 n0Var7 = this.q;
        n0Var7.c = i2;
        if (z) {
            n0Var7.c = i2 - iM;
        }
        n0Var7.g = iM;
    }

    @Override // androidx.recyclerview.widget.l1
    public final int u(z1 z1Var) {
        return S0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public boolean u0(int i, Bundle bundle) {
        int iMin;
        if (super.u0(i, bundle)) {
            return true;
        }
        if (i == 16908343 && bundle != null) {
            if (this.p == 1) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i2 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.b;
                iMin = Math.min(i2, T(recyclerView.c, recyclerView.n1) - 1);
            } else {
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.b;
                iMin = Math.min(i3, I(recyclerView2.c, recyclerView2.n1) - 1);
            }
            if (iMin >= 0) {
                q1(iMin, 0);
                return true;
            }
        }
        return false;
    }

    public final void u1(int i, int i2) {
        this.q.c = this.r.i() - i2;
        n0 n0Var = this.q;
        n0Var.e = this.u ? -1 : 1;
        n0Var.d = i;
        n0Var.f = 1;
        n0Var.b = i2;
        n0Var.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.l1
    public int v(z1 z1Var) {
        return T0(z1Var);
    }

    public final void v1(int i, int i2) {
        this.q.c = i2 - this.r.m();
        n0 n0Var = this.q;
        n0Var.d = i;
        n0Var.e = this.u ? 1 : -1;
        n0Var.f = -1;
        n0Var.b = i2;
        n0Var.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.l1
    public int w(z1 z1Var) {
        return U0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int x(z1 z1Var) {
        return S0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public int y(z1 z1Var) {
        return T0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public int z(z1 z1Var) {
        return U0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void d0(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new l0();
        this.B = new m0();
        this.C = 2;
        this.D = new int[2];
        r1(i);
        m(null);
        if (this.t) {
            this.t = false;
            B0();
        }
    }

    public void l1(s1 s1Var, z1 z1Var, l0 l0Var, int i) {
    }
}
