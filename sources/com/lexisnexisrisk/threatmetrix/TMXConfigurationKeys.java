package com.lexisnexisrisk.threatmetrix;

import androidx.camera.camera2.adapter.b0;
import com.amazon.device.ads.DTBMetricsConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class TMXConfigurationKeys {
    public static String ADVERTISING_ID_COLLECTION_KEY = "advertisingIdCollection";
    public static String API_KEY = null;
    public static String DISABLE_APP_HASHING_KEY = null;
    public static String DISABLE_AUTHENTICATION_MODULE_KEY = null;
    public static String DISABLE_INIT_PACKAGE_SCAN_KEY = null;
    public static String DISABLE_LOC_SER_ON_BATTERY_LOW_KEY = null;
    public static String DISABLE_PROFILE_PACKAGE_SCAN_KEY = null;
    public static String FP_SERVER_KEY = null;
    public static int FsN = 5153;
    public static String HIGH_POWER_UPDATE_TIME_KEY = "highPowerUpdateTime";
    public static String INIT_PACKAGE_SCAN_TIME_LIMIT_KEY = null;
    public static String LOW_POWER_UPDATE_TIME_KEY = null;
    public static String PACKAGE_SCAN_TIME_LIMIT_KEY = null;
    public static String PROFILE_TIMEOUT_KEY = null;
    public static String REGISTER_FOR_LOCATION_SERVICES_KEY = null;
    public static String SCREEN_OFF_TIMEOUT_KEY = "screenOffTimeout";
    public static String TMXBEHAVIOSEC_EXCLUDED_ACTIVITIES = null;
    public static String TMXBEHAVIOSEC_INCLUDED_ACTIVITIES = null;
    public static String TMXBEHAVIOSEC_INJECT_JAVASCRIPT_COLLECTOR = null;
    public static String TMXBEHAVIOSEC_MASKED_FIELDS = null;
    public static String TMXBEHAVIOSEC_USE_TAG_AS_ID = null;
    public static String TMXBEHAVIOSEC_WEBFIELD_IDENTIFIER_ATTRIBUTE = null;
    public static int zPZ = 7444;
    public static String ENABLE_OPTION_KEY = "enableOption";
    public static String DISABLE_OPTION_KEY = "disableOption";
    public static String DISABLE_NON_FATAL_LOGS_KEY = "disableNonfatalLogs";
    public static String ORG_ID_KEY = "orgId";
    public static String LOCATION_ACCURACY_KEY = "locationAccuracy";

    static {
        int i;
        int i2;
        int i3;
        if ((7444 ^ 7444) != 0) {
            while (true) {
                int i4 = zPZ;
                int i5 = i4 + 13;
                if (i5 == 61) {
                    zPZ = ((i4 >> 102) % 62) + i4;
                } else if (i5 == 84) {
                    break;
                }
            }
            while (true) {
                zPZ = ((zPZ ^ 5173) % 67) >> 11;
            }
        } else {
            LOW_POWER_UPDATE_TIME_KEY = "lowPowerUpdateTime";
            PROFILE_TIMEOUT_KEY = "profileTimeout";
            FP_SERVER_KEY = "fpServer";
            DISABLE_LOC_SER_ON_BATTERY_LOW_KEY = "disableLocSerOnBatteryLow";
            if ((7444 ^ 7444) != 0) {
                do {
                    i2 = zPZ;
                    i3 = i2 + 104;
                    if (i3 == 8) {
                        while (true) {
                            zPZ = b0.o(zPZ, 36, 72, 58);
                        }
                    }
                } while (i3 != 23);
                while (true) {
                    zPZ = (zPZ + i2) ^ 2642;
                }
            } else {
                TMXBEHAVIOSEC_WEBFIELD_IDENTIFIER_ATTRIBUTE = "TMXBehavioSecWebFieldIdentifierAttribute";
                TMXBEHAVIOSEC_MASKED_FIELDS = "TMXBehavioSecMaskedFields";
                API_KEY = DTBMetricsConfiguration.APSMETRICS_APIKEY;
                REGISTER_FOR_LOCATION_SERVICES_KEY = "registerForLocationServices";
                TMXBEHAVIOSEC_USE_TAG_AS_ID = "TMXBehavioSecIdFromTag";
                TMXBEHAVIOSEC_INCLUDED_ACTIVITIES = "TMXBehavioSecIncludedActivities";
                DISABLE_INIT_PACKAGE_SCAN_KEY = "disableInitPackageScan";
                if ((7444 ^ zPZ) == 0) {
                    PACKAGE_SCAN_TIME_LIMIT_KEY = "packageScanTimeLimit";
                    DISABLE_PROFILE_PACKAGE_SCAN_KEY = "disableProfilePackageScan";
                    DISABLE_APP_HASHING_KEY = "disableAppHashing";
                    DISABLE_AUTHENTICATION_MODULE_KEY = "disableAuthenticationModule";
                    TMXBEHAVIOSEC_INJECT_JAVASCRIPT_COLLECTOR = "TMXBehavioSecInjectJavascriptCollector";
                    INIT_PACKAGE_SCAN_TIME_LIMIT_KEY = "initPackageScanTimeLimit";
                    TMXBEHAVIOSEC_EXCLUDED_ACTIVITIES = "TMXBehavioSecExcludedActivities";
                    return;
                }
                do {
                    i = zPZ;
                } while (i + 91 != 52);
                while (true) {
                    zPZ = b0.q(zPZ, 115, i, 44);
                }
            }
        }
    }

    private TMXConfigurationKeys() {
    }
}
