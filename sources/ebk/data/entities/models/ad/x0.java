package ebk.data.entities.models.ad;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.ad.medias.AdMedia;
import ebk.data.entities.models.ad.search_histogram.AdsCategory;
import ebk.data.entities.models.ad.search_histogram.AdsCategoryHistogram;
import ebk.data.entities.models.ad.search_histogram.AdsSearchHistogram;
import ebk.data.entities.models.ad.shipping.ShippingOption;
import ebk.data.entities.models.ad.shipping.ShippingOptionSizeGroup;
import ebk.data.entities.models.bundle.AmountDomain;
import ebk.data.entities.models.bundle.BundleDomain;
import ebk.data.entities.models.bundle.BundleFeaturesDomain;
import ebk.data.entities.models.bundle.BundleOptionDomain;
import ebk.data.entities.models.bundle.BundleOptionsDomain;
import ebk.data.entities.models.bundle.BundlePriceDomain;
import ebk.data.entities.models.bundle.FeatureItemDomain;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ x0(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        int iF = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new AdViewport(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
            case 1:
                parcel.getClass();
                return new Attribute(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
            case 2:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                EmbeddedAddress embeddedAddressCreateFromParcel = parcel.readInt() == 0 ? null : EmbeddedAddress.CREATOR.createFromParcel(parcel);
                Price priceCreateFromParcel = Price.CREATOR.createFromParcel(parcel);
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), Attribute.CREATOR.createFromParcel(parcel));
                }
                if (parcel.readInt() != 0) {
                    int i3 = parcel.readInt();
                    arrayList = new ArrayList(i3);
                    while (iF != i3) {
                        iF = androidx.room.coroutines.f.f(AdImage.CREATOR, parcel, arrayList, iF, 1);
                    }
                }
                return new Child(string, string2, embeddedAddressCreateFromParcel, priceCreateFromParcel, linkedHashMap, arrayList);
            case 3:
                parcel.getClass();
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                while (iF != i4) {
                    iF = androidx.room.coroutines.f.f(Child.CREATOR, parcel, arrayList3, iF, 1);
                }
                return new Children(arrayList3, parcel.readInt() != 0 ? LastElementCta.CREATOR.createFromParcel(parcel) : null);
            case 4:
                parcel.getClass();
                return new Embedded(parcel.readInt() == 0 ? null : Parent.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Children.CREATOR.createFromParcel(parcel) : null);
            case 5:
                parcel.getClass();
                return new EmbeddedAddress(parcel.readString(), parcel.readString(), parcel.readString());
            case 6:
                parcel.getClass();
                return new ExtendAdStatus(parcel.readString(), n3.valueOf(parcel.readString()), (Date) parcel.readSerializable(), parcel.readString(), parcel.readLong(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable());
            case 7:
                parcel.getClass();
                return new Feature(parcel.readString(), parcel.readInt() != 0);
            case 8:
                parcel.getClass();
                return new FinancePriceRange(parcel.readInt(), parcel.readInt());
            case 9:
                parcel.getClass();
                return new FinancingDetails(parcel.readString(), FinancePriceRange.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readString());
            case 10:
                parcel.getClass();
                return new Label(parcel.readString(), parcel.readString(), parcel.readString());
            case 11:
                parcel.getClass();
                return new LastElementCta(parcel.readInt() == 0 ? null : v4.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
            case 12:
                parcel.getClass();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                EmbeddedAddress embeddedAddressCreateFromParcel2 = parcel.readInt() == 0 ? null : EmbeddedAddress.CREATOR.createFromParcel(parcel);
                PriceRange priceRangeCreateFromParcel = parcel.readInt() == 0 ? null : PriceRange.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    arrayList2 = new ArrayList(i5);
                    int iF2 = 0;
                    while (iF2 != i5) {
                        iF2 = androidx.room.coroutines.f.f(AdImage.CREATOR, parcel, arrayList2, iF2, 1);
                    }
                }
                ArrayList arrayList4 = arrayList2;
                int i6 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i6);
                int iF3 = 0;
                while (iF3 != i6) {
                    iF3 = androidx.room.coroutines.f.f(Label.CREATOR, parcel, arrayList5, iF3, 1);
                }
                int i7 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    linkedHashMap2.put(parcel.readString(), Attribute.CREATOR.createFromParcel(parcel));
                }
                return new Parent(string3, string4, embeddedAddressCreateFromParcel2, priceRangeCreateFromParcel, arrayList4, arrayList5, linkedHashMap2, parcel.readInt() != 0);
            case 13:
                parcel.getClass();
                return new Price(parcel.readString(), a8.valueOf(parcel.readString()), parcel.readInt() != 0 ? PriceRange.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            case 14:
                parcel.getClass();
                return new PriceRange(parcel.readString(), parcel.readString());
            case 15:
                parcel.getClass();
                return new SortOption(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 16:
                parcel.getClass();
                return new TrackingData(parcel.readString());
            case 17:
                parcel.getClass();
                return new AdMedia(parcel.readString(), parcel.readString(), parcel.readString());
            case 18:
                parcel.getClass();
                return new AdsCategory(parcel.readString(), parcel.readString());
            case 19:
                parcel.getClass();
                int i9 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i9);
                while (iF != i9) {
                    iF = androidx.room.coroutines.f.f(AdsCategory.CREATOR, parcel, arrayList6, iF, 1);
                }
                return new AdsCategoryHistogram(arrayList6);
            case 20:
                parcel.getClass();
                return new AdsSearchHistogram(parcel.readInt() != 0 ? AdsCategoryHistogram.CREATOR.createFromParcel(parcel) : null);
            case 21:
                parcel.getClass();
                return new ShippingOption(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt(), parcel.readInt() != 0);
            case 22:
                parcel.getClass();
                return new ShippingOptionSizeGroup(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 23:
                parcel.getClass();
                return new AmountDomain(parcel.readDouble(), parcel.readString(), parcel.readString());
            case 24:
                parcel.getClass();
                return new BundleDomain(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : BundleOptionsDomain.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? BundleFeaturesDomain.CREATOR.createFromParcel(parcel) : null);
            case 25:
                parcel.getClass();
                String string5 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i10);
                while (iF != i10) {
                    iF = androidx.room.coroutines.f.f(FeatureItemDomain.CREATOR, parcel, arrayList7, iF, 1);
                }
                return new BundleFeaturesDomain(string5, arrayList7);
            case 26:
                parcel.getClass();
                return new BundleOptionDomain(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, BundlePriceDomain.CREATOR.createFromParcel(parcel));
            case 27:
                parcel.getClass();
                String string6 = parcel.readString();
                int i11 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i11);
                while (iF != i11) {
                    iF = androidx.room.coroutines.f.f(BundleOptionDomain.CREATOR, parcel, arrayList8, iF, 1);
                }
                return new BundleOptionsDomain(string6, arrayList8);
            case 28:
                parcel.getClass();
                return new BundlePriceDomain(AmountDomain.CREATOR.createFromParcel(parcel), parcel.readString());
            default:
                parcel.getClass();
                return new FeatureItemDomain(parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new AdViewport[i];
            case 1:
                return new Attribute[i];
            case 2:
                return new Child[i];
            case 3:
                return new Children[i];
            case 4:
                return new Embedded[i];
            case 5:
                return new EmbeddedAddress[i];
            case 6:
                return new ExtendAdStatus[i];
            case 7:
                return new Feature[i];
            case 8:
                return new FinancePriceRange[i];
            case 9:
                return new FinancingDetails[i];
            case 10:
                return new Label[i];
            case 11:
                return new LastElementCta[i];
            case 12:
                return new Parent[i];
            case 13:
                return new Price[i];
            case 14:
                return new PriceRange[i];
            case 15:
                return new SortOption[i];
            case 16:
                return new TrackingData[i];
            case 17:
                return new AdMedia[i];
            case 18:
                return new AdsCategory[i];
            case 19:
                return new AdsCategoryHistogram[i];
            case 20:
                return new AdsSearchHistogram[i];
            case 21:
                return new ShippingOption[i];
            case 22:
                return new ShippingOptionSizeGroup[i];
            case 23:
                return new AmountDomain[i];
            case 24:
                return new BundleDomain[i];
            case 25:
                return new BundleFeaturesDomain[i];
            case 26:
                return new BundleOptionDomain[i];
            case 27:
                return new BundleOptionsDomain[i];
            case 28:
                return new BundlePriceDomain[i];
            default:
                return new FeatureItemDomain[i];
        }
    }
}
