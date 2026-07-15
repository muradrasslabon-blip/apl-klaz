package com.kameleoon.utils;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Comparable {
    public static final f e = new f(0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public f(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i + "." + i2 + "." + i3;
    }

    public static f b(String str) {
        int i;
        if (str != null && !str.isEmpty()) {
            int iIndexOf = str.indexOf(45);
            if (iIndexOf >= 0) {
                str = str.substring(0, iIndexOf);
            }
            int iIndexOf2 = str.indexOf(43);
            if (iIndexOf2 >= 0) {
                str = str.substring(0, iIndexOf2);
            }
            String[] strArrSplit = str.split("\\.", -1);
            if (strArrSplit.length >= 1) {
                int[] iArr = new int[3];
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                int iMin = Math.min(strArrSplit.length, 3);
                for (int i2 = 0; i2 < iMin; i2++) {
                    try {
                        i = Integer.parseInt(strArrSplit[i2]);
                    } catch (NumberFormatException unused) {
                    }
                    if (i < 0) {
                        StringBuilder sbZ = s.z(i2, "Invalid version component, index: ", ", value: ");
                        sbZ.append(strArrSplit[i2]);
                        com.kameleoon.logging.b.e(sbZ.toString());
                        return null;
                    }
                    iArr[i2] = i;
                }
                return new f(iArr[0], iArr[1], iArr[2]);
            }
        }
        return null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(f fVar) {
        int i = fVar.a;
        int i2 = this.a;
        if (i2 != i) {
            return Integer.compare(i2, i);
        }
        int i3 = fVar.b;
        int i4 = this.b;
        return i4 != i3 ? Integer.compare(i4, i3) : Integer.compare(this.c, fVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.a == fVar.a && this.b == fVar.b && this.c == fVar.c) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.d;
    }
}
