package com.zeotap.collect;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class Options {
    public String apiKey;
    public Boolean areIdentitiesHashed;
    public Integer batchSize;
    public Boolean checkForCMP;
    public Boolean checkZeotapVendorConsent;
    public String environment;
    public Boolean hashIdentities;
    public Boolean logging;
    public Integer maxCacheSize;
    public Boolean optout;
    public List<Integer> purposesForIdentifying;
    public List<Integer> purposesForTracking;
    public Integer serviceUploadInterval;
    public Boolean useConsent;
    public String userCountry;

    public Options() {
        Boolean bool = Boolean.FALSE;
        this.logging = bool;
        this.optout = bool;
        this.batchSize = 30;
        this.maxCacheSize = 100;
        this.environment = null;
        this.serviceUploadInterval = 90;
        this.useConsent = bool;
        this.checkForCMP = bool;
        this.userCountry = null;
        List<Integer> list = Collections.EMPTY_LIST;
        this.purposesForTracking = list;
        this.purposesForIdentifying = list;
        this.areIdentitiesHashed = bool;
        this.hashIdentities = bool;
        this.checkZeotapVendorConsent = bool;
    }
}
