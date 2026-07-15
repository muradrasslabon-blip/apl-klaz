package com.caverock.androidsvg;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q2 {
    public final i1 a;
    public boolean b;
    public boolean c;
    public final Paint d;
    public final Paint e;
    public androidx.compose.ui.geometry.a f;
    public androidx.compose.ui.geometry.a g;
    public boolean h;

    public q2(q2 q2Var) {
        this.b = q2Var.b;
        this.c = q2Var.c;
        this.d = new Paint(q2Var.d);
        this.e = new Paint(q2Var.e);
        androidx.compose.ui.geometry.a aVar = q2Var.f;
        if (aVar != null) {
            this.f = new androidx.compose.ui.geometry.a(aVar);
        }
        androidx.compose.ui.geometry.a aVar2 = q2Var.g;
        if (aVar2 != null) {
            this.g = new androidx.compose.ui.geometry.a(aVar2);
        }
        this.h = q2Var.h;
        try {
            this.a = (i1) q2Var.a.clone();
        } catch (CloneNotSupportedException e) {
            Log.e("SVGAndroidRenderer", "Unexpected clone error", e);
            this.a = i1.a();
        }
    }

    public q2() {
        Paint paint = new Paint();
        this.d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        paint.setTypeface(typeface);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(typeface);
        this.a = i1.a();
    }
}
