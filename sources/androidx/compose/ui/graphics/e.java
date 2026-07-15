package androidx.compose.ui.graphics;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.compose.animation.core.a2;
import com.google.android.gms.maps.MapView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ComponentCallbacks2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void c(int i) {
        coil3.memory.d dVarD;
        long jG;
        androidx.compose.material.ripple.f fVar = (androidx.compose.material.ripple.f) this.b;
        synchronized (fVar) {
            try {
                coil3.s sVar = (coil3.s) ((WeakReference) fVar.b).get();
                if (sVar != null) {
                    coil3.p pVar = sVar.a;
                    if (i >= 40) {
                        coil3.memory.d dVarD2 = sVar.d();
                        if (dVarD2 != null) {
                            synchronized (dVarD2.c) {
                                ((a2) dVarD2.a.c).t(-1L);
                                androidx.camera.camera2.pipe.p pVar2 = dVarD2.b;
                                pVar2.b = 0;
                                ((LinkedHashMap) pVar2.c).clear();
                            }
                        }
                    } else if (i >= 20) {
                        ((coil3.util.a) fVar.c).a(pVar.a);
                    } else if (i >= 10 && (dVarD = sVar.d()) != null) {
                        synchronized (dVarD.c) {
                            jG = ((a2) dVarD.a.c).g();
                        }
                        long j = jG / 2;
                        synchronized (dVarD.c) {
                            ((a2) dVarD.a.c).t(j);
                        }
                    }
                } else {
                    fVar.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                androidx.compose.material.ripple.f fVar = (androidx.compose.material.ripple.f) this.b;
                synchronized (fVar) {
                    if (((coil3.s) ((WeakReference) fVar.b).get()) == null) {
                        fVar.j();
                        break;
                    }
                }
                return;
            default:
                configuration.getClass();
                return;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                onTrimMemory(80);
                break;
            default:
                ((MapView) this.b).onLowMemory();
                break;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        switch (this.a) {
            case 0:
                if (i >= 40) {
                    f fVar = (f) this.b;
                    ebk.ui.vip.usecases.j jVar = fVar.e;
                    if (jVar != null) {
                        synchronized (jVar) {
                            try {
                                androidx.collection.r0 r0Var = (androidx.collection.r0) jVar.b;
                                if (r0Var != null) {
                                    r0Var.a();
                                }
                                jVar.c = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    fVar.e = null;
                    return;
                }
                return;
            case 1:
                c(i);
                return;
            default:
                ((MapView) this.b).onLowMemory();
                return;
        }
    }

    private final void b() {
    }

    private final void a(Configuration configuration) {
    }
}
