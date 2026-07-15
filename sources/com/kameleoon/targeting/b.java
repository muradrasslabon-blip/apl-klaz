package com.kameleoon.targeting;

import com.kameleoon.targeting.condition.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[r.values().length];
        a = iArr;
        try {
            iArr[r.CUSTOM_DATUM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[r.CONVERSIONS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[r.DEVICE_TYPE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[r.OPERATING_SYSTEM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[r.VISITOR_CODE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[r.SDK_LANGUAGE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[r.APPLICATION_VERSION.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[r.TARGET_FEATURE_FLAG.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[r.TARGET_EXPERIMENT.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[r.TARGET_PERSONALIZATION.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[r.EXCLUSIVE_EXPERIMENT.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[r.GEOLOCATION.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            a[r.SEGMENT.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            a[r.FIRST_VISIT.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            a[r.LAST_VISIT.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            a[r.VISITS.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            a[r.SAME_DAY_VISITS.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            a[r.NEW_VISITORS.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            a[r.HEAT_SLICE.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
    }
}
