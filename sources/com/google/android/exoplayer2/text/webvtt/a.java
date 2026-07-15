package com.google.android.exoplayer2.text.webvtt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.google.android.exoplayer2.text.e {
    public final List a;

    public a(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.text.e
    public int b(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List d(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // com.google.android.exoplayer2.text.e
    public long f(int i) {
        com.google.android.exoplayer2.util.a.f(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int h() {
        return 1;
    }

    public a(List list) {
        this.a = list;
    }
}
