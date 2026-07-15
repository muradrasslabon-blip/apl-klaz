package com.adyen.threeds2.customization;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ButtonCustomization extends Customization {
    private String mBackgroundColorCode;
    private int mCornerRadius = -1;

    public final String getBackgroundColor() {
        return this.mBackgroundColorCode;
    }

    public final int getCornerRadius() {
        return this.mCornerRadius;
    }

    public final void setBackgroundColor(String str) {
        this.mBackgroundColorCode = requireHexColorCode(str);
    }

    public final void setCornerRadius(int i) {
        this.mCornerRadius = requireNonNegative("cornerRadius", i).intValue();
    }
}
