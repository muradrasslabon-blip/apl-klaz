package com.google.maps.android.compose;

import com.google.android.gms.maps.model.Circle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements r0 {
    public final Circle a;
    public Function1 b;

    public m(Circle circle, Function1 function1) {
        function1.getClass();
        this.a = circle;
        this.b = function1;
    }

    @Override // com.google.maps.android.compose.r0
    public final void c() {
        this.a.remove();
    }
}
