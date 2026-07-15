package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.s;
import androidx.compose.foundation.lazy.grid.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.u0;
import androidx.recyclerview.widget.x1;
import androidx.recyclerview.widget.z1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends l1 implements a, x1 {
    public static final Rect V = new Rect();
    public final f A;
    public androidx.emoji2.text.g B;
    public androidx.emoji2.text.g C;
    public SavedState D;
    public int E;
    public int F;
    public int G;
    public int H;
    public final SparseArray I;
    public final Context J;
    public View K;
    public int L;
    public final y N;
    public int p;
    public final int q;
    public final int r;
    public boolean t;
    public boolean u;
    public s1 x;
    public z1 y;
    public h z;
    public final int s = -1;
    public List v = new ArrayList();
    public final d w = new d(this);

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes3.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new g();
        public float e;
        public float f;
        public int g;
        public float h;
        public int i;
        public int j;
        public int k;
        public int l;
        public boolean m;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = BitmapDescriptorFactory.HUE_RED;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final void D(int i) {
            this.j = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int E0() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float G() {
            return this.e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int H0() {
            return this.j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float K() {
            return this.h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int L0() {
            return this.l;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean O() {
            return this.m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int S() {
            return this.k;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int g() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int j0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int l0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float m() {
            return this.f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int r() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final void setMinWidth(int i) {
            this.i = i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.e);
            parcel.writeFloat(this.f);
            parcel.writeInt(this.g);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int y() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes3.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();
        public int a;
        public int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.a);
            sb.append(", mAnchorOffset=");
            return s.u(sb, this.b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        f fVar = new f(this);
        this.A = fVar;
        this.E = -1;
        this.F = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.I = new SparseArray();
        this.L = -1;
        this.N = new y();
        k1 k1VarS = l1.S(context, attributeSet, i, i2);
        int i3 = k1VarS.a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (k1VarS.c) {
                    g1(3);
                } else {
                    g1(2);
                }
            }
        } else if (k1VarS.c) {
            g1(1);
        } else {
            g1(0);
        }
        int i4 = this.q;
        if (i4 != 1) {
            if (i4 == 0) {
                w0();
                this.v.clear();
                f.b(fVar);
                fVar.d = 0;
            }
            this.q = 1;
            this.B = null;
            this.C = null;
            B0();
        }
        if (this.r != 4) {
            w0();
            this.v.clear();
            f.b(fVar);
            fVar.d = 0;
            this.r = 4;
            B0();
        }
        this.J = context;
    }

    public static boolean X(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.l1
    public final RecyclerView.LayoutParams C() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.e = BitmapDescriptorFactory.HUE_RED;
        layoutParams.f = 1.0f;
        layoutParams.g = -1;
        layoutParams.h = -1.0f;
        layoutParams.k = 16777215;
        layoutParams.l = 16777215;
        return layoutParams;
    }

    @Override // androidx.recyclerview.widget.l1
    public final int C0(int i, s1 s1Var, z1 z1Var) {
        if (!k() || this.q == 0) {
            int iD1 = d1(i, s1Var, z1Var);
            this.I.clear();
            return iD1;
        }
        int iE1 = e1(i);
        this.A.d += iE1;
        this.C.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final RecyclerView.LayoutParams D(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void D0(int i) {
        this.E = i;
        this.F = Integer.MIN_VALUE;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.l1
    public final int E0(int i, s1 s1Var, z1 z1Var) {
        if (k() || (this.q == 0 && !k())) {
            int iD1 = d1(i, s1Var, z1Var);
            this.I.clear();
            return iD1;
        }
        int iE1 = e1(i);
        this.A.d += iE1;
        this.C.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void N0(RecyclerView recyclerView, int i) {
        p0 p0Var = new p0(recyclerView.getContext());
        p0Var.a = i;
        O0(p0Var);
    }

    public final int Q0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        int iB = z1Var.b();
        T0();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (z1Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        return Math.min(this.B.n(), this.B.d(viewX0) - this.B.g(viewV0));
    }

    public final int R0(z1 z1Var) {
        if (G() == 0) {
            return 0;
        }
        int iB = z1Var.b();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (z1Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        int iR = l1.R(viewV0);
        int iR2 = l1.R(viewX0);
        int iAbs = Math.abs(this.B.d(viewX0) - this.B.g(viewV0));
        int i = this.w.c[iR];
        if (i == 0 || i == -1) {
            return 0;
        }
        return Math.round((i * (iAbs / ((r3[iR2] - i) + 1))) + (this.B.m() - this.B.g(viewV0)));
    }

    public final int S0(z1 z1Var) {
        if (G() != 0) {
            int iB = z1Var.b();
            View viewV0 = V0(iB);
            View viewX0 = X0(iB);
            if (z1Var.b() != 0 && viewV0 != null && viewX0 != null) {
                View viewZ0 = Z0(0, G());
                int iR = viewZ0 == null ? -1 : l1.R(viewZ0);
                return (int) ((Math.abs(this.B.d(viewX0) - this.B.g(viewV0)) / (((Z0(G() - 1, -1) != null ? l1.R(r4) : -1) - iR) + 1)) * z1Var.b());
            }
        }
        return 0;
    }

    public final void T0() {
        if (this.B != null) {
            return;
        }
        boolean zK = k();
        int i = this.q;
        if (zK) {
            if (i == 0) {
                this.B = new t0(this);
                this.C = new u0(this);
                return;
            } else {
                this.B = new u0(this);
                this.C = new t0(this);
                return;
            }
        }
        if (i == 0) {
            this.B = new u0(this);
            this.C = new t0(this);
        } else {
            this.B = new t0(this);
            this.C = new u0(this);
        }
    }

    public final int U0(s1 s1Var, z1 z1Var, h hVar) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        d dVar;
        float f;
        int i7;
        Rect rect;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        Rect rect2;
        int i15 = hVar.f;
        if (i15 != Integer.MIN_VALUE) {
            int i16 = hVar.a;
            if (i16 < 0) {
                hVar.f = i15 + i16;
            }
            f1(s1Var, hVar);
        }
        int i17 = hVar.a;
        boolean zK = k();
        int i18 = i17;
        int i19 = 0;
        while (true) {
            if (i18 <= 0 && !this.z.b) {
                break;
            }
            List list = this.v;
            int i20 = hVar.d;
            if (i20 < 0 || i20 >= z1Var.b() || (i = hVar.c) < 0 || i >= list.size()) {
                break;
            }
            b bVar = (b) this.v.get(hVar.c);
            hVar.d = bVar.o;
            boolean zK2 = k();
            f fVar = this.A;
            Rect rect3 = V;
            d dVar2 = this.w;
            if (zK2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i21 = this.n;
                int i22 = hVar.e;
                if (hVar.h == -1) {
                    i22 -= bVar.g;
                }
                int i23 = i22;
                int i24 = hVar.d;
                float f2 = fVar.d;
                float f3 = paddingLeft - f2;
                float measuredWidth = (i21 - paddingRight) - f2;
                float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                int i25 = bVar.h;
                int i26 = i24;
                int i27 = 0;
                while (i26 < i24 + i25) {
                    int i28 = i25;
                    View viewD = d(i26);
                    if (viewD == null) {
                        i11 = i17;
                        z2 = zK;
                        i12 = i28;
                        i14 = i24;
                        i13 = i26;
                        rect2 = rect3;
                    } else {
                        i11 = i17;
                        z2 = zK;
                        if (hVar.h == 1) {
                            n(rect3, viewD);
                            l(viewD, -1, false);
                        } else {
                            n(rect3, viewD);
                            int i29 = i27;
                            l(viewD, i29, false);
                            i27 = i29 + 1;
                        }
                        float f4 = measuredWidth;
                        long j = dVar2.d[i26];
                        int i30 = (int) j;
                        int i31 = (int) (j >> 32);
                        if (h1(viewD, i30, i31, (LayoutParams) viewD.getLayoutParams())) {
                            viewD.measure(i30, i31);
                        }
                        float f5 = f3 + ((ViewGroup.MarginLayoutParams) r6).leftMargin + ((RecyclerView.LayoutParams) viewD.getLayoutParams()).b.left;
                        float f6 = f4 - (((ViewGroup.MarginLayoutParams) r6).rightMargin + ((RecyclerView.LayoutParams) viewD.getLayoutParams()).b.right);
                        int i32 = i23 + ((RecyclerView.LayoutParams) viewD.getLayoutParams()).b.top;
                        boolean z3 = this.t;
                        i12 = i28;
                        d dVar3 = this.w;
                        if (z3) {
                            int iRound = Math.round(f6) - viewD.getMeasuredWidth();
                            Rect rect4 = rect3;
                            int iRound2 = Math.round(f6);
                            int measuredHeight = viewD.getMeasuredHeight() + i32;
                            i13 = i26;
                            i14 = i24;
                            rect2 = rect4;
                            dVar3.o(viewD, bVar, iRound, i32, iRound2, measuredHeight);
                        } else {
                            i13 = i26;
                            i14 = i24;
                            rect2 = rect3;
                            dVar3.o(viewD, bVar, Math.round(f5), i32, viewD.getMeasuredWidth() + Math.round(f5), viewD.getMeasuredHeight() + i32);
                        }
                        float measuredWidth2 = viewD.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r6).rightMargin + ((RecyclerView.LayoutParams) viewD.getLayoutParams()).b.right + fMax + f5;
                        measuredWidth = f6 - (((viewD.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r6).leftMargin) + ((RecyclerView.LayoutParams) viewD.getLayoutParams()).b.left) + fMax);
                        f3 = measuredWidth2;
                    }
                    i26 = i13 + 1;
                    i24 = i14;
                    i17 = i11;
                    zK = z2;
                    i25 = i12;
                    rect3 = rect2;
                }
                i2 = i17;
                z = zK;
                hVar.c += this.z.h;
                i6 = bVar.g;
                i5 = i18;
            } else {
                i2 = i17;
                z = zK;
                Rect rect5 = rect3;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i33 = this.o;
                int i34 = hVar.e;
                if (hVar.h == -1) {
                    int i35 = bVar.g;
                    i4 = i34 + i35;
                    i3 = i34 - i35;
                } else {
                    i3 = i34;
                    i4 = i3;
                }
                int i36 = hVar.d;
                float f7 = i33 - paddingBottom;
                float f8 = fVar.d;
                float measuredHeight2 = paddingTop - f8;
                float f9 = f7 - f8;
                float fMax2 = Math.max(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                int i37 = bVar.h;
                float measuredHeight3 = f9;
                int i38 = i36;
                int i39 = 0;
                while (i38 < i36 + i37) {
                    int i40 = i37;
                    View viewD2 = d(i38);
                    if (viewD2 == null) {
                        dVar = dVar2;
                        i7 = i18;
                        i8 = i36;
                        i9 = i38;
                        rect = rect5;
                        i10 = i40;
                    } else {
                        dVar = dVar2;
                        float f10 = measuredHeight2;
                        long j2 = dVar2.d[i38];
                        int i41 = (int) j2;
                        int i42 = (int) (j2 >> 32);
                        if (h1(viewD2, i41, i42, (LayoutParams) viewD2.getLayoutParams())) {
                            viewD2.measure(i41, i42);
                        }
                        float f11 = f10 + ((ViewGroup.MarginLayoutParams) r5).topMargin + ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.top;
                        float f12 = measuredHeight3 - (((ViewGroup.MarginLayoutParams) r5).rightMargin + ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.bottom);
                        if (hVar.h == 1) {
                            rect = rect5;
                            n(rect, viewD2);
                            f = f12;
                            i7 = i18;
                            l(viewD2, -1, false);
                        } else {
                            f = f12;
                            i7 = i18;
                            rect = rect5;
                            n(rect, viewD2);
                            l(viewD2, i39, false);
                            i39++;
                        }
                        int i43 = i3 + ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.left;
                        int i44 = i4 - ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.right;
                        boolean z4 = this.t;
                        boolean z5 = this.u;
                        i8 = i36;
                        d dVar4 = this.w;
                        if (!z4) {
                            i9 = i38;
                            i10 = i40;
                            if (z5) {
                                dVar4.p(viewD2, bVar, z4, i43, Math.round(f) - viewD2.getMeasuredHeight(), viewD2.getMeasuredWidth() + i43, Math.round(f));
                            } else {
                                dVar4.p(viewD2, bVar, z4, i43, Math.round(f11), viewD2.getMeasuredWidth() + i43, viewD2.getMeasuredHeight() + Math.round(f11));
                            }
                        } else if (z5) {
                            i9 = i38;
                            i10 = i40;
                            dVar4.p(viewD2, bVar, z4, i44 - viewD2.getMeasuredWidth(), Math.round(f) - viewD2.getMeasuredHeight(), i44, Math.round(f));
                        } else {
                            i9 = i38;
                            i10 = i40;
                            dVar4.p(viewD2, bVar, z4, i44 - viewD2.getMeasuredWidth(), Math.round(f11), i44, viewD2.getMeasuredHeight() + Math.round(f11));
                        }
                        measuredHeight3 = f - (((viewD2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).bottomMargin) + ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.top) + fMax2);
                        measuredHeight2 = viewD2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).topMargin + ((RecyclerView.LayoutParams) viewD2.getLayoutParams()).b.bottom + fMax2 + f11;
                    }
                    i38 = i9 + 1;
                    i18 = i7;
                    i36 = i8;
                    i37 = i10;
                    rect5 = rect;
                    dVar2 = dVar;
                }
                i5 = i18;
                hVar.c += this.z.h;
                i6 = bVar.g;
            }
            i19 += i6;
            if (z || !this.t) {
                hVar.e += bVar.g * hVar.h;
            } else {
                hVar.e -= bVar.g * hVar.h;
            }
            i18 = i5 - bVar.g;
            i17 = i2;
            zK = z;
        }
        int i45 = i17;
        int i46 = hVar.a - i19;
        hVar.a = i46;
        int i47 = hVar.f;
        if (i47 != Integer.MIN_VALUE) {
            int i48 = i47 + i19;
            hVar.f = i48;
            if (i46 < 0) {
                hVar.f = i48 + i46;
            }
            f1(s1Var, hVar);
        }
        return i45 - hVar.a;
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean V() {
        return true;
    }

    public final View V0(int i) {
        View viewA1 = a1(0, G(), i);
        if (viewA1 == null) {
            return null;
        }
        int i2 = this.w.c[l1.R(viewA1)];
        if (i2 == -1) {
            return null;
        }
        return W0(viewA1, (b) this.v.get(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View W0(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.k()
            int r7 = r7.h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.F(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.t
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.emoji2.text.g r3 = r5.B
            int r3 = r3.d(r6)
            androidx.emoji2.text.g r4 = r5.B
            int r4 = r4.d(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.emoji2.text.g r3 = r5.B
            int r3 = r3.g(r6)
            androidx.emoji2.text.g r4 = r5.B
            int r4 = r4.g(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.W0(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    public final View X0(int i) {
        View viewA1 = a1(G() - 1, -1, i);
        if (viewA1 == null) {
            return null;
        }
        return Y0(viewA1, (b) this.v.get(this.w.c[l1.R(viewA1)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View Y0(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.k()
            int r1 = r5.G()
            int r1 = r1 + (-2)
            int r2 = r5.G()
            int r7 = r7.h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.F(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.t
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.emoji2.text.g r3 = r5.B
            int r3 = r3.g(r6)
            androidx.emoji2.text.g r4 = r5.B
            int r4 = r4.g(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.emoji2.text.g r3 = r5.B
            int r3 = r3.d(r6)
            androidx.emoji2.text.g r4 = r5.B
            int r4 = r4.d(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.Y0(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    public final View Z0(int i, int i2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View viewF = F(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.n - getPaddingRight();
            int paddingBottom = this.o - getPaddingBottom();
            int iL = l1.L(viewF) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) viewF.getLayoutParams())).leftMargin;
            int iP = l1.P(viewF) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) viewF.getLayoutParams())).topMargin;
            int iO = l1.O(viewF) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) viewF.getLayoutParams())).rightMargin;
            int iJ = l1.J(viewF) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) viewF.getLayoutParams())).bottomMargin;
            boolean z = iL >= paddingRight || iO >= paddingLeft;
            boolean z2 = iP >= paddingBottom || iJ >= paddingTop;
            if (z && z2) {
                return viewF;
            }
            i += i3;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.x1
    public final PointF a(int i) {
        View viewF;
        if (G() == 0 || (viewF = F(0)) == null) {
            return null;
        }
        int i2 = i < l1.R(viewF) ? -1 : 1;
        return k() ? new PointF(BitmapDescriptorFactory.HUE_RED, i2) : new PointF(i2, BitmapDescriptorFactory.HUE_RED);
    }

    public final View a1(int i, int i2, int i3) {
        int iR;
        T0();
        if (this.z == null) {
            h hVar = new h();
            hVar.h = 1;
            this.z = hVar;
        }
        int iM = this.B.m();
        int i4 = this.B.i();
        int i5 = i2 <= i ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewF = F(i);
            if (viewF != null && (iR = l1.R(viewF)) >= 0 && iR < i3) {
                if (((RecyclerView.LayoutParams) viewF.getLayoutParams()).a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewF;
                    }
                } else {
                    if (this.B.g(viewF) >= iM && this.B.d(viewF) <= i4) {
                        return viewF;
                    }
                    if (view == null) {
                        view = viewF;
                    }
                }
            }
            i += i5;
        }
        return view != null ? view : view2;
    }

    @Override // com.google.android.flexbox.a
    public final void b(View view, int i, int i2, b bVar) {
        n(V, view);
        if (k()) {
            int i3 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.left + ((RecyclerView.LayoutParams) view.getLayoutParams()).b.right;
            bVar.e += i3;
            bVar.f += i3;
        } else {
            int i4 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.top + ((RecyclerView.LayoutParams) view.getLayoutParams()).b.bottom;
            bVar.e += i4;
            bVar.f += i4;
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void b0() {
        w0();
    }

    public final int b1(int i, s1 s1Var, z1 z1Var, boolean z) {
        int iD1;
        int i2;
        if (k() || !this.t) {
            int i3 = this.B.i() - i;
            if (i3 <= 0) {
                return 0;
            }
            iD1 = -d1(-i3, s1Var, z1Var);
        } else {
            int iM = i - this.B.m();
            if (iM <= 0) {
                return 0;
            }
            iD1 = d1(iM, s1Var, z1Var);
        }
        int i4 = i + iD1;
        if (!z || (i2 = this.B.i() - i4) <= 0) {
            return iD1;
        }
        this.B.r(i2);
        return i2 + iD1;
    }

    @Override // com.google.android.flexbox.a
    public final int c(int i, int i2, int i3) {
        return l1.H(this.n, this.l, i2, i3, o());
    }

    @Override // androidx.recyclerview.widget.l1
    public final void c0(RecyclerView recyclerView) {
        this.K = (View) recyclerView.getParent();
    }

    public final int c1(int i, s1 s1Var, z1 z1Var, boolean z) {
        int iD1;
        int iM;
        if (k() || !this.t) {
            int iM2 = i - this.B.m();
            if (iM2 <= 0) {
                return 0;
            }
            iD1 = -d1(iM2, s1Var, z1Var);
        } else {
            int i2 = this.B.i() - i;
            if (i2 <= 0) {
                return 0;
            }
            iD1 = d1(-i2, s1Var, z1Var);
        }
        int i3 = i + iD1;
        if (!z || (iM = i3 - this.B.m()) <= 0) {
            return iD1;
        }
        this.B.r(-iM);
        return iD1 - iM;
    }

    @Override // com.google.android.flexbox.a
    public final View d(int i) {
        View view = (View) this.I.get(i);
        return view != null ? view : this.x.d(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d1(int r20, androidx.recyclerview.widget.s1 r21, androidx.recyclerview.widget.z1 r22) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.d1(int, androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1):int");
    }

    @Override // com.google.android.flexbox.a
    public final int e(int i, int i2, int i3) {
        return l1.H(this.o, this.m, i2, i3, p());
    }

    public final int e1(int i) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        T0();
        boolean zK = k();
        View view = this.K;
        int width = zK ? view.getWidth() : view.getHeight();
        int i2 = zK ? this.n : this.o;
        int layoutDirection = this.b.getLayoutDirection();
        f fVar = this.A;
        if (layoutDirection == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((i2 + fVar.d) - width, iAbs);
            }
            int i3 = fVar.d;
            if (i3 + i > 0) {
                return -i3;
            }
        } else {
            if (i > 0) {
                return Math.min((i2 - fVar.d) - width, i);
            }
            int i4 = fVar.d;
            if (i4 + i < 0) {
                return -i4;
            }
        }
        return i;
    }

    @Override // com.google.android.flexbox.a
    public final int f(View view) {
        int i;
        int i2;
        if (k()) {
            i = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.top;
            i2 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.bottom;
        } else {
            i = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.left;
            i2 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.right;
        }
        return i + i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f1(androidx.recyclerview.widget.s1 r10, com.google.android.flexbox.h r11) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.f1(androidx.recyclerview.widget.s1, com.google.android.flexbox.h):void");
    }

    public final void g1(int i) {
        if (this.p != i) {
            w0();
            this.p = i;
            this.B = null;
            this.C = null;
            this.v.clear();
            f fVar = this.A;
            f.b(fVar);
            fVar.d = 0;
            B0();
        }
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignItems() {
        return this.r;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexDirection() {
        return this.p;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexItemCount() {
        return this.y.b();
    }

    @Override // com.google.android.flexbox.a
    public final List getFlexLinesInternal() {
        return this.v;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexWrap() {
        return this.q;
    }

    @Override // com.google.android.flexbox.a
    public final int getLargestMainSize() {
        if (this.v.size() == 0) {
            return 0;
        }
        int size = this.v.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, ((b) this.v.get(i)).e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public final int getMaxLine() {
        return this.s;
    }

    @Override // com.google.android.flexbox.a
    public final int getSumOfCrossSize() {
        int size = this.v.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((b) this.v.get(i2)).g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.a
    public final View h(int i) {
        return d(i);
    }

    public final boolean h1(View view, int i, int i2, LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && this.h && X(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && X(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    @Override // com.google.android.flexbox.a
    public final void i(int i, View view) {
        this.I.put(i, view);
    }

    public final void i1(int i) {
        View viewZ0 = Z0(G() - 1, -1);
        if (i >= (viewZ0 != null ? l1.R(viewZ0) : -1)) {
            return;
        }
        int iG = G();
        d dVar = this.w;
        dVar.j(iG);
        dVar.k(iG);
        dVar.i(iG);
        if (i >= dVar.c.length) {
            return;
        }
        this.L = i;
        View viewF = F(0);
        if (viewF == null) {
            return;
        }
        this.E = l1.R(viewF);
        if (k() || !this.t) {
            this.F = this.B.g(viewF) - this.B.m();
        } else {
            this.F = this.B.j() + this.B.d(viewF);
        }
    }

    @Override // com.google.android.flexbox.a
    public final int j(View view, int i, int i2) {
        int i3;
        int i4;
        if (k()) {
            i3 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.left;
            i4 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.right;
        } else {
            i3 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.top;
            i4 = ((RecyclerView.LayoutParams) view.getLayoutParams()).b.bottom;
        }
        return i3 + i4;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void j0(int i, int i2) {
        i1(i);
    }

    public final void j1(f fVar, boolean z, boolean z2) {
        int i;
        if (z2) {
            int i2 = k() ? this.m : this.l;
            this.z.b = i2 == 0 || i2 == Integer.MIN_VALUE;
        } else {
            this.z.b = false;
        }
        if (k() || !this.t) {
            this.z.a = this.B.i() - fVar.c;
        } else {
            this.z.a = fVar.c - getPaddingRight();
        }
        h hVar = this.z;
        hVar.d = fVar.a;
        hVar.h = 1;
        hVar.e = fVar.c;
        hVar.f = Integer.MIN_VALUE;
        hVar.c = fVar.b;
        if (!z || this.v.size() <= 1 || (i = fVar.b) < 0 || i >= this.v.size() - 1) {
            return;
        }
        b bVar = (b) this.v.get(fVar.b);
        h hVar2 = this.z;
        hVar2.c++;
        hVar2.d += bVar.h;
    }

    @Override // com.google.android.flexbox.a
    public final boolean k() {
        int i = this.p;
        return i == 0 || i == 1;
    }

    public final void k1(f fVar, boolean z, boolean z2) {
        if (z2) {
            int i = k() ? this.m : this.l;
            this.z.b = i == 0 || i == Integer.MIN_VALUE;
        } else {
            this.z.b = false;
        }
        if (k() || !this.t) {
            this.z.a = fVar.c - this.B.m();
        } else {
            this.z.a = (this.K.getWidth() - fVar.c) - this.B.m();
        }
        h hVar = this.z;
        hVar.d = fVar.a;
        hVar.h = -1;
        hVar.e = fVar.c;
        hVar.f = Integer.MIN_VALUE;
        int i2 = fVar.b;
        hVar.c = i2;
        if (!z || i2 <= 0) {
            return;
        }
        int size = this.v.size();
        int i3 = fVar.b;
        if (size > i3) {
            b bVar = (b) this.v.get(i3);
            h hVar2 = this.z;
            hVar2.c--;
            hVar2.d -= bVar.h;
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final void l0(int i, int i2) {
        i1(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.l1
    public final void m0(int i, int i2) {
        i1(i);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void n0(int i) {
        i1(i);
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean o() {
        if (this.q == 0) {
            return k();
        }
        if (!k()) {
            return true;
        }
        int i = this.n;
        View view = this.K;
        return i > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void o0(RecyclerView recyclerView, int i, int i2) {
        i1(i);
        i1(i);
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean p() {
        if (this.q == 0) {
            return !k();
        }
        if (!k()) {
            int i = this.o;
            View view = this.K;
            if (i <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    @Override // androidx.recyclerview.widget.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p0(androidx.recyclerview.widget.s1 r22, androidx.recyclerview.widget.z1 r23) {
        /*
            Method dump skipped, instruction units count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.p0(androidx.recyclerview.widget.s1, androidx.recyclerview.widget.z1):void");
    }

    @Override // androidx.recyclerview.widget.l1
    public final boolean q(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.l1
    public final void q0(z1 z1Var) {
        this.D = null;
        this.E = -1;
        this.F = Integer.MIN_VALUE;
        this.L = -1;
        f.b(this.A);
        this.I.clear();
    }

    @Override // androidx.recyclerview.widget.l1
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.D = (SavedState) parcelable;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public final Parcelable s0() {
        SavedState savedState = this.D;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (G() <= 0) {
            savedState3.a = -1;
            return savedState3;
        }
        View viewF = F(0);
        savedState3.a = l1.R(viewF);
        savedState3.b = this.B.g(viewF) - this.B.m();
        return savedState3;
    }

    @Override // com.google.android.flexbox.a
    public final void setFlexLines(List list) {
        this.v = list;
    }

    @Override // androidx.recyclerview.widget.l1
    public final int u(z1 z1Var) {
        return Q0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int v(z1 z1Var) {
        return R0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int w(z1 z1Var) {
        return S0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int x(z1 z1Var) {
        return Q0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int y(z1 z1Var) {
        return R0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final int z(z1 z1Var) {
        return S0(z1Var);
    }

    @Override // androidx.recyclerview.widget.l1
    public final void d0(RecyclerView recyclerView) {
    }

    @Override // com.google.android.flexbox.a
    public final void g(b bVar) {
    }
}
