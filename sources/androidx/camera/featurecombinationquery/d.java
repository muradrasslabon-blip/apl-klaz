package androidx.camera.featurecombinationquery;

import androidx.appcompat.app.s;
import androidx.compose.animation.core.o;
import androidx.compose.animation.core.x1;
import com.airbnb.lottie.parser.f0;
import kotlinx.datetime.internal.format.parser.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements x1, f0, g {
    public final /* synthetic */ int a;
    public int b;

    public /* synthetic */ d(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    @Override // com.airbnb.lottie.parser.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(com.airbnb.lottie.parser.moshi.d r21, float r22) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.featurecombinationquery.d.c(com.airbnb.lottie.parser.moshi.d, float):java.lang.Object");
    }

    public int d() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // kotlinx.datetime.internal.format.parser.g
    public String e() {
        switch (this.a) {
            case 7:
                return s.n(this.b, " digits", new StringBuilder("expected at least "));
            default:
                return s.n(this.b, " digits", new StringBuilder("expected at most "));
        }
    }

    @Override // androidx.compose.animation.core.x1
    public int k() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.x1
    public int m() {
        return 0;
    }

    @Override // androidx.compose.animation.core.v1
    public o x(long j, o oVar, o oVar2, o oVar3) {
        return j < ((long) this.b) * 1000000 ? oVar : oVar2;
    }

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // androidx.compose.animation.core.v1
    public o r(long j, o oVar, o oVar2, o oVar3) {
        return oVar3;
    }
}
