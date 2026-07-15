package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements x0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Function1 d;

    public w(int i, int i2, Map map, Function1 function1) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = function1;
    }

    @Override // androidx.compose.ui.layout.x0
    public final Map a() {
        return this.c;
    }

    @Override // androidx.compose.ui.layout.x0
    public final Function1 c() {
        return this.d;
    }

    @Override // androidx.compose.ui.layout.x0
    public final int getHeight() {
        return this.b;
    }

    @Override // androidx.compose.ui.layout.x0
    public final int getWidth() {
        return this.a;
    }

    @Override // androidx.compose.ui.layout.x0
    public final void b() {
    }
}
