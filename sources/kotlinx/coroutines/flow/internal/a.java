package kotlinx.coroutines.flow.internal;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import kotlin.c0;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public c[] a;
    public int b;
    public int c;
    public w d;

    public final c c() {
        c cVarD;
        w wVar;
        synchronized (this) {
            try {
                c[] cVarArrE = this.a;
                if (cVarArrE == null) {
                    cVarArrE = e();
                    this.a = cVarArrE;
                } else if (this.b >= cVarArrE.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrE, cVarArrE.length * 2);
                    this.a = (c[]) objArrCopyOf;
                    cVarArrE = (c[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    cVarD = cVarArrE[i];
                    if (cVarD == null) {
                        cVarD = d();
                        cVarArrE[i] = cVarD;
                    }
                    i++;
                    if (i >= cVarArrE.length) {
                        i = 0;
                    }
                } while (!cVarD.a(this));
                this.c = i;
                this.b++;
                wVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wVar != null) {
            wVar.v(1);
        }
        return cVarD;
    }

    public abstract c d();

    public abstract c[] e();

    public final void f(c cVar) {
        w wVar;
        int i;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                wVar = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                cVar.getClass();
                continuationArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(c0.a);
            }
        }
        if (wVar != null) {
            wVar.v(-1);
        }
    }

    public final w g() {
        w wVar;
        synchronized (this) {
            wVar = this.d;
            if (wVar == null) {
                int i = this.b;
                wVar = new w(1, Api.BaseClientBuilder.API_PRIORITY_OTHER, kotlinx.coroutines.channels.a.DROP_OLDEST);
                wVar.b(Integer.valueOf(i));
                this.d = wVar;
            }
        }
        return wVar;
    }
}
