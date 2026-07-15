package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.f1;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    public static final Animator[] D = new Animator[0];
    public static final int[] E = {2, 1, 3, 4};
    public static final f0 F = new f0();
    public static final ThreadLocal G = new ThreadLocal();
    public long A;
    public j0 B;
    public long C;
    public final String a;
    public long b;
    public long c;
    public TimeInterpolator d;
    public final ArrayList e;
    public final ArrayList f;
    public ArrayList g;
    public ArrayList h;
    public com.google.firebase.messaging.t i;
    public com.google.firebase.messaging.t j;
    public TransitionSet k;
    public final int[] l;
    public ArrayList m;
    public ArrayList n;
    public k0[] o;
    public final ArrayList p;
    public Animator[] q;
    public int r;
    public boolean s;
    public boolean t;
    public Transition u;
    public ArrayList v;
    public ArrayList w;
    public e0 x;
    public e0 y;
    public PathMotion z;

    public Transition(Context context, AttributeSet attributeSet) {
        this.a = getClass().getName();
        this.b = -1L;
        this.c = -1L;
        this.d = null;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = null;
        this.h = null;
        this.i = new com.google.firebase.messaging.t(16);
        this.j = new com.google.firebase.messaging.t(16);
        this.k = null;
        int[] iArr = E;
        this.l = iArr;
        this.p = new ArrayList();
        this.q = D;
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = null;
        this.v = null;
        this.w = new ArrayList();
        this.z = F;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e0.a);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jF = androidx.core.content.res.a.f(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jF >= 0) {
            I(jF);
        }
        long j = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startDelay") != null ? typedArrayObtainStyledAttributes.getInt(2, -1) : -1;
        if (j > 0) {
            N(j);
        }
        int resourceId = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId > 0) {
            K(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String string = !androidx.core.content.res.a.g(xmlResourceParser, "matchOrder") ? null : typedArrayObtainStyledAttributes.getString(3);
        if (string != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            int[] iArr2 = new int[stringTokenizer.countTokens()];
            int i = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String strTrim = stringTokenizer.nextToken().trim();
                if ("id".equalsIgnoreCase(strTrim)) {
                    iArr2[i] = 3;
                } else if ("instance".equalsIgnoreCase(strTrim)) {
                    iArr2[i] = 1;
                } else if (AppMeasurementSdk.ConditionalUserProperty.NAME.equalsIgnoreCase(strTrim)) {
                    iArr2[i] = 2;
                } else if ("itemId".equalsIgnoreCase(strTrim)) {
                    iArr2[i] = 4;
                } else {
                    if (!strTrim.isEmpty()) {
                        throw new InflateException(androidx.appcompat.app.s.s("Unknown match type in matchOrder: '", strTrim, "'"));
                    }
                    int[] iArr3 = new int[iArr2.length - 1];
                    System.arraycopy(iArr2, 0, iArr3, 0, i);
                    i--;
                    iArr2 = iArr3;
                }
                i++;
            }
            if (iArr2.length == 0) {
                this.l = iArr;
            } else {
                for (int i2 = 0; i2 < iArr2.length; i2++) {
                    int i3 = iArr2[i2];
                    if (i3 < 1 || i3 > 4) {
                        com.google.gson.internal.b.n("matches contains invalid value");
                        throw null;
                    }
                    for (int i4 = 0; i4 < i2; i4++) {
                        if (iArr2[i4] == i3) {
                            com.google.gson.internal.b.n("matches contains a duplicate value");
                            throw null;
                        }
                    }
                }
                this.l = (int[]) iArr2.clone();
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void c(com.google.firebase.messaging.t tVar, View view, t0 t0Var) {
        androidx.collection.f fVar = (androidx.collection.f) tVar.a;
        androidx.collection.f fVar2 = (androidx.collection.f) tVar.d;
        SparseArray sparseArray = (SparseArray) tVar.b;
        androidx.collection.u uVar = (androidx.collection.u) tVar.c;
        fVar.put(view, t0Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String strB = ViewCompat.B(view);
        if (strB != null) {
            if (fVar2.containsKey(strB)) {
                fVar2.put(strB, null);
            } else {
                fVar2.put(strB, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (uVar.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    uVar.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) uVar.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    uVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static androidx.collection.f r() {
        ThreadLocal threadLocal = G;
        androidx.collection.f fVar = (androidx.collection.f) threadLocal.get();
        if (fVar != null) {
            return fVar;
        }
        androidx.collection.f fVar2 = new androidx.collection.f(0);
        threadLocal.set(fVar2);
        return fVar2;
    }

    public static boolean z(t0 t0Var, t0 t0Var2, String str) {
        Object obj = t0Var.a.get(str);
        Object obj2 = t0Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public final void A(Transition transition, l0 l0Var, boolean z) {
        Transition transition2 = this.u;
        if (transition2 != null) {
            transition2.A(transition, l0Var, z);
        }
        ArrayList arrayList = this.v;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.v.size();
        k0[] k0VarArr = this.o;
        if (k0VarArr == null) {
            k0VarArr = new k0[size];
        }
        this.o = null;
        k0[] k0VarArr2 = (k0[]) this.v.toArray(k0VarArr);
        for (int i = 0; i < size; i++) {
            k0 k0Var = k0VarArr2[i];
            switch (l0Var.a) {
                case 0:
                    k0Var.b(transition);
                    break;
                case 1:
                    k0Var.c(transition);
                    break;
                case 2:
                    k0Var.g(transition);
                    break;
                case 3:
                    k0Var.a();
                    break;
                default:
                    k0Var.d();
                    break;
            }
            k0VarArr2[i] = null;
        }
        this.o = k0VarArr2;
    }

    public void B(View view) {
        if (this.t) {
            return;
        }
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.q);
        this.q = D;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.q = animatorArr;
        A(this, l0.e, false);
        this.s = true;
    }

    public void C() {
        androidx.collection.f fVarR = r();
        this.A = 0L;
        int i = 0;
        while (true) {
            int size = this.w.size();
            ArrayList arrayList = this.w;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = (Animator) arrayList.get(i);
            g0 g0Var = (g0) fVarR.get(animator);
            if (animator != null && g0Var != null) {
                Animator animator2 = g0Var.f;
                long j = this.c;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.b;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.p.add(animator);
                this.A = Math.max(this.A, animator.getTotalDuration());
            }
            i++;
        }
    }

    public Transition D(k0 k0Var) {
        Transition transition;
        ArrayList arrayList = this.v;
        if (arrayList != null) {
            if (!arrayList.remove(k0Var) && (transition = this.u) != null) {
                transition.D(k0Var);
            }
            if (this.v.size() == 0) {
                this.v = null;
            }
        }
        return this;
    }

    public void E(View view) {
        this.f.remove(view);
    }

    public void F(View view) {
        if (this.s) {
            if (!this.t) {
                ArrayList arrayList = this.p;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.q);
                this.q = D;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.q = animatorArr;
                A(this, l0.f, false);
            }
            this.s = false;
        }
    }

    public void G() {
        O();
        androidx.collection.f fVarR = r();
        for (Animator animator : this.w) {
            if (fVarR.containsKey(animator)) {
                O();
                if (animator != null) {
                    animator.addListener(new f1(this, fVarR));
                    long j = this.c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new androidx.appcompat.widget.c(this, 1));
                    animator.start();
                }
            }
        }
        this.w.clear();
        m();
    }

    public void H(long j, long j2) {
        long j3 = this.A;
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.t = false;
            A(this, l0.b, z);
        }
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.q);
        this.q = D;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            h0.a(animator, Math.min(Math.max(0L, j), animator.getTotalDuration()));
            i++;
            j3 = j3;
        }
        long j4 = j3;
        this.q = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.t = true;
        }
        A(this, l0.c, z);
    }

    public void I(long j) {
        this.c = j;
    }

    public void J(e0 e0Var) {
        this.y = e0Var;
    }

    public void K(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void L(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.z = F;
        } else {
            this.z = pathMotion;
        }
    }

    public void M(e0 e0Var) {
        this.x = e0Var;
    }

    public void N(long j) {
        this.b = j;
    }

    public final void O() {
        if (this.r == 0) {
            A(this, l0.b, false);
            this.t = false;
        }
        this.r++;
    }

    public String Q(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.c != -1) {
            sb.append("dur(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(k0 k0Var) {
        if (this.v == null) {
            this.v = new ArrayList();
        }
        this.v.add(k0Var);
    }

    public void b(View view) {
        this.f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.q);
        this.q = D;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.q = animatorArr;
        A(this, l0.d, false);
    }

    public abstract void d(t0 t0Var);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.g;
        if (arrayList == null || !arrayList.contains(view)) {
            ArrayList arrayList2 = this.h;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    if (((Class) this.h.get(i)).isInstance(view)) {
                        return;
                    }
                }
            }
            if (view.getParent() instanceof ViewGroup) {
                t0 t0Var = new t0(view);
                if (z) {
                    g(t0Var);
                } else {
                    d(t0Var);
                }
                t0Var.c.add(this);
                f(t0Var);
                if (z) {
                    c(this.i, view, t0Var);
                } else {
                    c(this.j, view, t0Var);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    e(viewGroup.getChildAt(i2), z);
                }
            }
        }
    }

    public void f(t0 t0Var) {
        if (this.x != null) {
            HashMap map = t0Var.a;
            if (map.isEmpty()) {
                return;
            }
            this.x.getClass();
            String[] strArr = e0.j;
            for (int i = 0; i < 2; i++) {
                if (!map.containsKey(strArr[i])) {
                    this.x.getClass();
                    View view = t0Var.b;
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void g(t0 t0Var);

    public final void h(ViewGroup viewGroup, boolean z) {
        i(z);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                t0 t0Var = new t0(viewFindViewById);
                if (z) {
                    g(t0Var);
                } else {
                    d(t0Var);
                }
                t0Var.c.add(this);
                f(t0Var);
                if (z) {
                    c(this.i, viewFindViewById, t0Var);
                } else {
                    c(this.j, viewFindViewById, t0Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            t0 t0Var2 = new t0(view);
            if (z) {
                g(t0Var2);
            } else {
                d(t0Var2);
            }
            t0Var2.c.add(this);
            f(t0Var2);
            if (z) {
                c(this.i, view, t0Var2);
            } else {
                c(this.j, view, t0Var2);
            }
        }
    }

    public final void i(boolean z) {
        if (z) {
            ((androidx.collection.f) this.i.a).clear();
            ((SparseArray) this.i.b).clear();
            ((androidx.collection.u) this.i.c).a();
        } else {
            ((androidx.collection.f) this.j.a).clear();
            ((SparseArray) this.j.b).clear();
            ((androidx.collection.u) this.j.c).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.w = new ArrayList();
            transition.i = new com.google.firebase.messaging.t(16);
            transition.j = new com.google.firebase.messaging.t(16);
            transition.m = null;
            transition.n = null;
            transition.B = null;
            transition.u = this;
            transition.v = null;
            return transition;
        } catch (CloneNotSupportedException e) {
            retrofit2.q0.f(e);
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, t0 t0Var, t0 t0Var2) {
        return null;
    }

    public void l(ViewGroup viewGroup, com.google.firebase.messaging.t tVar, com.google.firebase.messaging.t tVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        int i;
        boolean z;
        int i2;
        View view;
        t0 t0Var;
        Animator animator;
        t0 t0Var2;
        androidx.collection.f fVarR = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = q().B != null;
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            t0 t0Var3 = (t0) arrayList.get(i3);
            t0 t0Var4 = (t0) arrayList2.get(i3);
            if (t0Var3 != null && !t0Var3.c.contains(this)) {
                t0Var3 = null;
            }
            if (t0Var4 != null && !t0Var4.c.contains(this)) {
                t0Var4 = null;
            }
            if (!(t0Var3 == null && t0Var4 == null) && ((t0Var3 == null || t0Var4 == null || x(t0Var3, t0Var4)) && (animatorK = k(viewGroup, t0Var3, t0Var4)) != null)) {
                String str = this.a;
                if (t0Var4 != null) {
                    View view2 = t0Var4.b;
                    i = size;
                    String[] strArrS = s();
                    z = z2;
                    if (strArrS != null && strArrS.length > 0) {
                        t0Var2 = new t0(view2);
                        i2 = i3;
                        t0 t0Var5 = (t0) ((androidx.collection.f) tVar2.a).get(view2);
                        if (t0Var5 != null) {
                            int i4 = 0;
                            while (i4 < strArrS.length) {
                                String str2 = strArrS[i4];
                                t0Var2.a.put(str2, t0Var5.a.get(str2));
                                i4++;
                                strArrS = strArrS;
                            }
                        }
                        int i5 = fVarR.c;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            g0 g0Var = (g0) fVarR.get((Animator) fVarR.g(i6));
                            if (g0Var.c != null && g0Var.a == view2 && g0Var.b.equals(str) && g0Var.c.equals(t0Var2)) {
                                animatorK = null;
                                break;
                            }
                            i6++;
                        }
                    } else {
                        i2 = i3;
                        t0Var2 = null;
                    }
                    view = view2;
                    t0Var = t0Var2;
                    animator = animatorK;
                } else {
                    i = size;
                    z = z2;
                    i2 = i3;
                    view = t0Var3.b;
                    t0Var = null;
                    animator = animatorK;
                }
                if (animator != null) {
                    e0 e0Var = this.x;
                    if (e0Var != null) {
                        long jF = e0Var.f(viewGroup, this, t0Var3, t0Var4);
                        sparseIntArray.put(this.w.size(), (int) jF);
                        jMin = Math.min(jF, jMin);
                    }
                    WindowId windowId = viewGroup.getWindowId();
                    g0 g0Var2 = new g0();
                    g0Var2.a = view;
                    g0Var2.b = str;
                    g0Var2.c = t0Var;
                    g0Var2.d = windowId;
                    g0Var2.e = this;
                    g0Var2.f = animator;
                    Object obj = animator;
                    if (z) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        obj = animatorSet;
                    }
                    fVarR.put(obj, g0Var2);
                    this.w.add(obj);
                }
            } else {
                i = size;
                z = z2;
                i2 = i3;
            }
            i3 = i2 + 1;
            size = i;
            z2 = z;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                g0 g0Var3 = (g0) fVarR.get((Animator) this.w.get(sparseIntArray.keyAt(i7)));
                g0Var3.f.setStartDelay(g0Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i7)) - jMin));
            }
        }
    }

    public final void m() {
        int i = this.r - 1;
        this.r = i;
        if (i == 0) {
            A(this, l0.c, false);
            for (int i2 = 0; i2 < ((androidx.collection.u) this.i.c).h(); i2++) {
                View view = (View) ((androidx.collection.u) this.i.c).i(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((androidx.collection.u) this.j.c).h(); i3++) {
                View view2 = (View) ((androidx.collection.u) this.j.c).i(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.t = true;
        }
    }

    public Transition n(View view) {
        ArrayList arrayList = this.g;
        if (view != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        }
        this.g = arrayList;
        return this;
    }

    public void o() {
        ArrayList arrayList = this.h;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.h = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r4 = r4.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r4 = r4.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (androidx.transition.t0) r4.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.transition.t0 p(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            androidx.transition.TransitionSet r0 = r4.k
            if (r0 == 0) goto L9
            androidx.transition.t0 r4 = r0.p(r5, r6)
            return r4
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.m
            goto L10
        Le:
            java.util.ArrayList r0 = r4.n
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            androidx.transition.t0 r3 = (androidx.transition.t0) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r4 = r4.n
            goto L35
        L33:
            java.util.ArrayList r4 = r4.m
        L35:
            java.lang.Object r4 = r4.get(r2)
            androidx.transition.t0 r4 = (androidx.transition.t0) r4
            return r4
        L3c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.p(android.view.View, boolean):androidx.transition.t0");
    }

    public final Transition q() {
        TransitionSet transitionSet = this.k;
        return transitionSet != null ? transitionSet.q() : this;
    }

    public String[] s() {
        return null;
    }

    public final t0 t(View view, boolean z) {
        TransitionSet transitionSet = this.k;
        if (transitionSet != null) {
            return transitionSet.t(view, z);
        }
        return (t0) ((androidx.collection.f) (z ? this.i : this.j).a).get(view);
    }

    public final String toString() {
        return Q("");
    }

    public boolean u() {
        return !this.p.isEmpty();
    }

    public boolean v() {
        return this instanceof ChangeBounds;
    }

    public boolean x(t0 t0Var, t0 t0Var2) {
        if (t0Var != null && t0Var2 != null) {
            String[] strArrS = s();
            if (strArrS != null) {
                for (String str : strArrS) {
                    if (z(t0Var, t0Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = t0Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (z(t0Var, t0Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean y(View view) {
        int size;
        int id = view.getId();
        ArrayList arrayList = this.g;
        if (arrayList == null || !arrayList.contains(view)) {
            ArrayList arrayList2 = this.h;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    if (((Class) this.h.get(i)).isInstance(view)) {
                        break;
                    }
                }
                ArrayList arrayList3 = this.e;
                size = arrayList3.size();
                ArrayList arrayList4 = this.f;
                if ((size == 0 || arrayList4.size() != 0) && !arrayList3.contains(Integer.valueOf(id)) && !arrayList4.contains(view)) {
                    break;
                }
                return true;
            }
            ArrayList arrayList32 = this.e;
            size = arrayList32.size();
            ArrayList arrayList42 = this.f;
            if (size == 0) {
            }
        }
        return false;
    }

    public Transition() {
        this.a = getClass().getName();
        this.b = -1L;
        this.c = -1L;
        this.d = null;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = null;
        this.h = null;
        this.i = new com.google.firebase.messaging.t(16);
        this.j = new com.google.firebase.messaging.t(16);
        this.k = null;
        this.l = E;
        this.p = new ArrayList();
        this.q = D;
        this.r = 0;
        this.s = false;
        this.t = false;
        this.u = null;
        this.v = null;
        this.w = new ArrayList();
        this.z = F;
    }
}
