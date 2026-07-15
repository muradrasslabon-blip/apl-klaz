package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static ExecutorService b;
    public static final Object a = new Object();
    public static final p c = new p(0);

    public static androidx.camera.video.s c(q qVar) {
        int i;
        u uVar;
        int i2;
        t tVar;
        int i3;
        int i4;
        u uVar2;
        u uVar3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int oldListSize = qVar.getOldListSize();
        int newListSize = qVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        t tVar2 = new t();
        int i14 = 0;
        tVar2.a = 0;
        tVar2.b = oldListSize;
        tVar2.c = 0;
        tVar2.d = newListSize;
        arrayList2.add(tVar2);
        int i15 = oldListSize + newListSize;
        int i16 = 1;
        int i17 = (((i15 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i17];
        int i18 = i17 / 2;
        int[] iArr2 = new int[i17];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            t tVar3 = (t) arrayList2.remove(arrayList2.size() - i16);
            if (tVar3.b() < i16 || tVar3.a() < i16) {
                i = i18;
                uVar = null;
            } else {
                int iA = ((tVar3.a() + tVar3.b()) + i16) / 2;
                int i19 = i16 + i18;
                iArr[i19] = tVar3.a;
                iArr2[i19] = tVar3.b;
                int i20 = i14;
                while (i20 < iA) {
                    int i21 = Math.abs(tVar3.b() - tVar3.a()) % 2 == i16 ? i16 : i14;
                    int iB = tVar3.b() - tVar3.a();
                    int i22 = -i20;
                    int i23 = i22;
                    while (true) {
                        if (i23 > i20) {
                            i3 = i14;
                            i = i18;
                            i4 = iA;
                            uVar2 = null;
                            break;
                        }
                        if (i23 == i22 || (i23 != i20 && iArr[i23 + 1 + i18] > iArr[(i23 - 1) + i18])) {
                            i9 = iArr[i23 + 1 + i18];
                            i10 = i9;
                        } else {
                            i9 = iArr[(i23 - 1) + i18];
                            i10 = i9 + 1;
                        }
                        i = i18;
                        int i24 = ((i10 - tVar3.a) + tVar3.c) - i23;
                        if (i20 == 0 || i10 != i9) {
                            i11 = i10;
                            i12 = i24;
                        } else {
                            i11 = i10;
                            i12 = i24 - 1;
                        }
                        int i25 = i23;
                        int i26 = i24;
                        int i27 = i11;
                        i4 = iA;
                        while (i27 < tVar3.b && i26 < tVar3.d && qVar.areItemsTheSame(i27, i26)) {
                            i27++;
                            i26++;
                        }
                        iArr[i25 + i] = i27;
                        if (i21 != 0) {
                            int i28 = iB - i25;
                            i13 = i21;
                            if (i28 >= i22 + 1 && i28 <= i20 - 1 && iArr2[i28 + i] <= i27) {
                                uVar2 = new u();
                                uVar2.a = i9;
                                uVar2.b = i12;
                                uVar2.c = i27;
                                uVar2.d = i26;
                                i3 = 0;
                                uVar2.e = false;
                                break;
                            }
                        } else {
                            i13 = i21;
                        }
                        i23 = i25 + 2;
                        i14 = 0;
                        i18 = i;
                        iA = i4;
                        i21 = i13;
                    }
                    if (uVar2 != null) {
                        uVar = uVar2;
                        break;
                    }
                    int i29 = (tVar3.b() - tVar3.a()) % 2 == 0 ? 1 : i3;
                    int iB2 = tVar3.b() - tVar3.a();
                    int i30 = i22;
                    while (true) {
                        if (i30 > i20) {
                            uVar3 = null;
                            break;
                        }
                        if (i30 == i22 || (i30 != i20 && iArr2[i30 + 1 + i] < iArr2[(i30 - 1) + i])) {
                            i5 = iArr2[i30 + 1 + i];
                            i6 = i5;
                        } else {
                            i5 = iArr2[(i30 - 1) + i];
                            i6 = i5 - 1;
                        }
                        int i31 = tVar3.d - ((tVar3.b - i6) - i30);
                        int i32 = (i20 == 0 || i6 != i5) ? i31 : i31 + 1;
                        int i33 = i29;
                        while (i6 > tVar3.a && i31 > tVar3.c) {
                            i7 = iB2;
                            if (!qVar.areItemsTheSame(i6 - 1, i31 - 1)) {
                                break;
                            }
                            i6--;
                            i31--;
                            iB2 = i7;
                        }
                        i7 = iB2;
                        iArr2[i30 + i] = i6;
                        if (i33 != 0 && (i8 = i7 - i30) >= i22 && i8 <= i20 && iArr[i8 + i] >= i6) {
                            uVar3 = new u();
                            uVar3.a = i6;
                            uVar3.b = i31;
                            uVar3.c = i5;
                            uVar3.d = i32;
                            uVar3.e = true;
                            break;
                        }
                        i30 += 2;
                        i29 = i33;
                        iB2 = i7;
                    }
                    if (uVar3 != null) {
                        uVar = uVar3;
                        break;
                    }
                    i20++;
                    i18 = i;
                    iA = i4;
                    i16 = 1;
                    i14 = 0;
                }
                i = i18;
                uVar = null;
            }
            if (uVar != null) {
                if (uVar.a() > 0) {
                    int i34 = uVar.d;
                    int i35 = uVar.b;
                    int i36 = i34 - i35;
                    int i37 = uVar.c;
                    int i38 = uVar.a;
                    int i39 = i37 - i38;
                    arrayList.add(i36 != i39 ? uVar.e ? new r(i38, i35, uVar.a()) : i36 > i39 ? new r(i38, i35 + 1, uVar.a()) : new r(i38 + 1, i35, uVar.a()) : new r(i38, i35, i39));
                }
                if (arrayList3.isEmpty()) {
                    tVar = new t();
                    i2 = 1;
                } else {
                    i2 = 1;
                    tVar = (t) arrayList3.remove(arrayList3.size() - 1);
                }
                tVar.a = tVar3.a;
                tVar.c = tVar3.c;
                tVar.b = uVar.a;
                tVar.d = uVar.b;
                arrayList2.add(tVar);
                tVar3.b = tVar3.b;
                tVar3.d = tVar3.d;
                tVar3.a = uVar.c;
                tVar3.c = uVar.d;
                arrayList2.add(tVar3);
            } else {
                i2 = 1;
                arrayList3.add(tVar3);
            }
            i18 = i;
            i16 = i2;
            i14 = 0;
        }
        Collections.sort(arrayList, c);
        return new androidx.camera.video.s(qVar, arrayList, iArr, iArr2);
    }

    public static int d(z1 z1Var, androidx.emoji2.text.g gVar, View view, View view2, l1 l1Var, boolean z) {
        if (l1Var.G() == 0 || z1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(l1.R(view) - l1.R(view2)) + 1;
        }
        return Math.min(gVar.n(), gVar.d(view2) - gVar.g(view));
    }

    public static int e(z1 z1Var, androidx.emoji2.text.g gVar, View view, View view2, l1 l1Var, boolean z, boolean z2) {
        if (l1Var.G() == 0 || z1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (z1Var.b() - Math.max(l1.R(view), l1.R(view2))) - 1) : Math.max(0, Math.min(l1.R(view), l1.R(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(gVar.d(view2) - gVar.g(view)) / (Math.abs(l1.R(view) - l1.R(view2)) + 1))) + (gVar.m() - gVar.g(view)));
        }
        return iMax;
    }

    public static int f(z1 z1Var, androidx.emoji2.text.g gVar, View view, View view2, l1 l1Var, boolean z) {
        if (l1Var.G() == 0 || z1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return z1Var.b();
        }
        return (int) (((gVar.d(view2) - gVar.g(view)) / (Math.abs(l1.R(view) - l1.R(view2)) + 1)) * z1Var.b());
    }

    public abstract boolean a(Object obj, Object obj2);

    public abstract boolean b(Object obj, Object obj2);

    public Object g(Object obj, Object obj2) {
        return null;
    }
}
