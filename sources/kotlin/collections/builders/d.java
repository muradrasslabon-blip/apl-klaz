package kotlin.collections.builders;

import androidx.core.view.p0;
import java.util.Iterator;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends p0 implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int e;

    public d(f fVar, int i) {
        this.e = i;
        fVar.getClass();
        this.d = fVar;
        this.b = -1;
        this.c = fVar.h;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                b();
                int i = this.a;
                f fVar = (f) this.d;
                if (i >= fVar.f) {
                    q0.a();
                } else {
                    this.a = i + 1;
                    this.b = i;
                    e eVar = new e(fVar, i);
                    e();
                }
                break;
            case 1:
                b();
                int i2 = this.a;
                f fVar2 = (f) this.d;
                if (i2 >= fVar2.f) {
                    q0.a();
                } else {
                    this.a = i2 + 1;
                    this.b = i2;
                    Object obj = fVar2.a[i2];
                    e();
                }
                break;
            default:
                b();
                int i3 = this.a;
                f fVar3 = (f) this.d;
                if (i3 >= fVar3.f) {
                    q0.a();
                } else {
                    this.a = i3 + 1;
                    this.b = i3;
                    Object[] objArr = fVar3.b;
                    objArr.getClass();
                    Object obj2 = objArr[this.b];
                    e();
                }
                break;
        }
        return null;
    }
}
