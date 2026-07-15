package com.google.android.ads.mediationtestsuite.dataobjects;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkAdapterDataStore {
    private List<Network> networks;
    private Map<String, Map<AdFormat, NetworkAdapter>> rtbAdapterMapping;
    private Map<String, Map<AdFormat, NetworkAdapter>> waterfallAdapterMapping;

    public NetworkAdapterDataStore(List list, List list2) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Network network = (Network) it.next();
            network.b();
            map.put(network.f(), network);
        }
        this.networks = list;
        this.waterfallAdapterMapping = new HashMap();
        this.rtbAdapterMapping = new HashMap();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            NetworkAdapter networkAdapter = (NetworkAdapter) it2.next();
            Network network2 = (Network) map.get(networkAdapter.i());
            networkAdapter.t(network2);
            networkAdapter.a();
            String strC = networkAdapter.c();
            String strE = network2 != null ? network2.e() : null;
            if (networkAdapter.o()) {
                if (!this.rtbAdapterMapping.containsKey(strC)) {
                    this.rtbAdapterMapping.put(networkAdapter.c(), new HashMap());
                }
                this.rtbAdapterMapping.get(networkAdapter.c()).put(networkAdapter.e(), networkAdapter);
                if (strE != null && !strE.equals(strC)) {
                    if (!this.rtbAdapterMapping.containsKey(strE)) {
                        this.rtbAdapterMapping.put(strE, new HashMap());
                    }
                    this.rtbAdapterMapping.get(strE).put(networkAdapter.e(), networkAdapter);
                }
            } else {
                if (!this.waterfallAdapterMapping.containsKey(strC)) {
                    this.waterfallAdapterMapping.put(strC, new HashMap());
                }
                this.waterfallAdapterMapping.get(strC).put(networkAdapter.e(), networkAdapter);
                if (strE != null && !strE.equals(strC)) {
                    if (!this.waterfallAdapterMapping.containsKey(strE)) {
                        this.waterfallAdapterMapping.put(strE, new HashMap());
                    }
                    this.waterfallAdapterMapping.get(strE).put(networkAdapter.e(), networkAdapter);
                }
            }
        }
    }

    public final NetworkAdapter a(AdFormat adFormat, boolean z, String str) {
        if (z) {
            Map<AdFormat, NetworkAdapter> map = this.rtbAdapterMapping.get(str);
            if (map != null) {
                return map.get(adFormat);
            }
            return null;
        }
        Map<AdFormat, NetworkAdapter> map2 = this.waterfallAdapterMapping.get(str);
        if (map2 != null) {
            return map2.get(adFormat);
        }
        return null;
    }

    public final List b() {
        return this.networks;
    }
}
