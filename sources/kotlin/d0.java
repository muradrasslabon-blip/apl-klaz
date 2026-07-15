package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements h, Serializable {
    public Function0 a;
    public Object b;

    @Override // kotlin.h
    public final Object getValue() {
        if (this.b == z.a) {
            Function0 function0 = this.a;
            function0.getClass();
            this.b = function0.invoke();
            this.a = null;
        }
        return this.b;
    }

    @Override // kotlin.h
    public final boolean isInitialized() {
        return this.b != z.a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
