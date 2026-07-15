package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {
    public y0 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(d2 d2Var) {
        int i = d2Var.mFlags;
        if (!d2Var.isInvalid() && (i & 4) == 0) {
            d2Var.getOldPosition();
            d2Var.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(d2 d2Var, d2 d2Var2, androidx.compose.material.r0 r0Var, androidx.compose.material.r0 r0Var2);

    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(androidx.recyclerview.widget.d2 r10) {
        /*
            r9 = this;
            androidx.recyclerview.widget.y0 r9 = r9.a
            if (r9 == 0) goto L9b
            androidx.recyclerview.widget.RecyclerView r9 = r9.a
            r0 = 1
            r10.setIsRecyclable(r0)
            androidx.recyclerview.widget.d2 r1 = r10.mShadowedHolder
            r2 = 0
            if (r1 == 0) goto L15
            androidx.recyclerview.widget.d2 r1 = r10.mShadowingHolder
            if (r1 != 0) goto L15
            r10.mShadowedHolder = r2
        L15:
            r10.mShadowingHolder = r2
            boolean r1 = r10.shouldBeKeptAsChild()
            if (r1 != 0) goto L9b
            android.view.View r1 = r10.itemView
            androidx.recyclerview.widget.s1 r2 = r9.c
            r9.n0()
            androidx.camera.camera2.pipe.graph.x r3 = r9.f
            java.lang.Object r4 = r3.e
            androidx.compose.foundation.gestures.d4 r4 = (androidx.compose.foundation.gestures.d4) r4
            java.lang.Object r5 = r3.d
            androidx.recyclerview.widget.y0 r5 = (androidx.recyclerview.widget.y0) r5
            int r6 = r3.b
            r7 = 0
            if (r6 != r0) goto L41
            java.lang.Object r0 = r3.f
            android.view.View r0 = (android.view.View) r0
            if (r0 != r1) goto L3b
        L39:
            r0 = r7
            goto L6a
        L3b:
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeView(At) for a different view"
            com.braze.l1.a(r9)
            return
        L41:
            r8 = 2
            if (r6 == r8) goto L96
            r3.b = r8     // Catch: java.lang.Throwable -> L55
            androidx.recyclerview.widget.RecyclerView r6 = r5.a     // Catch: java.lang.Throwable -> L55
            int r6 = r6.indexOfChild(r1)     // Catch: java.lang.Throwable -> L55
            r8 = -1
            if (r6 != r8) goto L57
            r3.e0(r1)     // Catch: java.lang.Throwable -> L55
        L52:
            r3.b = r7
            goto L6a
        L55:
            r9 = move-exception
            goto L93
        L57:
            boolean r8 = r4.t(r6)     // Catch: java.lang.Throwable -> L55
            if (r8 == 0) goto L67
            r4.x(r6)     // Catch: java.lang.Throwable -> L55
            r3.e0(r1)     // Catch: java.lang.Throwable -> L55
            r5.k(r6)     // Catch: java.lang.Throwable -> L55
            goto L52
        L67:
            r3.b = r7
            goto L39
        L6a:
            if (r0 == 0) goto L80
            androidx.recyclerview.widget.d2 r3 = androidx.recyclerview.widget.RecyclerView.N(r1)
            r2.m(r3)
            r2.j(r3)
            boolean r2 = androidx.recyclerview.widget.RecyclerView.J1
            if (r2 == 0) goto L80
            java.util.Objects.toString(r1)
            r9.toString()
        L80:
            r1 = r0 ^ 1
            r9.p0(r1)
            if (r0 != 0) goto L9b
            boolean r0 = r10.isTmpDetached()
            if (r0 == 0) goto L9b
            android.view.View r10 = r10.itemView
            r9.removeDetachedView(r10, r7)
            return
        L93:
            r3.b = r7
            throw r9
        L96:
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeViewIfHidden"
            com.braze.l1.a(r9)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.g1.c(androidx.recyclerview.widget.d2):void");
    }

    public abstract void d(d2 d2Var);

    public abstract void e();

    public abstract boolean f();
}
