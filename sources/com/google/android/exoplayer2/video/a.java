package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    public a(ArrayList arrayList, int i, int i2, int i3, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
        this.f = str;
    }

    public static a a(com.google.android.exoplayer2.text.cea.f fVar) throws ParserException {
        float f;
        String str;
        int i;
        int i2;
        byte[] bArr = com.google.android.exoplayer2.util.a.a;
        try {
            fVar.z(4);
            int iO = (fVar.o() & 3) + 1;
            if (iO == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iO2 = fVar.o() & 31;
            for (int i3 = 0; i3 < iO2; i3++) {
                int iT = fVar.t();
                int i4 = fVar.b;
                fVar.z(iT);
                byte[] bArr2 = fVar.a;
                byte[] bArr3 = new byte[iT + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i4, bArr3, 4, iT);
                arrayList.add(bArr3);
            }
            int iO3 = fVar.o();
            for (int i5 = 0; i5 < iO3; i5++) {
                int iT2 = fVar.t();
                int i6 = fVar.b;
                fVar.z(iT2);
                byte[] bArr4 = fVar.a;
                byte[] bArr5 = new byte[iT2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i6, bArr5, 4, iT2);
                arrayList.add(bArr5);
            }
            if (iO2 > 0) {
                com.google.android.exoplayer2.util.m mVarX = com.google.android.exoplayer2.util.a.x(iO, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i7 = mVarX.e;
                int i8 = mVarX.f;
                f = mVarX.g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(mVarX.a), Integer.valueOf(mVarX.b), Integer.valueOf(mVarX.c));
                i = i7;
                i2 = i8;
            } else {
                f = 1.0f;
                str = null;
                i = -1;
                i2 = -1;
            }
            return new a(arrayList, iO, i, i2, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.a(e, "Error parsing AVC config");
        }
    }
}
