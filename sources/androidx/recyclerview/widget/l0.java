package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {
    public androidx.emoji2.text.g a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public l0() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        androidx.emoji2.text.g gVar = this.a;
        this.c = z ? gVar.i() : gVar.m();
    }

    public final void b(int i, View view) {
        int iO = this.a.o();
        if (iO >= 0) {
            boolean z = this.d;
            androidx.emoji2.text.g gVar = this.a;
            if (z) {
                this.c = this.a.o() + gVar.d(view);
            } else {
                this.c = gVar.g(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        androidx.emoji2.text.g gVar2 = this.a;
        if (!z2) {
            int iG = gVar2.g(view);
            int iM = iG - this.a.m();
            this.c = iG;
            if (iM > 0) {
                int i2 = (this.a.i() - Math.min(0, (this.a.i() - iO) - this.a.d(view))) - (this.a.e(view) + iG);
                if (i2 < 0) {
                    this.c -= Math.min(iM, -i2);
                    return;
                }
                return;
            }
            return;
        }
        int i3 = (gVar2.i() - iO) - this.a.d(view);
        this.c = this.a.i() - i3;
        if (i3 > 0) {
            int iE = this.c - this.a.e(view);
            int iM2 = this.a.m();
            int iMin = iE - (Math.min(this.a.g(view) - iM2, 0) + iM2);
            if (iMin < 0) {
                this.c = Math.min(i3, -iMin) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.d);
        sb.append(", mValid=");
        return androidx.appcompat.app.s.x(sb, this.e, '}');
    }
}
