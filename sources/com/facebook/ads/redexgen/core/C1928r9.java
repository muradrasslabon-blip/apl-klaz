package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1928r9 {
    public final InterfaceC1932rD A00;
    public final String A01;
    public final Collection<C1941rN> A02;
    public final Collection<C1941rN> A03;
    public final List<Rect> A04;

    public C1928r9(String str, InterfaceC1932rD interfaceC1932rD, List<Rect> rects, Collection<C1941rN> collection, Collection<C1941rN> collection2) {
        this.A01 = str;
        this.A00 = interfaceC1932rD;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
