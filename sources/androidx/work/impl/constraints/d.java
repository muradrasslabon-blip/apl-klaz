package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.navigation.o;
import androidx.work.v;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ConnectivityManager.NetworkCallback {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ int a;
    public final Object b;

    public d(o oVar) {
        this.a = 0;
        this.b = oVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 2:
                super.onAvailable(network);
                Iterator it = ((com.kameleoon.utils.b) obj).a.iterator();
                while (it.hasNext()) {
                    ((com.kameleoon.utils.c) it.next()).d();
                }
                break;
            case 3:
                network.getClass();
                super.onAvailable(network);
                ((androidx.core.os.b) obj).c(true);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z) {
        switch (this.a) {
            case 1:
                network.getClass();
                if (network.equals(((androidx.work.impl.constraints.trackers.h) this.b).f.getActiveNetwork())) {
                    v vVarC = v.c();
                    String str = androidx.work.impl.constraints.trackers.g.a;
                    vVarC.getClass();
                    androidx.work.impl.constraints.trackers.h hVar = (androidx.work.impl.constraints.trackers.h) this.b;
                    Object objC = hVar.d;
                    if (objC == null) {
                        objC = hVar.c();
                    }
                    f fVar = (f) objC;
                    androidx.work.impl.constraints.trackers.h hVar2 = (androidx.work.impl.constraints.trackers.h) this.b;
                    synchronized (hVar2.g) {
                        if (hVar2.h == z) {
                            return;
                        }
                        hVar2.h = z;
                        ((androidx.work.impl.constraints.trackers.h) this.b).e(new f(fVar.a, fVar.b, fVar.c, fVar.d, z));
                        return;
                    }
                }
                return;
            default:
                super.onBlockedStatusChanged(network, z);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                v vVarC = v.c();
                int i = j.a;
                vVarC.getClass();
                ((o) this.b).invoke(a.a);
                break;
            case 1:
                network.getClass();
                networkCapabilities.getClass();
                v vVarC2 = v.c();
                String str = androidx.work.impl.constraints.trackers.g.a;
                networkCapabilities.toString();
                vVarC2.getClass();
                androidx.work.impl.constraints.trackers.h hVar = (androidx.work.impl.constraints.trackers.h) this.b;
                hVar.e(androidx.work.impl.constraints.trackers.g.a(hVar.f, hVar.h));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                network.getClass();
                v vVarC = v.c();
                int i2 = j.a;
                vVarC.getClass();
                ((o) obj).invoke(new b(7));
                break;
            case 1:
                network.getClass();
                v vVarC2 = v.c();
                String str = androidx.work.impl.constraints.trackers.g.a;
                vVarC2.getClass();
                ((androidx.work.impl.constraints.trackers.h) obj).e(new f(false, false, false, false, false));
                break;
            case 2:
            default:
                super.onLost(network);
                break;
            case 3:
                network.getClass();
                super.onLost(network);
                ((androidx.core.os.b) obj).c(false);
                break;
        }
    }

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
