package com.google.android.flexbox;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayoutState{mAvailable=");
        sb.append(this.a);
        sb.append(", mFlexLinePosition=");
        sb.append(this.c);
        sb.append(", mPosition=");
        sb.append(this.d);
        sb.append(", mOffset=");
        sb.append(this.e);
        sb.append(", mScrollingOffset=");
        sb.append(this.f);
        sb.append(", mLastScrollDelta=");
        sb.append(this.g);
        sb.append(", mItemDirection=1, mLayoutDirection=");
        return s.u(sb, this.h, '}');
    }
}
