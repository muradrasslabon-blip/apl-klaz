package com.google.common.collect;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b0 {
    public Object[] a;
    public int b;
    public boolean c;

    public b0(int i) {
        r.c(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    public static int c(int i, int i2) {
        if (i2 < 0) {
            com.google.gson.internal.b.n("cannot store more than MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        return iHighestOneBit < 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        Object[] objArr = this.a;
        int iC = c(objArr.length, this.b + 1);
        if (iC > objArr.length || this.c) {
            this.a = Arrays.copyOf(this.a, iC);
            this.c = false;
        }
        Object[] objArr2 = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr2[i] = obj;
    }

    public abstract b0 b(Object obj);
}
