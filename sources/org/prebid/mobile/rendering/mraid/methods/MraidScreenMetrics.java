package org.prebid.mobile.rendering.mraid.methods;

import android.content.Context;
import android.graphics.Rect;
import org.prebid.mobile.rendering.utils.helpers.Dips;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class MraidScreenMetrics {
    public final Context a;
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public final Rect h = new Rect();
    public final Rect i = new Rect();
    public Rect j;
    public Rect k;

    public MraidScreenMetrics(Context context) {
        this.a = context.getApplicationContext();
    }

    public final void a(Rect rect, Rect rect2) {
        float f = rect.left;
        Context context = this.a;
        rect2.set(Dips.b(f, context), Dips.b(rect.top, context), Dips.b(rect.right, context), Dips.b(rect.bottom, context));
    }
}
