package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.app.s;
import com.airbnb.lottie.model.content.q;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static int d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void e(q qVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = qVar.b;
        ArrayList arrayList = qVar.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            com.airbnb.lottie.model.a aVar = (com.airbnb.lottie.model.a) arrayList.get(i);
            PointF pointF3 = aVar.a;
            PointF pointF4 = aVar.b;
            PointF pointF5 = aVar.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (qVar.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return s.a(f2, f, f3, f);
    }

    public static void g(com.airbnb.lottie.model.f fVar, int i, ArrayList arrayList, com.airbnb.lottie.model.f fVar2, com.airbnb.lottie.animation.content.k kVar) {
        if (fVar.a(i, kVar.getName())) {
            String name = kVar.getName();
            com.airbnb.lottie.model.f fVar3 = new com.airbnb.lottie.model.f(fVar2);
            fVar3.a.add(name);
            com.airbnb.lottie.model.f fVar4 = new com.airbnb.lottie.model.f(fVar3);
            fVar4.b = kVar;
            arrayList.add(fVar4);
        }
    }
}
