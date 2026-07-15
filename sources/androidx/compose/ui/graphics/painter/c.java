package androidx.compose.ui.graphics.painter;

import androidx.camera.camera2.pipe.graph.x;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.u;
import androidx.compose.ui.unit.m;
import androidx.webkit.internal.i;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public x a;
    public boolean b;
    public o c;
    public float d = 1.0f;
    public m e = m.Ltr;

    public static /* synthetic */ void h(c cVar, d dVar, long j, o oVar, int i) {
        if ((i & 4) != 0) {
            oVar = null;
        }
        cVar.g(dVar, j, 1.0f, oVar);
    }

    public boolean d(float f) {
        return false;
    }

    public boolean e(o oVar) {
        return false;
    }

    public final void g(d dVar, long j, float f, o oVar) {
        if (this.d != f) {
            if (!d(f)) {
                x xVarG = this.a;
                if (f == 1.0f) {
                    if (xVarG != null) {
                        xVarG.P(f);
                    }
                    this.b = false;
                } else {
                    if (xVarG == null) {
                        xVarG = d0.g();
                        this.a = xVarG;
                    }
                    xVarG.P(f);
                    this.b = true;
                }
            }
            this.d = f;
        }
        if (!n.d(this.c, oVar)) {
            if (!e(oVar)) {
                x xVarG2 = this.a;
                if (oVar == null) {
                    if (xVarG2 != null) {
                        xVarG2.S(null);
                    }
                    this.b = false;
                } else {
                    if (xVarG2 == null) {
                        xVarG2 = d0.g();
                        this.a = xVarG2;
                    }
                    xVarG2.S(oVar);
                    this.b = true;
                }
            }
            this.c = oVar;
        }
        m layoutDirection = dVar.getLayoutDirection();
        if (this.e != layoutDirection) {
            f(layoutDirection);
            this.e = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.f() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((i) dVar.D0().a).m(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > BitmapDescriptorFactory.HUE_RED) {
            try {
                if (Float.intBitsToFloat(i) > BitmapDescriptorFactory.HUE_RED && Float.intBitsToFloat(i2) > BitmapDescriptorFactory.HUE_RED) {
                    if (this.b) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        androidx.compose.ui.geometry.c cVarP = kotlin.math.a.p(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        u uVarO = dVar.D0().o();
                        x xVarG3 = this.a;
                        if (xVarG3 == null) {
                            xVarG3 = d0.g();
                            this.a = xVarG3;
                        }
                        try {
                            uVarO.q(cVarP, xVarG3);
                            j(dVar);
                            uVarO.g();
                        } catch (Throwable th) {
                            uVarO.g();
                            throw th;
                        }
                    } else {
                        j(dVar);
                    }
                }
            } catch (Throwable th2) {
                ((i) dVar.D0().a).m(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((i) dVar.D0().a).m(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long i();

    public abstract void j(d dVar);

    public void f(m mVar) {
    }
}
