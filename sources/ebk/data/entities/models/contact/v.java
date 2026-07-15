package ebk.data.entities.models.contact;

import android.os.Parcelable;
import ebk.data.entities.models.gdpr2.Gdpr2DataCategory;
import ebk.data.entities.models.location.EbkLocation;
import ebk.data.entities.models.location.SelectedLocation;
import ebk.data.entities.models.pro_package_details.ProFeature;
import ebk.data.entities.models.pro_package_details.ProPackageAdditionalPrices;
import ebk.data.entities.models.pro_package_details.ProPackageDetails;
import ebk.data.entities.models.pro_package_details.ProductOverview;
import ebk.data.entities.models.probookingfunnel.BottomSheetEntry;
import ebk.data.entities.models.probookingfunnel.SegmentedControlProTierItem;
import ebk.data.entities.models.product_safety.SafetyWarning;
import ebk.data.entities.models.search.GlobalShippingType;
import ebk.data.entities.models.search.SavedSearch;
import ebk.data.entities.models.search.SearchAdType;
import ebk.data.entities.models.search.SearchData;
import ebk.data.entities.models.search.SearchModel;
import ebk.data.entities.models.store.Store;
import ebk.data.entities.models.store.StoreContactPerson;
import ebk.data.entities.models.store.StoreOpeningHours;
import ebk.data.entities.models.tab_content.ChipsValue;
import ebk.data.entities.models.tab_content.SearchEntry;
import ebk.data.entities.models.tab_content.SearchEntryChildren;
import ebk.data.entities.models.tag.Tag;
import ebk.data.entities.models.tag.TagType;
import ebk.data.entities.models.user_profile.BizBranding;
import ebk.data.entities.models.user_profile.BizCapabilities;
import ebk.data.entities.models.user_profile.BizStatus;
import ebk.data.entities.models.user_profile.GaUserAccountType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ v(int i) {
        this.a = i;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v35 ebk.data.entities.models.search.SavedSearch, still in use, count: 2, list:
          (r2v35 ebk.data.entities.models.search.SavedSearch) from 0x045d: MOVE (r0v29 ebk.data.entities.models.search.SavedSearch) = (r2v35 ebk.data.entities.models.search.SavedSearch) (LINE:1118)
          (r2v35 ebk.data.entities.models.search.SavedSearch) from 0x045a: MOVE (r0v31 ebk.data.entities.models.search.SavedSearch) = (r2v35 ebk.data.entities.models.search.SavedSearch) (LINE:1115)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r36) {
        /*
            Method dump skipped, instruction units count: 1726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.contact.v.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new LegalDisclaimer[i];
            case 1:
                return new LegalDisclaimerExtension[i];
            case 2:
                return new LegalDisclaimerLink[i];
            case 3:
                return new Gdpr2DataCategory[i];
            case 4:
                return new EbkLocation[i];
            case 5:
                return new SelectedLocation[i];
            case 6:
                return new ProFeature[i];
            case 7:
                return new ProPackageAdditionalPrices[i];
            case 8:
                return new ProPackageDetails[i];
            case 9:
                return new ProductOverview[i];
            case 10:
                return new BottomSheetEntry[i];
            case 11:
                return new SegmentedControlProTierItem[i];
            case 12:
                return new SafetyWarning[i];
            case 13:
                return new GlobalShippingType[i];
            case 14:
                return new SavedSearch[i];
            case 15:
                return new SearchAdType[i];
            case 16:
                return new SearchData[i];
            case 17:
                return new SearchModel[i];
            case 18:
                return new Store[i];
            case 19:
                return new StoreContactPerson[i];
            case 20:
                return new StoreOpeningHours[i];
            case 21:
                return new ChipsValue[i];
            case 22:
                return new SearchEntry[i];
            case 23:
                return new SearchEntryChildren[i];
            case 24:
                return new Tag[i];
            case 25:
                return new TagType[i];
            case 26:
                return new BizBranding[i];
            case 27:
                return new BizCapabilities[i];
            case 28:
                return new BizStatus[i];
            default:
                return new GaUserAccountType[i];
        }
    }
}
