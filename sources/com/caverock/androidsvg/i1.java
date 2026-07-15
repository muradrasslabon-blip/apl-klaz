package com.caverock.androidsvg;

import com.adjust.sdk.Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i1 implements Cloneable {
    public Boolean A;
    public Boolean B;
    public r1 C;
    public Float D;
    public String E;
    public z0 F;
    public String G;
    public r1 H;
    public Float I;
    public r1 J;
    public Float K;
    public h1 L;
    public d1 N;
    public long a = 0;
    public r1 b;
    public z0 c;
    public Float d;
    public r1 e;
    public Float f;
    public l0 g;
    public b1 h;
    public c1 i;
    public Float j;
    public l0[] k;
    public l0 l;
    public Float m;
    public b0 n;
    public ArrayList o;
    public l0 p;
    public Integer q;
    public a1 r;
    public f1 s;
    public g1 t;
    public e1 u;
    public Boolean v;
    public com.google.firebase.messaging.t w;
    public String x;
    public String y;
    public String z;

    public static i1 a() {
        i1 i1Var = new i1();
        i1Var.a = -1L;
        b0 b0Var = b0.b;
        i1Var.b = b0Var;
        z0 z0Var = z0.NonZero;
        i1Var.c = z0Var;
        Float fValueOf = Float.valueOf(1.0f);
        i1Var.d = fValueOf;
        i1Var.e = null;
        i1Var.f = fValueOf;
        i1Var.g = new l0(1.0f);
        i1Var.h = b1.Butt;
        i1Var.i = c1.Miter;
        i1Var.j = Float.valueOf(4.0f);
        i1Var.k = null;
        i1Var.l = new l0(BitmapDescriptorFactory.HUE_RED);
        i1Var.m = fValueOf;
        i1Var.n = b0Var;
        i1Var.o = null;
        i1Var.p = new l0(12.0f, f2.pt);
        i1Var.q = Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE);
        i1Var.r = a1.Normal;
        i1Var.s = f1.None;
        i1Var.t = g1.LTR;
        i1Var.u = e1.Start;
        Boolean bool = Boolean.TRUE;
        i1Var.v = bool;
        i1Var.w = null;
        i1Var.x = null;
        i1Var.y = null;
        i1Var.z = null;
        i1Var.A = bool;
        i1Var.B = bool;
        i1Var.C = b0Var;
        i1Var.D = fValueOf;
        i1Var.E = null;
        i1Var.F = z0Var;
        i1Var.G = null;
        i1Var.H = null;
        i1Var.I = fValueOf;
        i1Var.J = null;
        i1Var.K = fValueOf;
        i1Var.L = h1.None;
        i1Var.N = d1.auto;
        return i1Var;
    }

    public final Object clone() {
        i1 i1Var = (i1) super.clone();
        l0[] l0VarArr = this.k;
        if (l0VarArr != null) {
            i1Var.k = (l0[]) l0VarArr.clone();
        }
        return i1Var;
    }
}
