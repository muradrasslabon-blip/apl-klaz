package com.adyen.threeds2.customization;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ToolbarCustomization extends Customization {
    private String mBackgroundColorCode;
    private String mButtonText;
    private String mHeaderText;

    public final String getBackgroundColor() {
        return this.mBackgroundColorCode;
    }

    public final String getButtonText() {
        return this.mButtonText;
    }

    public final String getHeaderText() {
        return this.mHeaderText;
    }

    public final void setBackgroundColor(String str) {
        this.mBackgroundColorCode = requireHexColorCode(str);
    }

    public final void setButtonText(String str) {
        this.mButtonText = requireNonEmpty("buttonText", str);
    }

    public final void setHeaderText(String str) {
        this.mHeaderText = requireNonEmpty("headerText", str);
    }
}
