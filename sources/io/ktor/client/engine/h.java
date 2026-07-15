package io.ktor.client.engine;

import java.util.Map;
import kotlin.time.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements kotlin.coroutines.e, io.reactivex.rxjava3.functions.a, kotlin.time.a, org.slf4j.spi.a {
    public final /* synthetic */ int a;

    public /* synthetic */ h(int i) {
        this.a = i;
    }

    public static final String c(okio.h hVar, okio.h[] hVarArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        okio.h hVar2 = okhttp3.internal.publicsuffix.a.b;
        int iD = hVar.d();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = (i5 + iD) / 2;
            while (i6 > -1 && hVar.i(i6) != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (hVar.i(i2) == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte bI = hVarArr[i10].i(i11);
                    byte[] bArr = okhttp3.internal.e.a;
                    int i13 = bI & 255;
                    z = z2;
                    i3 = i13;
                }
                byte bI2 = hVar.i(i7 + i12);
                byte[] bArr2 = okhttp3.internal.e.a;
                i4 = i3 - (bI2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (hVarArr[i10].d() != i11) {
                    z2 = z;
                } else {
                    if (i10 == hVarArr.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int iD2 = hVarArr[i10].d() - i11;
                    int length = hVarArr.length;
                    for (int i15 = i10 + 1; i15 < length; i15++) {
                        iD2 += hVarArr[i15].d();
                    }
                    if (iD2 >= i14) {
                        if (iD2 <= i14) {
                            return hVar.o(i7, i9 + i7).n(kotlin.text.a.a);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            iD = i6;
        }
        return null;
    }

    @Override // org.slf4j.spi.a
    public Map a() {
        return null;
    }

    @Override // kotlin.time.a
    public kotlin.time.g b() {
        kotlin.time.g gVar = kotlin.time.g.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis / 1000;
        if ((jCurrentTimeMillis ^ 1000) < 0 && j * 1000 != jCurrentTimeMillis) {
            j--;
        }
        long j2 = jCurrentTimeMillis % 1000;
        return j < -31557014167219200L ? kotlin.time.g.c : j > 31556889864403199L ? kotlin.time.g.d : k.e((int) ((j2 + (1000 & (((j2 ^ 1000) & ((-j2) | j2)) >> 63))) * 1000000), j);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    @Override // org.slf4j.spi.a
    public void clear() {
    }

    @Override // io.reactivex.rxjava3.functions.a
    public void accept(Object obj) {
    }

    @Override // org.slf4j.spi.a
    public void d(Map map) {
    }
}
