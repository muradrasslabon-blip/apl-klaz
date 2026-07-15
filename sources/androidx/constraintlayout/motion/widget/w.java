package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public float a = Float.NaN;
    public float b = Float.NaN;
    public int c = -1;
    public int d = -1;
    public final /* synthetic */ MotionLayout e;

    public w(MotionLayout motionLayout) {
        this.e = motionLayout;
    }

    public final void a() {
        float f;
        androidx.camera.camera2.pipe.p pVar;
        int i = this.c;
        MotionLayout motionLayout = this.e;
        if (i != -1 || this.d != -1) {
            int i2 = this.d;
            if (i == -1) {
                if (motionLayout.isAttachedToWindow()) {
                    u uVar = motionLayout.F1;
                    HashMap map = motionLayout.A;
                    c0 c0Var = motionLayout.q;
                    if (c0Var != null && (pVar = c0Var.b) != null) {
                        int i3 = motionLayout.v;
                        androidx.constraintlayout.widget.t tVar = (androidx.constraintlayout.widget.t) ((SparseArray) pVar.c).get(i2);
                        if (tVar == null) {
                            i3 = i2;
                        } else {
                            ArrayList arrayList = tVar.b;
                            int i4 = tVar.c;
                            if (i4 != i3) {
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (i3 == ((androidx.constraintlayout.widget.u) it.next()).e) {
                                            break;
                                        }
                                    } else {
                                        i3 = i4;
                                        break;
                                    }
                                }
                            }
                        }
                        if (i3 != -1) {
                            i2 = i3;
                        }
                    }
                    int i5 = motionLayout.v;
                    if (i5 != i2) {
                        if (motionLayout.u == i2) {
                            motionLayout.s(BitmapDescriptorFactory.HUE_RED);
                        } else {
                            float f2 = 1.0f;
                            if (motionLayout.w == i2) {
                                motionLayout.s(1.0f);
                            } else {
                                motionLayout.w = i2;
                                if (i5 != -1) {
                                    motionLayout.setTransition(i5, i2);
                                    motionLayout.s(1.0f);
                                    motionLayout.E = BitmapDescriptorFactory.HUE_RED;
                                    motionLayout.s(1.0f);
                                    motionLayout.B1 = null;
                                } else {
                                    motionLayout.N = false;
                                    motionLayout.G = 1.0f;
                                    motionLayout.D = BitmapDescriptorFactory.HUE_RED;
                                    motionLayout.E = BitmapDescriptorFactory.HUE_RED;
                                    motionLayout.F = motionLayout.getNanoTime();
                                    motionLayout.B = motionLayout.getNanoTime();
                                    motionLayout.H = false;
                                    motionLayout.r = null;
                                    motionLayout.C = motionLayout.q.c() / 1000.0f;
                                    motionLayout.u = -1;
                                    motionLayout.q.n(-1, motionLayout.w);
                                    SparseArray sparseArray = new SparseArray();
                                    int childCount = motionLayout.getChildCount();
                                    map.clear();
                                    for (int i6 = 0; i6 < childCount; i6++) {
                                        View childAt = motionLayout.getChildAt(i6);
                                        map.put(childAt, new p(childAt));
                                        sparseArray.put(childAt.getId(), (p) map.get(childAt));
                                    }
                                    motionLayout.I = true;
                                    uVar.e(null, motionLayout.q.b(i2));
                                    motionLayout.D();
                                    uVar.a();
                                    int childCount2 = motionLayout.getChildCount();
                                    int i7 = 0;
                                    while (i7 < childCount2) {
                                        View childAt2 = motionLayout.getChildAt(i7);
                                        p pVar2 = (p) map.get(childAt2);
                                        if (pVar2 == null) {
                                            f = f2;
                                        } else {
                                            z zVar = pVar2.f;
                                            zVar.c = BitmapDescriptorFactory.HUE_RED;
                                            zVar.d = BitmapDescriptorFactory.HUE_RED;
                                            f = f2;
                                            zVar.d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                                            n nVar = pVar2.h;
                                            nVar.getClass();
                                            childAt2.getX();
                                            childAt2.getY();
                                            childAt2.getWidth();
                                            childAt2.getHeight();
                                            nVar.c = childAt2.getVisibility();
                                            nVar.e = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                                            nVar.f = childAt2.getElevation();
                                            nVar.g = childAt2.getRotation();
                                            nVar.h = childAt2.getRotationX();
                                            nVar.a = childAt2.getRotationY();
                                            nVar.i = childAt2.getScaleX();
                                            nVar.j = childAt2.getScaleY();
                                            nVar.k = childAt2.getPivotX();
                                            nVar.l = childAt2.getPivotY();
                                            nVar.m = childAt2.getTranslationX();
                                            nVar.n = childAt2.getTranslationY();
                                            nVar.o = childAt2.getTranslationZ();
                                        }
                                        i7++;
                                        f2 = f;
                                    }
                                    float f3 = f2;
                                    int width = motionLayout.getWidth();
                                    int height = motionLayout.getHeight();
                                    if (motionLayout.j1 != null) {
                                        for (int i8 = 0; i8 < childCount; i8++) {
                                            p pVar3 = (p) map.get(motionLayout.getChildAt(i8));
                                            if (pVar3 != null) {
                                                motionLayout.q.f(pVar3);
                                            }
                                        }
                                        Iterator it2 = motionLayout.j1.iterator();
                                        while (it2.hasNext()) {
                                            ((MotionHelper) it2.next()).s(motionLayout, map);
                                        }
                                        for (int i9 = 0; i9 < childCount; i9++) {
                                            p pVar4 = (p) map.get(motionLayout.getChildAt(i9));
                                            if (pVar4 != null) {
                                                pVar4.i(width, height, motionLayout.getNanoTime());
                                            }
                                        }
                                    } else {
                                        for (int i10 = 0; i10 < childCount; i10++) {
                                            p pVar5 = (p) map.get(motionLayout.getChildAt(i10));
                                            if (pVar5 != null) {
                                                motionLayout.q.f(pVar5);
                                                pVar5.i(width, height, motionLayout.getNanoTime());
                                            }
                                        }
                                    }
                                    b0 b0Var = motionLayout.q.c;
                                    float f4 = b0Var != null ? b0Var.i : 0.0f;
                                    if (f4 != BitmapDescriptorFactory.HUE_RED) {
                                        float fMin = Float.MAX_VALUE;
                                        float fMax = -3.4028235E38f;
                                        for (int i11 = 0; i11 < childCount; i11++) {
                                            z zVar2 = ((p) map.get(motionLayout.getChildAt(i11))).g;
                                            float f5 = zVar2.f + zVar2.e;
                                            fMin = Math.min(fMin, f5);
                                            fMax = Math.max(fMax, f5);
                                        }
                                        for (int i12 = 0; i12 < childCount; i12++) {
                                            p pVar6 = (p) map.get(motionLayout.getChildAt(i12));
                                            z zVar3 = pVar6.g;
                                            float f6 = zVar3.e;
                                            float f7 = zVar3.f;
                                            pVar6.n = f3 / (f3 - f4);
                                            pVar6.m = f4 - ((((f6 + f7) - fMin) * f4) / (fMax - fMin));
                                        }
                                    }
                                    motionLayout.D = BitmapDescriptorFactory.HUE_RED;
                                    motionLayout.E = BitmapDescriptorFactory.HUE_RED;
                                    motionLayout.I = true;
                                    motionLayout.invalidate();
                                }
                            }
                        }
                    }
                } else {
                    if (motionLayout.A1 == null) {
                        motionLayout.A1 = new w(motionLayout);
                    }
                    motionLayout.A1.d = i2;
                }
            } else if (i2 == -1) {
                motionLayout.setState(i, -1, -1);
            } else {
                motionLayout.setTransition(i, i2);
            }
            motionLayout.setState(y.SETUP);
        }
        boolean zIsNaN = Float.isNaN(this.b);
        float f8 = this.a;
        if (zIsNaN) {
            if (Float.isNaN(f8)) {
                return;
            }
            motionLayout.setProgress(this.a);
        } else {
            motionLayout.setProgress(f8, this.b);
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
        }
    }
}
