package androidx.compose.ui;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.l1;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.k1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q implements androidx.compose.ui.node.j {
    public io.ktor.http.cio.a b;
    public int c;
    public q e;
    public q f;
    public l1 g;
    public g1 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public androidx.compose.ui.draw.e m;
    public boolean n;
    public q a = this;
    public int d = -1;

    public final a0 S0() {
        io.ktor.http.cio.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        io.ktor.http.cio.a aVarC = b0.c(((androidx.compose.ui.platform.t) androidx.compose.ui.node.l.w(this)).getCoroutineContext().plus(new k1((j1) ((androidx.compose.ui.platform.t) androidx.compose.ui.node.l.w(this)).getCoroutineContext().get(i1.a))));
        this.b = aVarC;
        return aVarC;
    }

    public boolean T0() {
        return !(this instanceof androidx.compose.foundation.r);
    }

    public void U0() {
        if (this.n) {
            androidx.compose.ui.internal.a.b("node attached multiple times");
        }
        if (this.h == null) {
            androidx.compose.ui.internal.a.b("attach invoked on a node without a coordinator");
        }
        this.n = true;
        this.k = true;
    }

    public void V0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.b("Cannot detach a node that is not attached");
        }
        if (this.k) {
            androidx.compose.ui.internal.a.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.l) {
            androidx.compose.ui.internal.a.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.n = false;
        io.ktor.http.cio.a aVar = this.b;
        if (aVar != null) {
            b0.i(aVar, new ModifierNodeDetachedCancellationException("The Modifier.Node was detached"));
            this.b = null;
        }
    }

    public void Z0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.b("reset() called on an unattached node");
        }
        Y0();
    }

    public void a1() {
        if (!this.n) {
            androidx.compose.ui.internal.a.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.k) {
            androidx.compose.ui.internal.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.k = false;
        W0();
        this.l = true;
    }

    public void b1() {
        if (!this.n) {
            androidx.compose.ui.internal.a.b("node detached multiple times");
        }
        if (this.h == null) {
            androidx.compose.ui.internal.a.b("detach invoked on a node without a coordinator");
        }
        if (!this.l) {
            androidx.compose.ui.internal.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.l = false;
        androidx.compose.ui.draw.e eVar = this.m;
        if (eVar != null) {
            eVar.invoke();
        }
        X0();
    }

    public void c1(q qVar) {
        this.a = qVar;
    }

    public void d1(g1 g1Var) {
        this.h = g1Var;
    }

    public void W0() {
    }

    public void X0() {
    }

    public void Y0() {
    }
}
