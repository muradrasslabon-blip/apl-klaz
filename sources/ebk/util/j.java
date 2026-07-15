package ebk.util;

import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static NumberFormat a(int i) {
        Locale locale = Locale.US;
        RoundingMode roundingMode = RoundingMode.DOWN;
        locale.getClass();
        roundingMode.getClass();
        NumberFormat numberFormat = NumberFormat.getInstance(locale);
        numberFormat.setMinimumFractionDigits(i);
        numberFormat.setMaximumFractionDigits(i);
        numberFormat.setRoundingMode(roundingMode);
        numberFormat.setGroupingUsed(false);
        return numberFormat;
    }
}
