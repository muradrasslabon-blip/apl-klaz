package atd.g;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Application b;

    public /* synthetic */ c(Application application, int i) {
        this.a = i;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Application application = this.b;
        switch (i) {
            case 0:
                return BuildConfig.setInputLabelTextFontSize(application);
            case 1:
                return BuildConfig.setInputLabelTextColor(application);
            case 2:
                return BuildConfig.getInputLabelTextFontSize(application);
            case 3:
                return BuildConfig.setInputLabelTextFontName(application);
            case 4:
                return BuildConfig.getInputLabelTextFontName(application);
            case 5:
                return BuildConfig.getSelectionIndicatorTintColor(application);
            case 6:
                return BuildConfig.setStatusBarColor(application);
            case 7:
                return BuildConfig.SelectionItemCustomization(application);
            case 8:
                return BuildConfig.getExpandedStateIndicatorColor(application);
            case 9:
                return BuildConfig.getBorderWidth(application);
            case 10:
                return BuildConfig.setBorderWidth(application);
            case 11:
                return BuildConfig.getBorderColor(application);
            case 12:
                return BuildConfig.setHighlightedBackgroundColor(application);
            case 13:
                return BuildConfig.getHighlightedBackgroundColor(application);
            case 14:
                return BuildConfig.LabelCustomization(application);
            case 15:
                return BuildConfig.getInputLabelTextColor(application);
            case 16:
                return BuildConfig.setExpandStateIndicatorColor(application);
            case 17:
                return BuildConfig.setBackgroundColor(application);
            case 18:
                return BuildConfig.getBackgroundColor(application);
            case 19:
                return BuildConfig.valueOf(application);
            case 20:
                return BuildConfig.parseTypeface(application);
            case 21:
                return BuildConfig.setCornerRadius(application);
            case 22:
                return BuildConfig.UiCustomizationButtonType(application);
            case 23:
                return BuildConfig.ScreenCustomization(application);
            case 24:
                return BuildConfig.getButtonText(application);
            case 25:
                return BuildConfig.UiCustomization(application);
            case 26:
                return BuildConfig.getButtonCustomization(application);
            case 27:
                return BuildConfig.getToolbarCustomization(application);
            case 28:
                return BuildConfig.setScreenCustomization(application);
            default:
                return BuildConfig.setButtonCustomization(application);
        }
    }
}
