package androidx.work;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ androidx.concurrent.futures.i c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ p(AtomicBoolean atomicBoolean, androidx.concurrent.futures.i iVar, Function0 function0, int i) {
        this.a = i;
        this.b = atomicBoolean;
        this.c = iVar;
        this.d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Function0 function0 = this.d;
        androidx.concurrent.futures.i iVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (i) {
            case 0:
                if (!atomicBoolean.get()) {
                    try {
                        iVar.b(function0.invoke());
                    } catch (Throwable th) {
                        iVar.d(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get()) {
                    try {
                        iVar.b(function0.invoke());
                    } catch (Throwable th2) {
                        iVar.d(th2);
                    }
                    break;
                }
                break;
        }
    }
}
