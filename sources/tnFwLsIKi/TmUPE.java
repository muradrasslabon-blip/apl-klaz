package tnFwLsIKi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.camera.camera2.adapter.b0;
import org.bouncycastle.pqc.crypto.util.a;
import tnFwLsIKi.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
class TmUPE extends LwvVLq {
    public static int LVH = 9717;
    public static int cav = 5862;
    private static String mhfEnr = IuCfVI.RLBXJd(TmUPE.class);

    @Override // tnFwLsIKi.LvLqWi
    public void fetchVPNInfo(Context context) {
        int i;
        try {
            ConnectivityManager connectivityManagerJYdpAe = JYdpAe(context);
            if (connectivityManagerJYdpAe == null) {
                return;
            }
            this.JNplrA = false;
            for (Network network : connectivityManagerJYdpAe.getAllNetworks()) {
                NetworkCapabilities networkCapabilities = connectivityManagerJYdpAe.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                    this.JNplrA = true;
                    return;
                }
            }
        } catch (SecurityException e) {
            IuCfVI.GmfgRN.mYeRWN(mhfEnr, e.toString());
            EEGcMQ.bVDRfE(e);
            MkRZuc.tSidvx().RkvKkW(e);
            if ((LVH ^ 9717) == 0) {
                return;
            }
            if ((cav ^ 5862) != 0) {
                while (true) {
                    int i2 = cav;
                    int i3 = i2 + 78;
                    if (i3 != 64) {
                        if (i3 == 120) {
                            cav = (i2 + i2) ^ 1191;
                        } else if (i3 == 249) {
                            cav = b0.t(cav, 56, 123, i2);
                        }
                    }
                    cav = (cav >> 105) >> 119;
                    cav = b0.t(cav, 56, 123, i2);
                }
            } else {
                while (true) {
                    int i4 = LVH;
                    int i5 = i4 + 65;
                    if (i5 != 88) {
                        if (i5 == 102) {
                            LVH = i4 * 3240;
                        } else if (i5 == 161) {
                            i = i4 ^ 3233;
                            LVH = i;
                        }
                    }
                    i = LVH * 1134;
                    LVH = i;
                }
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
