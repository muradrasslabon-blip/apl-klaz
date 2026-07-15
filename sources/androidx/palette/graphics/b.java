package androidx.palette.graphics;

import android.graphics.Color;
import com.braze.l1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final androidx.camera.camera2.pipe.core.d f = new androidx.camera.camera2.pipe.core.d(7);
    public final int[] a;
    public final int[] b;
    public final ArrayList c;
    public final c[] d;
    public final float[] e = new float[3];

    public b(int[] iArr, c[] cVarArr) {
        a aVar;
        this.d = cVarArr;
        int[] iArr2 = new int[32768];
        this.b = iArr2;
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int iB = b(Color.blue(i2), 8, 5) | (b(Color.red(i2), 8, 5) << 10) | (b(Color.green(i2), 8, 5) << 5);
            iArr[i] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 32768; i4++) {
            if (iArr2[i4] > 0) {
                int iRgb = Color.rgb(b((i4 >> 10) & 31, 5, 8), b((i4 >> 5) & 31, 5, 8), b(i4 & 31, 5, 8));
                float[] fArr = this.e;
                ThreadLocal threadLocal = androidx.core.graphics.c.a;
                androidx.core.graphics.c.a(fArr, Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb));
                if (c(fArr)) {
                    iArr2[i4] = 0;
                }
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        this.a = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 <= 16) {
            this.c = new ArrayList();
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = iArr3[i7];
                this.c.add(new d(Color.rgb(b((i8 >> 10) & 31, 5, 8), b((i8 >> 5) & 31, 5, 8), b(i8 & 31, 5, 8)), iArr2[i8]));
            }
            return;
        }
        PriorityQueue<a> priorityQueue = new PriorityQueue(16, f);
        priorityQueue.offer(new a(this, 0, this.a.length - 1));
        while (priorityQueue.size() < 16 && (aVar = (a) priorityQueue.poll()) != null) {
            int i9 = aVar.b;
            int iMin = aVar.a;
            if ((i9 + 1) - iMin <= 1) {
                break;
            }
            b bVar = aVar.j;
            if ((i9 + 1) - iMin <= 1) {
                l1.a("Can not split a box with only 1 color");
                throw null;
            }
            int i10 = aVar.e - aVar.d;
            int i11 = aVar.g - aVar.f;
            int i12 = aVar.i - aVar.h;
            int i13 = (i10 < i11 || i10 < i12) ? (i11 < i10 || i11 < i12) ? -1 : -2 : -3;
            int[] iArr4 = bVar.a;
            int[] iArr5 = bVar.b;
            a(iArr4, i13, iMin, i9);
            Arrays.sort(iArr4, iMin, aVar.b + 1);
            a(iArr4, i13, iMin, aVar.b);
            int i14 = aVar.c / 2;
            int i15 = 0;
            int i16 = iMin;
            while (true) {
                int i17 = aVar.b;
                if (i16 > i17) {
                    break;
                }
                i15 += iArr5[iArr4[i16]];
                if (i15 >= i14) {
                    iMin = Math.min(i17 - 1, i16);
                    break;
                }
                i16++;
            }
            a aVar2 = new a(bVar, iMin + 1, aVar.b);
            aVar.b = iMin;
            aVar.a();
            priorityQueue.offer(aVar2);
            priorityQueue.offer(aVar);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (a aVar3 : priorityQueue) {
            b bVar2 = aVar3.j;
            int[] iArr6 = bVar2.a;
            int[] iArr7 = bVar2.b;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = aVar3.a; i22 <= aVar3.b; i22++) {
                int i23 = iArr6[i22];
                int i24 = iArr7[i23];
                i19 += i24;
                i18 = (((i23 >> 10) & 31) * i24) + i18;
                i20 = (((i23 >> 5) & 31) * i24) + i20;
                i21 += i24 * (i23 & 31);
            }
            float f2 = i19;
            d dVar = new d(Color.rgb(b(Math.round(i18 / f2), 5, 8), b(Math.round(i20 / f2), 5, 8), b(Math.round(i21 / f2), 5, 8)), i19);
            if (!c(dVar.b())) {
                arrayList.add(dVar);
            }
        }
        this.c = arrayList;
    }

    public static void a(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int b(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final boolean c(float[] fArr) {
        c[] cVarArr = this.d;
        if (cVarArr != null && cVarArr.length > 0) {
            for (c cVar : cVarArr) {
                cVar.getClass();
                float f2 = fArr[2];
                if (f2 < 0.95f && f2 > 0.05f) {
                    float f3 = fArr[0];
                    if (f3 < 10.0f || f3 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
