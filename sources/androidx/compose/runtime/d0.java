package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends o1 {
    public final /* synthetic */ int b = 1;
    public final Object c;

    public d0(Function1 function1) {
        super(new c0(0));
        this.c = new e0(function1);
    }

    @Override // androidx.compose.runtime.o1
    public final androidx.appcompat.widget.v a(Object obj) {
        switch (this.b) {
            case 0:
                return new androidx.appcompat.widget.v(this, obj, obj == null, null, true);
            default:
                return new androidx.appcompat.widget.v(this, obj, obj == null, (p2) this.c, true);
        }
    }

    @Override // androidx.compose.runtime.o1
    public b3 b() {
        switch (this.b) {
            case 0:
                return (e0) this.c;
            default:
                return super.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Function0 function0) {
        super(function0);
        g gVar = g.g;
        this.c = gVar;
    }
}
