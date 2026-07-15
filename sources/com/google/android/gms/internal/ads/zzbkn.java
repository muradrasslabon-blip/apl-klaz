package com.google.android.gms.internal.ads;

import com.amazon.aps.shared.APSAnalytics;
import com.google.android.gms.location.DeviceOrientationRequest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbkn {
    public static final zzbjo zza = zzbjo.zzb("gads:dynamite_load:fail:sample_rate", DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM);
    public static final zzbjo zzb = zzbjo.zza("gads:report_dynamite_crash_in_background_thread", false);
    public static final zzbjo zzc = new zzbjo("gads:public_beta:traffic_multiplier", APSAnalytics.DEFAULT_SDK_VERSION, 4);
    public static final zzbjo zzd = new zzbjo("gads:sdk_crash_report_class_prefix", "com.google.", 4);
    public static final zzbjo zze;
    public static final zzbjo zzf;

    static {
        zzbjo.zza("gads:sdk_crash_report_enabled", false);
        zze = zzbjo.zza("gads:sdk_crash_report_full_stacktrace", false);
        zzf = zzbjo.zzc("gads:trapped_exception_sample_rate", 0.01d);
    }
}
