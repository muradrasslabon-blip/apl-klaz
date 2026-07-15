package com.google.android.ads.mediationtestsuite.viewmodels;

import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum TestState {
    ERROR(2131231094, R.color.gmts_error, "ERROR", R.color.gmts_error_bg, R.string.gmts_not_found),
    WARNING(2131231104, R.color.gmts_warning, "WARNING", R.color.gmts_warning_bg, R.string.gmts_found),
    OK(2131231090, R.color.gmts_ok, "OK", R.color.gmts_ok_bg, R.string.gmts_found),
    INFO(2131231095, R.color.gmts_light_gray, "INFO", R.color.gmts_recycler_header, R.string.gmts_found);

    private final int backgroundColorResId;
    private final int drawableResourceId;
    private final int existenceMessageResId;
    private final int imageTintColorResId;
    private final int orderValue;

    TestState(int i, int i2, String str, int i3, int i4) {
        this.drawableResourceId = i;
        this.imageTintColorResId = i2;
        this.backgroundColorResId = i3;
        this.orderValue = i;
        this.existenceMessageResId = i4;
    }

    public final int a() {
        return this.backgroundColorResId;
    }

    public final int b() {
        return this.drawableResourceId;
    }

    public final int c() {
        return this.existenceMessageResId;
    }

    public final int d() {
        return this.imageTintColorResId;
    }

    public final int e() {
        return this.orderValue;
    }
}
