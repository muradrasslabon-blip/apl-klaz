package ebk.design.android.custom_views;

import com.ebay.kleinanzeigen.R;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final Map a;
    public static final Map b;

    static {
        Integer numValueOf = Integer.valueOf(R.style.Button_Primary);
        Integer numValueOf2 = Integer.valueOf(R.attr.buttonStylePrimary);
        m mVar = new m(numValueOf, numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.style.Button_Secondary);
        Integer numValueOf4 = Integer.valueOf(R.attr.buttonStyleSecondary);
        m mVar2 = new m(numValueOf3, numValueOf4);
        Integer numValueOf5 = Integer.valueOf(R.style.Button_Critical);
        Integer numValueOf6 = Integer.valueOf(R.attr.buttonStyleCritical);
        m mVar3 = new m(numValueOf5, numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.style.Button_Tertiary);
        Integer numValueOf8 = Integer.valueOf(R.attr.buttonStyleTertiary);
        m mVar4 = new m(numValueOf7, numValueOf8);
        Integer numValueOf9 = Integer.valueOf(R.style.Button_Ghost);
        Integer numValueOf10 = Integer.valueOf(R.attr.buttonStyleGhost);
        a = p0.d(mVar, mVar2, mVar3, mVar4, new m(numValueOf9, numValueOf10));
        m mVar5 = new m(numValueOf2, Integer.valueOf(R.color.kds_sema_color_on_primary));
        Integer numValueOf11 = Integer.valueOf(R.color.kds_sema_color_interactive);
        b = p0.d(mVar5, new m(numValueOf4, numValueOf11), new m(numValueOf6, Integer.valueOf(R.color.kds_sema_color_critical)), new m(numValueOf8, Integer.valueOf(R.color.kds_sema_color_on_surface)), new m(numValueOf10, numValueOf11));
    }
}
