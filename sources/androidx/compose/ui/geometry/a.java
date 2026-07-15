package androidx.compose.ui.geometry;

import androidx.camera.camera2.pipe.g1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import ebk.data.repository.messagebox.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final /* synthetic */ int a;
    public float b;
    public float c;
    public float d;
    public float e;

    public a(a aVar) {
        this.a = 1;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }

    public void a(float f, float f2, float f3, float f4) {
        this.b = Math.max(f, this.b);
        this.c = Math.max(f2, this.c);
        this.d = Math.min(f3, this.d);
        this.e = Math.min(f4, this.e);
    }

    public boolean b() {
        return (this.b >= this.d) | (this.c >= this.e);
    }

    public float c() {
        return this.b + this.d;
    }

    public float d() {
        return this.c + this.e;
    }

    public void e(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.b += fIntBitsToFloat;
        this.c += fIntBitsToFloat2;
        this.d += fIntBitsToFloat;
        this.e += fIntBitsToFloat2;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "MutableRect(" + j.s0(this.b) + ", " + j.s0(this.c) + ", " + j.s0(this.d) + ", " + j.s0(this.e) + ')';
            default:
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.b);
                sb.append(" ");
                sb.append(this.c);
                sb.append(" ");
                sb.append(this.d);
                sb.append(" ");
                return g1.l(this.e, "]", sb);
        }
    }

    public a(float f, float f2, float f3, float f4) {
        this.a = 1;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public a() {
        this.a = 0;
        this.b = BitmapDescriptorFactory.HUE_RED;
        this.c = BitmapDescriptorFactory.HUE_RED;
        this.d = BitmapDescriptorFactory.HUE_RED;
        this.e = BitmapDescriptorFactory.HUE_RED;
    }
}
