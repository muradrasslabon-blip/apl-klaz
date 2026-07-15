package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.util.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements com.google.android.exoplayer2.text.e {
    public final ArrayList a;
    public final ArrayList b;

    public /* synthetic */ e(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int b(long j) {
        int i;
        Long lValueOf = Long.valueOf(j);
        int i2 = v.a;
        ArrayList arrayList = this.b;
        int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
        if (iBinarySearch < 0) {
            i = ~iBinarySearch;
        } else {
            int size = arrayList.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (((Comparable) arrayList.get(iBinarySearch)).compareTo(lValueOf) == 0);
            i = iBinarySearch;
        }
        if (i < arrayList.size()) {
            return i;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List d(long j) {
        int i;
        Long lValueOf = Long.valueOf(j);
        int i2 = v.a;
        ArrayList arrayList = this.b;
        int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
        if (iBinarySearch < 0) {
            i = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i3 = iBinarySearch - 1;
                if (i3 < 0 || ((Comparable) arrayList.get(i3)).compareTo(lValueOf) != 0) {
                    break;
                }
                iBinarySearch = i3;
            }
            i = iBinarySearch;
        }
        return i == -1 ? Collections.EMPTY_LIST : (List) this.a.get(i);
    }

    @Override // com.google.android.exoplayer2.text.e
    public long f(int i) {
        com.google.android.exoplayer2.util.a.f(i >= 0);
        ArrayList arrayList = this.b;
        com.google.android.exoplayer2.util.a.f(i < arrayList.size());
        return ((Long) arrayList.get(i)).longValue();
    }

    @Override // com.google.android.exoplayer2.text.e
    public int h() {
        return this.b.size();
    }
}
