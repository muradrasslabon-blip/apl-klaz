package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w implements Cloneable {
    public final z a;
    public z b;

    public w(z zVar) {
        this.a = zVar;
        if (zVar.g()) {
            com.google.gson.internal.b.n("Default instance must be immutable.");
            throw null;
        }
        this.b = zVar.i();
    }

    public final z a() {
        z zVarB = b();
        zVarB.getClass();
        if (z.f(zVarB, true)) {
            return zVarB;
        }
        throw new UninitializedMessageException();
    }

    public final z b() {
        boolean zG = this.b.g();
        z zVar = this.b;
        if (!zG) {
            return zVar;
        }
        zVar.getClass();
        x0 x0Var = x0.c;
        x0Var.getClass();
        x0Var.a(zVar.getClass()).b(zVar);
        zVar.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        z zVarI = this.a.i();
        z zVar = this.b;
        x0 x0Var = x0.c;
        x0Var.getClass();
        x0Var.a(zVarI.getClass()).a(zVarI, zVar);
        this.b = zVarI;
    }

    public final Object clone() {
        w wVar = (w) this.a.c(y.NEW_BUILDER);
        wVar.b = b();
        return wVar;
    }
}
