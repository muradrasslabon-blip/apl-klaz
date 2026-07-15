package ebk.util;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements dev.zacsweers.metro.b {
    public final dev.zacsweers.metro.b a;

    public b(dev.zacsweers.metro.b bVar) {
        this.a = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = (Context) this.a.invoke();
        context.getClass();
        return new c(context);
    }
}
