package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {
    public final n0 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ j0 d;

    public i0(j0 j0Var, n0 n0Var) {
        this.d = j0Var;
        this.a = n0Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        j0 j0Var = this.d;
        int i2 = j0Var.c;
        j0Var.c = i + i2;
        if (!j0Var.d) {
            j0Var.d = true;
            while (true) {
                try {
                    int i3 = j0Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        j0Var.g();
                    } else if (z3) {
                        j0Var.h();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    j0Var.d = false;
                    throw th;
                }
            }
            j0Var.d = false;
        }
        if (this.b) {
            j0Var.c(this);
        }
    }

    public boolean c(LifecycleOwner lifecycleOwner) {
        return false;
    }

    public abstract boolean f();

    public void b() {
    }
}
