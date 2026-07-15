package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final androidx.browser.trusted.c h = new androidx.browser.trusted.c(19);
    public static final androidx.browser.trusted.c i = new androidx.browser.trusted.c(20);
    public final int a;
    public int e;
    public int f;
    public int g;
    public final p[] c = new p[5];
    public final ArrayList b = new ArrayList();
    public int d = -1;

    public q(int i2) {
        this.a = i2;
    }

    public final void a(float f, int i2) {
        p pVar;
        int i3 = this.d;
        ArrayList arrayList = this.b;
        if (i3 != 1) {
            Collections.sort(arrayList, h);
            this.d = 1;
        }
        int i4 = this.g;
        p[] pVarArr = this.c;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.g = i5;
            pVar = pVarArr[i5];
        } else {
            pVar = new p();
        }
        int i6 = this.e;
        this.e = i6 + 1;
        pVar.a = i6;
        pVar.b = i2;
        pVar.c = f;
        arrayList.add(pVar);
        this.f += i2;
        while (true) {
            int i7 = this.f;
            int i8 = this.a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            p pVar2 = (p) arrayList.get(0);
            int i10 = pVar2.b;
            if (i10 <= i9) {
                this.f -= i10;
                arrayList.remove(0);
                int i11 = this.g;
                if (i11 < 5) {
                    this.g = i11 + 1;
                    pVarArr[i11] = pVar2;
                }
            } else {
                pVar2.b = i10 - i9;
                this.f -= i9;
            }
        }
    }

    public final float b() {
        int i2 = this.d;
        ArrayList arrayList = this.b;
        if (i2 != 0) {
            Collections.sort(arrayList, i);
            this.d = 0;
        }
        float f = 0.5f * this.f;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            p pVar = (p) arrayList.get(i4);
            i3 += pVar.b;
            if (i3 >= f) {
                return pVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((p) androidx.appcompat.app.s.j(1, arrayList)).c;
    }
}
