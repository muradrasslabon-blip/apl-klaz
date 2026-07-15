package ebk.util.ui;

import com.adjust.sdk.Constants;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import ebk.design.compose.components.icons.KdsIconography;
import java.util.HashMap;
import kotlin.collections.p0;
import kotlin.m;
import kotlin.text.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final HashMap a = p0.c(new m(0, new KdsIconography.DrawableRes(R.drawable.kds_category_home_more)), new m(297, new KdsIconography.DrawableRes(R.drawable.kds_category_home_services)), new m(272, new KdsIconography.DrawableRes(R.drawable.kds_category_home_give_away)), new m(235, new KdsIconography.DrawableRes(R.drawable.kds_category_home_courses)), new m(73, new KdsIconography.DrawableRes(R.drawable.kds_category_home_music_film_book)), new m(161, new KdsIconography.DrawableRes(R.drawable.kds_category_home_electronic)), new m(153, new KdsIconography.DrawableRes(R.drawable.kds_category_home_fashion)), new m(102, new KdsIconography.DrawableRes(R.drawable.kds_category_home_jobs)), new m(195, new KdsIconography.DrawableRes(R.drawable.kds_category_home_real_estate)), new m(130, new KdsIconography.DrawableRes(R.drawable.kds_category_home_pets)), new m(80, new KdsIconography.DrawableRes(R.drawable.kds_category_home_house_and_garden)), new m(Integer.valueOf(ModuleDescriptor.MODULE_VERSION), new KdsIconography.DrawableRes(R.drawable.kds_category_home_leisure)), new m(231, new KdsIconography.DrawableRes(R.drawable.kds_category_home_tickets)), new m(210, new KdsIconography.DrawableRes(R.drawable.kds_category_home_mobility)), new m(17, new KdsIconography.DrawableRes(R.drawable.kds_category_home_family)), new m(Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE), new KdsIconography.DrawableRes(R.drawable.kds_category_home_nachbarschaftshilfe)));

    public static KdsIconography.DrawableRes a(String str) {
        str.getClass();
        Integer numJ = v.j(10, str);
        if (numJ != null) {
            KdsIconography.DrawableRes drawableRes = (KdsIconography.DrawableRes) a.get(Integer.valueOf(numJ.intValue()));
            if (drawableRes != null) {
                return drawableRes;
            }
        }
        return new KdsIconography.DrawableRes(R.drawable.ka_category_for_you);
    }
}
