package org.prebid.mobile.rendering.sdk.deviceData.managers;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import org.prebid.mobile.rendering.networking.parameters.UserParameters$ConnectionType;
import org.prebid.mobile.rendering.sdk.BaseManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class NetworkConnectionInfoManager extends BaseManager {
    public ConnectivityManager b;

    public final UserParameters$ConnectionType b() {
        ConnectivityManager connectivityManager = this.b;
        UserParameters$ConnectionType userParameters$ConnectionType = UserParameters$ConnectionType.OFFLINE;
        if (a() != null) {
            NetworkInfo activeNetworkInfo = (connectivityManager == null || a().checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                if (activeNetworkInfo.isConnected()) {
                    return (type == 0 || type == 4 || type == 5 || type == 2 || type == 3) ? UserParameters$ConnectionType.CELL : UserParameters$ConnectionType.WIFI;
                }
            }
        }
        return userParameters$ConnectionType;
    }
}
