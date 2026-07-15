package com.zeotap.collect.consent;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface Consent {
    public static final String ACTION_ASK_FOR_CONSENT = "ask_consent";
    public static final String ACTION_CONSENT_SET = "consent_set";
    public static final String ACTION_ON_CONSENT_PERSIST = "on_consent_persist";
    public static final String BRAND_CONSENT_DATA = "brand_consent_data";
    public static final String CONSENT_DATA = "consent_data";
    public static final String CONSENT_GDPR_APPLIES = "gdprApplies";
    public static final String CONSENT_IDENTIFY = "identify";
    public static final String CONSENT_LOG = "log";
    public static final String CONSENT_STRING = "consentString";
    public static final String CONSENT_TRACK = "track";
    public static final String CONSENT_VENDOR_CONSENT = "vendorConsent";
    public static final List<List<Integer>> DEFAULT_TRACKING_PURPOSES = Arrays.asList(Arrays.asList(1, 3, 4), Arrays.asList(1, 5, 6));
    public static final List<Integer> DEFAULT_IDENTIFYING_PURPOSES = Arrays.asList(1, 9);
    public static final Integer GDPR_VENDOR_ID = 301;
    public static final Integer GDPR_ZEOTAP_NEW_VENDOR_ID = 1469;
}
