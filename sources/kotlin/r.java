package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements h, Serializable {
    public Function0 a;
    public volatile Object b;
    public final Object c;

    public r(Function0 function0) {
        function0.getClass();
        this.a = function0;
        this.b = z.a;
        this.c = this;
    }

    @Override // kotlin.h
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        z zVar = z.a;
        if (obj != zVar) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == zVar) {
                Function0 function0 = this.a;
                function0.getClass();
                objInvoke = function0.invoke();
                this.b = objInvoke;
                this.a = null;
            }
        }
        return objInvoke;
    }

    @Override // kotlin.h
    public final boolean isInitialized() {
        return this.b != z.a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
