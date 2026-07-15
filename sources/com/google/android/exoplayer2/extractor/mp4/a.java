package com.google.android.exoplayer2.extractor.mp4;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.exoplayer2.decoder.a {
    public final long c;
    public final ArrayList d;
    public final ArrayList e;

    public a(int i, long j) {
        super(i);
        this.c = j;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final a g(int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = (a) arrayList.get(i2);
            if (aVar.b == i) {
                return aVar;
            }
        }
        return null;
    }

    public final b i(int i) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) arrayList.get(i2);
            if (bVar.b == i) {
                return bVar;
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public final String toString() {
        String strA = com.google.android.exoplayer2.decoder.a.a(this.b);
        String string = Arrays.toString(this.d.toArray());
        String string2 = Arrays.toString(this.e.toArray());
        StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k(strA, " leaves: ", string, " containers: ", com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(strA.length() + 22, string), string2));
        sbK.append(string2);
        return sbK.toString();
    }
}
