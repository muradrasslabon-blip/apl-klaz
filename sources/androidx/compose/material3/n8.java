package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n8 {
    public final androidx.compose.foundation.shape.e a;
    public final androidx.compose.foundation.shape.e b;
    public final androidx.compose.foundation.shape.e c;
    public final androidx.compose.foundation.shape.e d;
    public final androidx.compose.foundation.shape.e e;
    public final androidx.compose.foundation.shape.e f;
    public final androidx.compose.foundation.shape.e g;
    public final androidx.compose.foundation.shape.e h;

    public n8() {
        androidx.compose.foundation.shape.e eVar = m8.a;
        androidx.compose.foundation.shape.e eVar2 = m8.b;
        androidx.compose.foundation.shape.e eVar3 = m8.c;
        androidx.compose.foundation.shape.e eVar4 = m8.d;
        androidx.compose.foundation.shape.e eVar5 = m8.f;
        androidx.compose.foundation.shape.e eVar6 = m8.e;
        androidx.compose.foundation.shape.e eVar7 = m8.g;
        androidx.compose.foundation.shape.e eVar8 = m8.h;
        this.a = eVar;
        this.b = eVar2;
        this.c = eVar3;
        this.d = eVar4;
        this.e = eVar5;
        this.f = eVar6;
        this.g = eVar7;
        this.h = eVar8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8)) {
            return false;
        }
        n8 n8Var = (n8) obj;
        return kotlin.jvm.internal.n.d(this.a, n8Var.a) && kotlin.jvm.internal.n.d(this.b, n8Var.b) && kotlin.jvm.internal.n.d(this.c, n8Var.c) && kotlin.jvm.internal.n.d(this.d, n8Var.d) && kotlin.jvm.internal.n.d(this.e, n8Var.e) && kotlin.jvm.internal.n.d(this.f, n8Var.f) && kotlin.jvm.internal.n.d(this.g, n8Var.g) && kotlin.jvm.internal.n.d(this.h, n8Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ')';
    }
}
