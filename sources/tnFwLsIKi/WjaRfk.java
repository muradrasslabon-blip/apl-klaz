package tnFwLsIKi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import org.bouncycastle.pqc.crypto.util.a;
import tnFwLsIKi.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
class WjaRfk extends LwvVLq {
    public static int Fjl = 5466;
    private static String mhfEnr = null;
    public static int nxT = 1979;

    static {
        int i;
        if ((5466 ^ 5466) == 0) {
            mhfEnr = IuCfVI.RLBXJd(WjaRfk.class);
            return;
        }
        while (true) {
            i = Fjl;
            int i2 = i + 13;
            if (i2 != 98) {
                if (i2 == 171) {
                    Fjl = ((Fjl >> 54) % 8) + i;
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            Fjl = (Fjl * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) + i;
            Fjl = ((Fjl >> 54) % 8) + i;
        }
    }

    @Override // tnFwLsIKi.LvLqWi
    public void fetchVPNInfo(Context context) {
        int i;
        int i2;
        int i3;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManagerJYdpAe = JYdpAe(context);
            if (connectivityManagerJYdpAe == null) {
                return;
            }
            this.JNplrA = false;
            Network activeNetwork = connectivityManagerJYdpAe.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManagerJYdpAe.getNetworkCapabilities(activeNetwork)) == null) {
                return;
            }
            this.JNplrA = networkCapabilities.hasTransport(4);
        } catch (SecurityException e) {
            IuCfVI.GmfgRN.mYeRWN(mhfEnr, e.toString());
            EEGcMQ.bVDRfE(e);
            MkRZuc.tSidvx().RkvKkW(e);
            if (nxT > 1978) {
                return;
            }
            if ((Fjl ^ 5466) != 0) {
                while (true) {
                    i3 = Fjl;
                    int i4 = i3 + 52;
                    if (i4 == 43) {
                        Fjl = ((i3 + i3) >> 117) + i3;
                    } else if (i4 == 131) {
                        break;
                    }
                }
                Fjl = ((i3 % 37) * 25) >> 33;
            }
            do {
                i = nxT;
            } while (i + 39 != 98);
            nxT = b0.p(i, i, i, 51);
            if ((Fjl ^ 5466) == 0) {
                return;
            }
            while (true) {
                i2 = Fjl;
                int i5 = i2 + 39;
                if (i5 == 33) {
                    Fjl = (i2 + i2) ^ 1526;
                    break;
                } else if (i5 == 211) {
                    break;
                }
            }
            while (true) {
                Fjl = (Fjl + i2) >> 43;
            }
        } catch (Exception e2) {
            a.d(e2, mhfEnr, e2);
        }
    }

    @Override // tnFwLsIKi.LvLqWi
    public boolean isConnected() {
        return this.JNplrA;
    }
}
