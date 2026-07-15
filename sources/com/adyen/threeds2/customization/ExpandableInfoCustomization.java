package com.adyen.threeds2.customization;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableInfoCustomization extends Customization {
    private String mBorderColorCode;
    private String mExpandedStateIndicatorColorCode;
    private String mHeadingTextColorCode;
    private String mHeadingTextFontName;
    private String mHighlightedBackgroundColorCode;
    private int mHeadingTextFontSize = -1;
    private int mBorderWidth = -1;

    public final String getBorderColor() {
        return this.mBorderColorCode;
    }

    public final int getBorderWidth() {
        return this.mBorderWidth;
    }

    public final String getExpandedStateIndicatorColor() {
        return this.mExpandedStateIndicatorColorCode;
    }

    public final String getHeadingTextColor() {
        return this.mHeadingTextColorCode;
    }

    public final String getHeadingTextFontName() {
        return this.mHeadingTextFontName;
    }

    public final int getHeadingTextFontSize() {
        return this.mHeadingTextFontSize;
    }

    public final String getHighlightedBackgroundColor() {
        return this.mHighlightedBackgroundColorCode;
    }

    public final void setBorderColor(String str) {
        this.mBorderColorCode = requireHexColorCode(str);
    }

    public final void setBorderWidth(int i) {
        this.mBorderWidth = requireNonNegative("borderWidth", i).intValue();
    }

    public final void setExpandStateIndicatorColor(String str) {
        this.mExpandedStateIndicatorColorCode = requireHexColorCode(str);
    }

    public final void setHeadingTextColor(String str) {
        this.mHeadingTextColorCode = requireHexColorCode(str);
    }

    public final void setHeadingTextFontName(String str) {
        this.mHeadingTextFontName = requireNonEmpty("fontName", str);
    }

    public final void setHeadingTextFontSize(int i) {
        this.mHeadingTextFontSize = requireNonNegative("fontSize", i).intValue();
    }

    public final void setHighlightedBackgroundColor(String str) {
        this.mHighlightedBackgroundColorCode = requireHexColorCode(str);
    }
}
