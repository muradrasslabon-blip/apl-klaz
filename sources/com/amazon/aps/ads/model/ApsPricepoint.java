package com.amazon.aps.ads.model;

import com.amazon.aps.ads.ApsMigrationUtil;
import com.amazon.device.ads.DtbPricePoint;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class ApsPricepoint extends DtbPricePoint {
    private ApsAdType apsAdType;

    public ApsPricepoint(String str, String str2, String str3, ApsAdType apsAdType) {
        super(str, str2, str3, ApsMigrationUtil.getAdType(apsAdType));
        this.apsAdType = apsAdType;
    }
}
