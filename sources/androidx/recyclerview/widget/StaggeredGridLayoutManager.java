package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends l1 implements x1 {
    public final j2 B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final h2 H;
    public final boolean I;
    public int[] J;
    public final w K;
    public final int p;
    public final l2[] q;
    public final androidx.emoji2.text.g r;
    public final androidx.emoji2.text.g s;
    public final int t;
    public int u;
    public final k0 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public l2 e;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new k2();
        public int a;
        public int b;
        public int c;
        public int[] d;
        public int e;
        public int[] f;
        public ArrayList g;
        public boolean h;
        public boolean i;
        public boolean j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        j2 j2Var = new j2();
        this.B = j2Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new h2(this);
        this.I = true;
        this.K = new w(this, 2);
        k1 k1VarS = l1.S(context, attributeSet, i, i2);
        int i3 = k1VarS.a;
        if (i3 != 0 && i3 != 1) {
            com.google.gson.internal.b.n("invalid orientation.");
            throw null;
        }
        m(null);
        if (i3 != this.t) {
            this.t = i3;
            androidx.emoji2.text.g gVar = this.r;
            this.r = this.s;
            this.s = gVar;
            B0();
        }
        int i4 = k1VarS.b;
        m(null);
        if (i4 != this.p) {
            j2Var.a();
            B0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new l2[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new l2(this, i5);
            }
            B0();
        }
        boolean z = k1VarS.c;
        m(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.h != z) {
            savedState.h = z;
        }
        this.w = z;
        B0();
        k0 k0Var = new k0();
        k0Var.a = true;
        k0Var.f = 0;
        k0Var.g = 0;
        this.v = k0Var;
        this.r = androidx.emoji2.text.g.b(this, this.t);
        this.s = androidx.emoji2.text.g.b(this, 1 - this.t);
    }

    public static int q1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.l1
    public final RecyclerView.LayoutParams C() {
        return this.t == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int C0(int i, s1 s1Var, z1 z1Var) {
        return m1(i, s1Var, z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final RecyclerView.LayoutParams D(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void D0(int i) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.a != i) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        B0();
    }

    @Override // androidx.recyclerview.widget.l1
    public final RecyclerView.LayoutParams E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int E0(int i, s1 s1Var, z1 z1Var) {
        return m1(i, s1Var, z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void H0(Rect rect, int i, int i2) {
        int iR;
        int iR2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.t == 1) {
            iR2 = l1.r(i2, rect.height() + paddingBottom, ViewCompat.t(this.b));
            iR = l1.r(i, (this.u * this.p) + paddingRight, ViewCompat.u(this.b));
        } else {
            iR = l1.r(i, rect.width() + paddingRight, ViewCompat.u(this.b));
            iR2 = l1.r(i2, (this.u * this.p) + paddingBottom, ViewCompat.t(this.b));
        }
        this.b.setMeasuredDimension(iR, iR2);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int I(s1 s1Var, z1 z1Var) {
        if (this.t == 1) {
            return Math.min(this.p, z1Var.b());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void N0(RecyclerView recyclerView, int i) {
        p0 p0Var = new p0(recyclerView.getContext());
        p0Var.a = i;
        O0(p0Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean P0() {
        return this.F == null;
    }

    public final boolean Q0() {
        int iX0;
        if (G() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iX0 = Y0();
                X0();
            } else {
                iX0 = X0();
                Y0();
            }
            if (iX0 == 0 && c1() != null) {
                this.B.a();
                this.f = true;
                B0();
                return true;
            }
        }
        return false;
    }

    public final int R0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return c.e(z1Var, this.r, U0(z), T0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int S0(s1 s1Var, k0 k0Var, z1 z1Var) {
        l2[] l2VarArr;
        BitSet bitSet;
        int i;
        l2[] l2VarArr2;
        l2 l2Var;
        ?? r5;
        int iH;
        int iE;
        int iE2;
        int i2;
        BitSet bitSet2;
        int i3;
        int i4;
        s1 s1Var2 = s1Var;
        BitSet bitSet3 = this.y;
        int i5 = this.p;
        bitSet3.set(0, i5, true);
        k0 k0Var2 = this.v;
        int i6 = k0Var2.i ? k0Var.e == 1 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : Integer.MIN_VALUE : k0Var.e == 1 ? k0Var.g + k0Var.b : k0Var.f - k0Var.b;
        int i7 = k0Var.e;
        int i8 = 0;
        while (true) {
            l2VarArr = this.q;
            if (i8 >= i5) {
                break;
            }
            if (!l2VarArr[i8].a.isEmpty()) {
                p1(l2VarArr[i8], i7, i6);
            }
            i8++;
        }
        boolean z = this.x;
        androidx.emoji2.text.g gVar = this.r;
        int i9 = z ? gVar.i() : gVar.m();
        boolean z2 = false;
        while (true) {
            int i10 = k0Var.c;
            if (i10 < 0 || i10 >= z1Var.b() || (!k0Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View viewD = s1Var2.d(k0Var.c);
            k0Var.c += k0Var.d;
            LayoutParams layoutParams = (LayoutParams) viewD.getLayoutParams();
            int layoutPosition = layoutParams.a.getLayoutPosition();
            j2 j2Var = this.B;
            int[] iArr = j2Var.a;
            int i11 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i11 == -1) {
                if (g1(k0Var.e)) {
                    i = i5;
                    i4 = i5 - 1;
                    i5 = -1;
                    i3 = -1;
                } else {
                    i = i5;
                    i3 = 1;
                    i4 = 0;
                }
                l2 l2Var2 = null;
                int i12 = i3;
                if (k0Var.e == 1) {
                    int iM = gVar.m();
                    l2VarArr2 = l2VarArr;
                    int i13 = i4;
                    int i14 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                    while (i13 != i5) {
                        int i15 = i13;
                        l2 l2Var3 = l2VarArr2[i15];
                        BitSet bitSet4 = bitSet3;
                        int iF = l2Var3.f(iM);
                        if (iF < i14) {
                            i14 = iF;
                            l2Var2 = l2Var3;
                        }
                        i13 = i15 + i12;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    l2VarArr2 = l2VarArr;
                    int i16 = gVar.i();
                    int i17 = i4;
                    int i18 = Integer.MIN_VALUE;
                    while (i17 != i5) {
                        l2 l2Var4 = l2VarArr2[i17];
                        int i19 = i5;
                        int iH2 = l2Var4.h(i16);
                        if (iH2 > i18) {
                            i18 = iH2;
                            l2Var2 = l2Var4;
                        }
                        i17 += i12;
                        i5 = i19;
                    }
                }
                l2Var = l2Var2;
                j2Var.b(layoutPosition);
                j2Var.a[layoutPosition] = l2Var.e;
            } else {
                bitSet = bitSet3;
                i = i5;
                l2VarArr2 = l2VarArr;
                l2Var = l2VarArr2[i11];
            }
            layoutParams.e = l2Var;
            if (k0Var.e == 1) {
                r5 = 0;
                l(viewD, -1, false);
            } else {
                r5 = 0;
                l(viewD, 0, false);
            }
            int i20 = this.t;
            if (i20 == 1) {
                e1(viewD, l1.H(this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) layoutParams).width, r5), l1.H(this.o, this.m, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            } else {
                e1(viewD, l1.H(this.n, this.l, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), l1.H(this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
            }
            if (k0Var.e == 1) {
                iE = l2Var.f(i9);
                iH = gVar.e(viewD) + iE;
            } else {
                iH = l2Var.h(i9);
                iE = iH - gVar.e(viewD);
            }
            int i21 = k0Var.e;
            l2 l2Var5 = layoutParams.e;
            if (i21 == 1) {
                l2Var5.getClass();
                LayoutParams layoutParams2 = (LayoutParams) viewD.getLayoutParams();
                layoutParams2.e = l2Var5;
                ArrayList arrayList = l2Var5.a;
                arrayList.add(viewD);
                l2Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    l2Var5.b = Integer.MIN_VALUE;
                }
                if (layoutParams2.a.isRemoved() || layoutParams2.a.isUpdated()) {
                    l2Var5.d = l2Var5.f.r.e(viewD) + l2Var5.d;
                }
            } else {
                l2Var5.getClass();
                LayoutParams layoutParams3 = (LayoutParams) viewD.getLayoutParams();
                layoutParams3.e = l2Var5;
                ArrayList arrayList2 = l2Var5.a;
                arrayList2.add(0, viewD);
                l2Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    l2Var5.c = Integer.MIN_VALUE;
                }
                if (layoutParams3.a.isRemoved() || layoutParams3.a.isUpdated()) {
                    l2Var5.d = l2Var5.f.r.e(viewD) + l2Var5.d;
                }
            }
            boolean zD1 = d1();
            androidx.emoji2.text.g gVar2 = this.s;
            if (zD1 && i20 == 1) {
                i2 = gVar2.i() - (((i - 1) - l2Var.e) * this.u);
                iE2 = i2 - gVar2.e(viewD);
            } else {
                int iM2 = (l2Var.e * this.u) + gVar2.m();
                int iE3 = gVar2.e(viewD) + iM2;
                iE2 = iM2;
                i2 = iE3;
            }
            z2 = true;
            if (i20 == 1) {
                l1.Y(viewD, iE2, iE, i2, iH);
            } else {
                l1.Y(viewD, iE, iE2, iH, i2);
            }
            p1(l2Var, k0Var2.e, i6);
            s1Var2 = s1Var;
            i1(s1Var2, k0Var2);
            if (k0Var2.h && viewD.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(l2Var.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i5 = i;
            l2VarArr = l2VarArr2;
        }
        if (!z2) {
            i1(s1Var2, k0Var2);
        }
        int iM3 = k0Var2.e == -1 ? gVar.m() - a1(gVar.m()) : Z0(gVar.i()) - gVar.i();
        if (iM3 > 0) {
            return Math.min(k0Var.b, iM3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.l1
    public final int T(s1 s1Var, z1 z1Var) {
        if (this.t == 0) {
            return Math.min(this.p, z1Var.b());
        }
        return -1;
    }

    public final View T0(boolean z) {
        androidx.emoji2.text.g gVar = this.r;
        int iM = gVar.m();
        int i = gVar.i();
        View view = null;
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            int iG2 = gVar.g(viewF);
            int iD = gVar.d(viewF);
            if (iD > iM && iG2 < i) {
                if (iD <= i || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    public final View U0(boolean z) {
        androidx.emoji2.text.g gVar = this.r;
        int iM = gVar.m();
        int i = gVar.i();
        int iG = G();
        View view = null;
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = F(i2);
            int iG2 = gVar.g(viewF);
            if (gVar.d(viewF) > iM && iG2 < i) {
                if (iG2 >= iM || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean V() {
        return this.C != 0;
    }

    public final void V0(s1 s1Var, z1 z1Var, boolean z) {
        int i;
        int iZ0 = Z0(Integer.MIN_VALUE);
        if (iZ0 != Integer.MIN_VALUE && (i = this.r.i() - iZ0) > 0) {
            int i2 = i - (-m1(-i, s1Var, z1Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.r.r(i2);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean W() {
        return this.w;
    }

    public final void W0(s1 s1Var, z1 z1Var, boolean z) {
        int iM;
        int iA1 = a1(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (iA1 != Integer.MAX_VALUE && (iM = iA1 - this.r.m()) > 0) {
            int iM1 = iM - m1(iM, s1Var, z1Var);
            if (!z || iM1 <= 0) {
                return;
            }
            this.r.r(-iM1);
        }
    }

    public final int X0() {
        if (G() == 0) {
            return 0;
        }
        return l1.R(F(0));
    }

    public final int Y0() {
        int iG = G();
        if (iG == 0) {
            return 0;
        }
        return l1.R(F(iG - 1));
    }

    @Override // androidx.recyclerview.widget.l1
    public final void Z(int i) {
        super.Z(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            l2 l2Var = this.q[i2];
            int i3 = l2Var.b;
            if (i3 != Integer.MIN_VALUE) {
                l2Var.b = i3 + i;
            }
            int i4 = l2Var.c;
            if (i4 != Integer.MIN_VALUE) {
                l2Var.c = i4 + i;
            }
        }
    }

    public final int Z0(int i) {
        int iF = this.q[0].f(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iF2 = this.q[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.G()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.X0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r3 = 0
            return r3
        L24:
            int r3 = r3.t
            r0 = 0
            if (r3 != 0) goto L2f
            float r3 = (float) r1
            r4.x = r3
            r4.y = r0
            return r4
        L2f:
            r4.x = r0
            float r3 = (float) r1
            r4.y = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    @Override // androidx.recyclerview.widget.l1
    public final void a0(int i) {
        super.a0(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            l2 l2Var = this.q[i2];
            int i3 = l2Var.b;
            if (i3 != Integer.MIN_VALUE) {
                l2Var.b = i3 + i;
            }
            int i4 = l2Var.c;
            if (i4 != Integer.MIN_VALUE) {
                l2Var.c = i4 + i;
            }
        }
    }

    public final int a1(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void b0() {
        this.B.a();
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b1(int r11, int r12, int r13) {
        /*
            r10 = this;
            boolean r0 = r10.x
            if (r0 == 0) goto L9
            int r0 = r10.Y0()
            goto Ld
        L9:
            int r0 = r10.X0()
        Ld:
            r1 = 8
            if (r13 != r1) goto L1b
            if (r11 >= r12) goto L17
            int r2 = r12 + 1
        L15:
            r3 = r11
            goto L1e
        L17:
            int r2 = r11 + 1
            r3 = r12
            goto L1e
        L1b:
            int r2 = r11 + r12
            goto L15
        L1e:
            androidx.recyclerview.widget.j2 r4 = r10.B
            int[] r5 = r4.a
            r6 = 1
            if (r5 != 0) goto L27
            goto L97
        L27:
            int r5 = r5.length
            if (r3 < r5) goto L2c
            goto L97
        L2c:
            java.util.ArrayList r5 = r4.b
            r7 = -1
            if (r5 != 0) goto L33
        L31:
            r5 = r7
            goto L80
        L33:
            if (r5 != 0) goto L36
            goto L4d
        L36:
            int r5 = r5.size()
            int r5 = r5 - r6
        L3b:
            if (r5 < 0) goto L4d
            java.util.ArrayList r8 = r4.b
            java.lang.Object r8 = r8.get(r5)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r8
            int r9 = r8.a
            if (r9 != r3) goto L4a
            goto L4e
        L4a:
            int r5 = r5 + (-1)
            goto L3b
        L4d:
            r8 = 0
        L4e:
            if (r8 == 0) goto L55
            java.util.ArrayList r5 = r4.b
            r5.remove(r8)
        L55:
            java.util.ArrayList r5 = r4.b
            int r5 = r5.size()
            r8 = 0
        L5c:
            if (r8 >= r5) goto L6e
            java.util.ArrayList r9 = r4.b
            java.lang.Object r9 = r9.get(r8)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r9
            int r9 = r9.a
            if (r9 < r3) goto L6b
            goto L6f
        L6b:
            int r8 = r8 + 1
            goto L5c
        L6e:
            r8 = r7
        L6f:
            if (r8 == r7) goto L31
            java.util.ArrayList r5 = r4.b
            java.lang.Object r5 = r5.get(r8)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r5
            java.util.ArrayList r9 = r4.b
            r9.remove(r8)
            int r5 = r5.a
        L80:
            int[] r8 = r4.a
            if (r5 != r7) goto L8c
            int r5 = r8.length
            java.util.Arrays.fill(r8, r3, r5, r7)
            int[] r5 = r4.a
            int r5 = r5.length
            goto L97
        L8c:
            int r5 = r5 + r6
            int r8 = r8.length
            int r5 = java.lang.Math.min(r5, r8)
            int[] r8 = r4.a
            java.util.Arrays.fill(r8, r3, r5, r7)
        L97:
            if (r13 == r6) goto Laa
            r5 = 2
            if (r13 == r5) goto La6
            if (r13 == r1) goto L9f
            goto Lad
        L9f:
            r4.d(r11, r6)
            r4.c(r12, r6)
            goto Lad
        La6:
            r4.d(r11, r12)
            goto Lad
        Laa:
            r4.c(r11, r12)
        Lad:
            if (r2 > r0) goto Lb0
            goto Lc2
        Lb0:
            boolean r11 = r10.x
            if (r11 == 0) goto Lb9
            int r11 = r10.X0()
            goto Lbd
        Lb9:
            int r11 = r10.Y0()
        Lbd:
            if (r3 > r11) goto Lc2
            r10.B0()
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.b1(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View c1() {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c1():android.view.View");
    }

    @Override // androidx.recyclerview.widget.l1
    public final void d0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean d1() {
        return this.b.getLayoutDirection() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    @Override // androidx.recyclerview.widget.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View e0(android.view.View r9, int r10, androidx.recyclerview.widget.s1 r11, androidx.recyclerview.widget.z1 r12) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.e0(android.view.View, int, androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1):android.view.View");
    }

    public final void e1(View view, int i, int i2) {
        Rect rect = this.G;
        n(rect, view);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iQ1 = q1(i, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int iQ12 = q1(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (K0(view, iQ1, iQ12, layoutParams)) {
            view.measure(iQ1, iQ12);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void f0(AccessibilityEvent accessibilityEvent) {
        super.f0(accessibilityEvent);
        if (G() > 0) {
            View viewU0 = U0(false);
            View viewT0 = T0(false);
            if (viewU0 == null || viewT0 == null) {
                return;
            }
            int iR = l1.R(viewU0);
            int iR2 = l1.R(viewT0);
            if (iR < iR2) {
                accessibilityEvent.setFromIndex(iR);
                accessibilityEvent.setToIndex(iR2);
            } else {
                accessibilityEvent.setFromIndex(iR2);
                accessibilityEvent.setToIndex(iR);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f1(androidx.recyclerview.widget.s1 r18, androidx.recyclerview.widget.z1 r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.f1(androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1, boolean):void");
    }

    @Override // androidx.recyclerview.widget.l1
    public final void g0(s1 s1Var, z1 z1Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.g0(s1Var, z1Var, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.j0("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    public final boolean g1(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == d1();
    }

    public final void h1(int i, z1 z1Var) {
        int iX0;
        int i2;
        if (i > 0) {
            iX0 = Y0();
            i2 = 1;
        } else {
            iX0 = X0();
            i2 = -1;
        }
        k0 k0Var = this.v;
        k0Var.a = true;
        o1(iX0, z1Var);
        n1(i2);
        k0Var.c = iX0 + k0Var.d;
        k0Var.b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void i0(s1 s1Var, z1 z1Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            h0(view, accessibilityNodeInfoCompat);
            return;
        }
        l2 l2Var = ((LayoutParams) layoutParams).e;
        if (this.t == 0) {
            accessibilityNodeInfoCompat.m0(androidx.core.view.accessibility.e.a(l2Var != null ? l2Var.e : -1, 1, -1, false, false, -1));
        } else {
            accessibilityNodeInfoCompat.m0(androidx.core.view.accessibility.e.a(-1, -1, l2Var != null ? l2Var.e : -1, false, false, 1));
        }
    }

    public final void i1(s1 s1Var, k0 k0Var) {
        if (!k0Var.a || k0Var.i) {
            return;
        }
        int i = k0Var.b;
        int i2 = k0Var.e;
        if (i == 0) {
            if (i2 == -1) {
                j1(s1Var, k0Var.g);
                return;
            } else {
                k1(s1Var, k0Var.f);
                return;
            }
        }
        int i3 = this.p;
        l2[] l2VarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = k0Var.f;
            int iH = l2VarArr[0].h(i5);
            while (i4 < i3) {
                int iH2 = l2VarArr[i4].h(i5);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i4++;
            }
            int i6 = i5 - iH;
            int iMin = k0Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, k0Var.b);
            }
            j1(s1Var, iMin);
            return;
        }
        int i7 = k0Var.g;
        int iF = l2VarArr[0].f(i7);
        while (i4 < i3) {
            int iF2 = l2VarArr[i4].f(i7);
            if (iF2 < iF) {
                iF = iF2;
            }
            i4++;
        }
        int i8 = iF - k0Var.g;
        int iMin2 = k0Var.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, k0Var.b);
        }
        k1(s1Var, iMin2);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void j0(int i, int i2) {
        b1(i, i2, 1);
    }

    public final void j1(s1 s1Var, int i) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            androidx.emoji2.text.g gVar = this.r;
            if (gVar.g(viewF) < i || gVar.q(viewF) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewF.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.e.a.size() == 1) {
                return;
            }
            l2 l2Var = layoutParams.e;
            ArrayList arrayList = l2Var.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.e = null;
            if (layoutParams2.a.isRemoved() || layoutParams2.a.isUpdated()) {
                l2Var.d -= l2Var.f.r.e(view);
            }
            if (size == 1) {
                l2Var.b = Integer.MIN_VALUE;
            }
            l2Var.c = Integer.MIN_VALUE;
            z0(viewF, s1Var);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void k0() {
        this.B.a();
        B0();
    }

    public final void k1(s1 s1Var, int i) {
        while (G() > 0) {
            View viewF = F(0);
            androidx.emoji2.text.g gVar = this.r;
            if (gVar.d(viewF) > i || gVar.p(viewF) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewF.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.e.a.size() == 1) {
                return;
            }
            l2 l2Var = layoutParams.e;
            ArrayList arrayList = l2Var.a;
            View view = (View) arrayList.remove(0);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.e = null;
            if (arrayList.size() == 0) {
                l2Var.c = Integer.MIN_VALUE;
            }
            if (layoutParams2.a.isRemoved() || layoutParams2.a.isUpdated()) {
                l2Var.d -= l2Var.f.r.e(view);
            }
            l2Var.b = Integer.MIN_VALUE;
            z0(viewF, s1Var);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void l0(int i, int i2) {
        b1(i, i2, 8);
    }

    public final void l1() {
        if (this.t == 1 || !d1()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void m(String str) {
        if (this.F == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void m0(int i, int i2) {
        b1(i, i2, 2);
    }

    public final int m1(int i, s1 s1Var, z1 z1Var) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        h1(i, z1Var);
        k0 k0Var = this.v;
        int iS0 = S0(s1Var, k0Var, z1Var);
        if (k0Var.b >= iS0) {
            i = i < 0 ? -iS0 : iS0;
        }
        this.r.r(-i);
        this.D = this.x;
        k0Var.b = 0;
        i1(s1Var, k0Var);
        return i;
    }

    public final void n1(int i) {
        k0 k0Var = this.v;
        k0Var.e = i;
        k0Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean o() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void o0(RecyclerView recyclerView, int i, int i2) {
        b1(i, i2, 4);
    }

    public final void o1(int i, z1 z1Var) {
        int iN;
        int iN2;
        int i2;
        k0 k0Var = this.v;
        boolean z = false;
        k0Var.b = 0;
        k0Var.c = i;
        p0 p0Var = this.e;
        androidx.emoji2.text.g gVar = this.r;
        if (p0Var == null || !p0Var.e || (i2 = z1Var.a) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iN = gVar.n();
                iN2 = 0;
            } else {
                iN2 = gVar.n();
                iN = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.h) {
            k0Var.g = gVar.h() + iN;
            k0Var.f = -iN2;
        } else {
            k0Var.f = gVar.m() - iN2;
            k0Var.g = gVar.i() + iN;
        }
        k0Var.h = false;
        k0Var.a = true;
        if (gVar.k() == 0 && gVar.h() == 0) {
            z = true;
        }
        k0Var.i = z;
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean p() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void p0(s1 s1Var, z1 z1Var) {
        f1(s1Var, z1Var, true);
    }

    public final void p1(l2 l2Var, int i, int i2) {
        int i3 = l2Var.d;
        int i4 = l2Var.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = l2Var.c;
            if (i5 == Integer.MIN_VALUE) {
                l2Var.a();
                i5 = l2Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = l2Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) l2Var.a.get(0);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            l2Var.b = l2Var.f.r.g(view);
            layoutParams.getClass();
            i6 = l2Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean q(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void q0(z1 z1Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // androidx.recyclerview.widget.l1
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.F = savedState;
            if (this.z != -1) {
                savedState.a = -1;
                savedState.b = -1;
                savedState.d = null;
                savedState.c = 0;
                savedState.e = 0;
                savedState.f = null;
                savedState.g = null;
            }
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void s(int i, int i2, z1 z1Var, androidx.compose.runtime.changelist.m0 m0Var) {
        k0 k0Var;
        int iF;
        if (this.t != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        h1(i, z1Var);
        int[] iArr = this.J;
        int i3 = this.p;
        if (iArr == null || iArr.length < i3) {
            this.J = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            k0Var = this.v;
            if (i4 >= i3) {
                break;
            }
            int i6 = k0Var.d;
            l2[] l2VarArr = this.q;
            if (i6 == -1) {
                int i7 = k0Var.f;
                iF = i7 - l2VarArr[i4].h(i7);
            } else {
                iF = l2VarArr[i4].f(k0Var.g) - k0Var.g;
            }
            if (iF >= 0) {
                this.J[i5] = iF;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = k0Var.c;
            if (i9 < 0 || i9 >= z1Var.b()) {
                return;
            }
            m0Var.b(k0Var.c, this.J[i8]);
            k0Var.c += k0Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final Parcelable s0() {
        int iH;
        int iM;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.c = savedState.c;
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            savedState2.d = savedState.d;
            savedState2.e = savedState.e;
            savedState2.f = savedState.f;
            savedState2.h = savedState.h;
            savedState2.i = savedState.i;
            savedState2.j = savedState.j;
            savedState2.g = savedState.g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.h = this.w;
        savedState3.i = this.D;
        savedState3.j = this.E;
        j2 j2Var = this.B;
        if (j2Var == null || (iArr = j2Var.a) == null) {
            savedState3.e = 0;
        } else {
            savedState3.f = iArr;
            savedState3.e = iArr.length;
            savedState3.g = j2Var.b;
        }
        if (G() <= 0) {
            savedState3.a = -1;
            savedState3.b = -1;
            savedState3.c = 0;
            return savedState3;
        }
        savedState3.a = this.D ? Y0() : X0();
        View viewT0 = this.x ? T0(true) : U0(true);
        savedState3.b = viewT0 != null ? l1.R(viewT0) : -1;
        int i = this.p;
        savedState3.c = i;
        savedState3.d = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            androidx.emoji2.text.g gVar = this.r;
            l2[] l2VarArr = this.q;
            if (z) {
                iH = l2VarArr[i2].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iM = gVar.i();
                    iH -= iM;
                }
            } else {
                iH = l2VarArr[i2].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iM = gVar.m();
                    iH -= iM;
                }
            }
            savedState3.d[i2] = iH;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void t0(int i) {
        if (i == 0) {
            Q0();
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final int u(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return c.d(z1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int v(z1 z1Var) {
        return R0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int w(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return c.f(z1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int x(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return c.d(z1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int y(z1 z1Var) {
        return R0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int z(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return c.f(z1Var, this.r, U0(z), T0(z), this, this.I);
    }
}
