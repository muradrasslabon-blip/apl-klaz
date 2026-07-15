package com.microsoft.clarity.models.viewhierarchy;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.microsoft.clarity.models.i;
import com.microsoft.clarity.protomodels.mutationpayload.a5;
import com.microsoft.clarity.protomodels.mutationpayload.z4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.x;
import kotlin.jvm.internal.n;
import kotlin.text.w;
import kotlin.text.z;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements i {
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final Integer p;
    public boolean q;
    public final transient String r;
    public transient b s;
    public final ArrayList t;
    public String u;
    public String v;
    public transient String w;

    public b(int i, String str, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4, Integer num, String str2, String str3, boolean z5, String str4, b bVar) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = i8;
        this.k = i9;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = num;
        this.q = z5;
        this.r = str4;
        this.s = bVar;
        this.t = new ArrayList();
        this.u = "";
        this.v = "";
        this.w = "";
        this.v = z.w0(UserVerificationMethods.USER_VERIFY_PATTERN, str2);
        this.w = z.w0(UserVerificationMethods.USER_VERIFY_PATTERN, str3);
    }

    public static Object a(b bVar, Object obj, Object obj2) {
        if (bVar == null || !n.d(obj, obj2)) {
            return obj2;
        }
        return null;
    }

    public final a5 b() {
        z4 z4VarR = a5.R();
        double d = this.c;
        z4VarR.h();
        a5.G((a5) z4VarR.b, d);
        b bVar = this.s;
        Integer num = (Integer) a(bVar, bVar != null ? Integer.valueOf(bVar.a) : null, Integer.valueOf(this.a));
        if (num != null) {
            int iIntValue = num.intValue();
            z4VarR.h();
            a5.A((a5) z4VarR.b, iIntValue);
        }
        b bVar2 = this.s;
        String str = (String) a(bVar2, bVar2 != null ? bVar2.b : null, this.b);
        if (str != null) {
            z4VarR.h();
            a5.I((a5) z4VarR.b, str);
        }
        b bVar3 = this.s;
        Integer num2 = (Integer) a(bVar3, bVar3 != null ? Integer.valueOf(bVar3.d) : null, Integer.valueOf(this.d));
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            z4VarR.h();
            a5.P((a5) z4VarR.b, iIntValue2);
        }
        b bVar4 = this.s;
        Integer num3 = (Integer) a(bVar4, bVar4 != null ? Integer.valueOf(bVar4.e) : null, Integer.valueOf(this.e));
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            z4VarR.h();
            a5.Q((a5) z4VarR.b, iIntValue3);
        }
        b bVar5 = this.s;
        Integer num4 = (Integer) a(bVar5, bVar5 != null ? Integer.valueOf(bVar5.f) : null, Integer.valueOf(this.f));
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            z4VarR.h();
            a5.O((a5) z4VarR.b, iIntValue4);
        }
        b bVar6 = this.s;
        Integer num5 = (Integer) a(bVar6, bVar6 != null ? Integer.valueOf(bVar6.g) : null, Integer.valueOf(this.g));
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            z4VarR.h();
            a5.z((a5) z4VarR.b, iIntValue5);
        }
        b bVar7 = this.s;
        Integer num6 = (Integer) a(bVar7, bVar7 != null ? Integer.valueOf(bVar7.h) : null, Integer.valueOf(this.h));
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            z4VarR.h();
            a5.L((a5) z4VarR.b, iIntValue6);
        }
        b bVar8 = this.s;
        Integer num7 = (Integer) a(bVar8, bVar8 != null ? Integer.valueOf(bVar8.i) : null, Integer.valueOf(this.i));
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            z4VarR.h();
            a5.M((a5) z4VarR.b, iIntValue7);
        }
        b bVar9 = this.s;
        Integer num8 = (Integer) a(bVar9, bVar9 != null ? Integer.valueOf(bVar9.j) : null, Integer.valueOf(this.j));
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            z4VarR.h();
            a5.K((a5) z4VarR.b, iIntValue8);
        }
        b bVar10 = this.s;
        Integer num9 = (Integer) a(bVar10, bVar10 != null ? Integer.valueOf(bVar10.k) : null, Integer.valueOf(this.k));
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            z4VarR.h();
            a5.J((a5) z4VarR.b, iIntValue9);
        }
        b bVar11 = this.s;
        Boolean bool = (Boolean) a(bVar11, bVar11 != null ? Boolean.valueOf(bVar11.l) : null, Boolean.valueOf(this.l));
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            z4VarR.h();
            a5.N((a5) z4VarR.b, zBooleanValue);
        }
        b bVar12 = this.s;
        Boolean bool2 = (Boolean) a(bVar12, bVar12 != null ? Boolean.valueOf(bVar12.m) : null, Boolean.valueOf(this.m));
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            z4VarR.h();
            a5.y((a5) z4VarR.b, zBooleanValue2);
        }
        b bVar13 = this.s;
        Boolean bool3 = (Boolean) a(bVar13, bVar13 != null ? Boolean.valueOf(bVar13.n) : null, Boolean.valueOf(this.n));
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            z4VarR.h();
            a5.C((a5) z4VarR.b, zBooleanValue3);
        }
        b bVar14 = this.s;
        Boolean bool4 = (Boolean) a(bVar14, bVar14 != null ? Boolean.valueOf(bVar14.o) : null, Boolean.valueOf(this.o));
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            z4VarR.h();
            a5.F((a5) z4VarR.b, zBooleanValue4);
        }
        b bVar15 = this.s;
        Boolean bool5 = (Boolean) a(bVar15, bVar15 != null ? Boolean.valueOf(bVar15.q) : null, Boolean.valueOf(this.q));
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            z4VarR.h();
            a5.E((a5) z4VarR.b, zBooleanValue5);
        }
        b bVar16 = this.s;
        Integer num10 = bVar16 != null ? bVar16.p : null;
        Integer num11 = this.p;
        if (((Integer) a(bVar16, num10, num11)) != null) {
            z4VarR.h();
            a5.D((a5) z4VarR.b);
            if (num11 != null) {
                int iIntValue10 = num11.intValue();
                z4VarR.h();
                a5.x((a5) z4VarR.b, iIntValue10);
            }
        }
        b bVar17 = this.s;
        String str2 = (String) a(bVar17, bVar17 != null ? bVar17.u : null, this.u);
        if (str2 != null) {
            z4VarR.h();
            a5.B((a5) z4VarR.b, str2);
        }
        b bVar18 = this.s;
        String str3 = (String) a(bVar18, bVar18 != null ? bVar18.v : null, this.v);
        if (str3 != null) {
            String strV = w.v(w.v(w.v(w.v(str3, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false);
            z4VarR.h();
            a5.H((a5) z4VarR.b, strV);
        }
        ArrayList arrayList = this.t;
        ArrayList arrayList2 = new ArrayList(x.o(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b) it.next()).b());
        }
        z4VarR.h();
        a5.w((a5) z4VarR.b, arrayList2);
        this.s = null;
        return (a5) z4VarR.g();
    }
}
