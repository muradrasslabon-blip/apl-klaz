package ebk.design.android.custom_views.form_controls.textwatchers;

import java.util.regex.Pattern;
import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final m a = new m("[^0-9]");
    public static final m b;

    static {
        Pattern.compile("\\s").getClass();
        b = new m("^[A-Za-z]{0,2}|[A-Za-z]{2}[0-9\\s]{0,40}$");
    }
}
