package com.google.protobuf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends g {
    public final byte[] d;

    public f(byte[] bArr) {
        this.a = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // com.google.protobuf.g
    public byte b(int i) {
        return this.d[i];
    }

    public int d() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof g) && size() == ((g) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i = this.a;
            int i2 = fVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > fVar.size()) {
                    com.google.android.exoplayer2.extractor.mp3.c.h(size, size());
                    return false;
                }
                if (size > fVar.size()) {
                    StringBuilder sbZ = androidx.appcompat.app.s.z(size, "Ran off end of other: 0, ", ", ");
                    sbZ.append(fVar.size());
                    throw new IllegalArgumentException(sbZ.toString());
                }
                byte[] bArr = fVar.d;
                int iD = d() + size;
                int iD2 = d();
                int iD3 = fVar.d();
                while (iD2 < iD) {
                    if (this.d[iD2] == bArr[iD3]) {
                        iD2++;
                        iD3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte f(int i) {
        return this.d[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.c(this);
    }

    @Override // com.google.protobuf.g
    public int size() {
        return this.d.length;
    }
}
