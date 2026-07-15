package atd.g;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Application b;

    public /* synthetic */ f(Application application, int i) {
        this.a = i;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Application application = this.b;
        switch (i) {
            case 0:
                return BuildConfig.getMessageVersion(application);
            case 1:
                return BuildConfig.parseHexColorCode(application);
            case 2:
                return BuildConfig.getHeadingTextColor(application);
            case 3:
                return BuildConfig.ExpandableInfoCustomization(application);
            case 4:
                return BuildConfig.requireNonEmpty(application);
            case 5:
                return BuildConfig.getHeadingTextFontSize(application);
            case 6:
                return BuildConfig.setHeadingTextColor(application);
            case 7:
                return BuildConfig.setHeadingTextFontName(application);
            case 8:
                return BuildConfig.setHeadingTextFontSize(application);
            case 9:
                return BuildConfig.getHeadingTextFontName(application);
            case 10:
                return BuildConfig.Customization(application);
            case 11:
                return BuildConfig.getTextColor(application);
            case 12:
                return BuildConfig.setTextFontSize(application);
            case 13:
                return BuildConfig.getTextFontSize(application);
            case 14:
                return BuildConfig.setTextColor(application);
            case 15:
                return BuildConfig.setTextFontName(application);
            case 16:
                return BuildConfig.getTextFontName(application);
            case 17:
                return BuildConfig.requireHexColorCode(application);
            case 18:
                return BuildConfig.requireNonNegative(application);
            case 19:
                return BuildConfig.setExpandableInfoCustomization(application);
            case 20:
                return BuildConfig.getExpandableInfoCustomization(application);
            case 21:
                return BuildConfig.getOrCreateButtonCustomization(application);
            case 22:
                return BuildConfig.setTintColor(application);
            default:
                return BuildConfig.getOrCreateCustomization(application);
        }
    }
}
