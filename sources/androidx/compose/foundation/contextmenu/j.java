package androidx.compose.foundation.contextmenu;

import com.braze.managers.c0;
import com.braze.managers.g0;
import com.braze.managers.k0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ j(long j, int i) {
        this.a = i;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new androidx.compose.ui.unit.j(this.b);
            case 1:
                return com.braze.dispatch.f.c(this.b);
            case 2:
                return c0.a(this.b);
            case 3:
                return g0.a(this.b);
            case 4:
                return g0.c(this.b);
            case 5:
                return com.braze.managers.j.a(this.b);
            case 6:
                return k0.a(this.b);
            case 7:
                return com.braze.managers.n.a(this.b);
            case 8:
                return com.braze.managers.r.b(this.b);
            case 9:
                return com.braze.managers.s.a(this.b);
            case 10:
                return com.braze.managers.w.a(this.b);
            case 11:
                return com.braze.models.outgoing.event.a.b(this.b);
            case 12:
                return com.braze.triggers.managers.d.a(this.b);
            default:
                return com.braze.triggers.managers.f.a(this.b);
        }
    }
}
