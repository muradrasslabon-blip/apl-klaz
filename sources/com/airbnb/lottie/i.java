package com.airbnb.lottie;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.collection.b1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public b1 h;
    public androidx.collection.u i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public final f0 a = new f0();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        com.airbnb.lottie.utils.d.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = com.airbnb.lottie.utils.l.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                a0 a0Var = (a0) entry.getValue();
                float f = this.e / fC;
                int i = (int) (a0Var.a * f);
                int i2 = (int) (a0Var.b * f);
                a0 a0Var2 = new a0(a0Var.c, i, a0Var.d, i2, a0Var.e);
                Bitmap bitmap = a0Var.f;
                if (bitmap != null) {
                    a0Var2.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(str, a0Var2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final com.airbnb.lottie.model.i d(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            com.airbnb.lottie.model.i iVar = (com.airbnb.lottie.model.i) this.g.get(i);
            String str2 = iVar.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return iVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            sb.append(((com.airbnb.lottie.model.layer.h) it.next()).a("\t"));
        }
        return sb.toString();
    }
}
