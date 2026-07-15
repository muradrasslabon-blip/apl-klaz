package ebk.ui.auth.authentication.state;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.coroutines.f;
import ebk.data.entities.models.Article;
import ebk.data.entities.models.ad.Ad;
import ebk.ui.auth.authentication.h;
import ebk.ui.auth.authentication.i;
import ebk.ui.auth.blocking.IPBlockedDialogInitData;
import ebk.ui.book_features.BookFeaturesInitData;
import ebk.ui.book_features.BookFeaturesResult$Cancelled;
import ebk.ui.book_features.BookFeaturesResult$Failure;
import ebk.ui.book_features.BookFeaturesResult$PaymentCancelled;
import ebk.ui.book_features.BookFeaturesResult$Success;
import ebk.ui.book_features.article_info.ArticleInfoInitData;
import ebk.ui.book_features.article_info.ArticleInfoResult;
import ebk.ui.book_features.article_info.state.ArticleInfoModelState;
import ebk.ui.book_features.availability_radius.AvailabilityRadiusInitData;
import ebk.ui.book_features.availability_radius.AvailabilityRadiusResultData;
import ebk.ui.book_features_pay.BookFeaturesPaymentInitData;
import ebk.ui.bottom_nav.BottomNavInitData;
import ebk.ui.bottom_nav.favorites.FavoritesModelState;
import ebk.ui.bottom_sheets.AdDescriptionBottomSheetInitData;
import ebk.ui.bottom_sheets.state.AdDescriptionBottomSheetModelState;
import ebk.ui.bundle_stripe_payment.BundleStripePaymentInitData;
import ebk.ui.bundle_stripe_payment.state.BundleStripePaymentViewModelState;
import ebk.ui.c2b_realestate.sell.sell_house.SellHouseInitData;
import ebk.ui.category.category_bottom_sheet.CategoryBottomSheetInitData;
import ebk.ui.ces.CESDialogInitData;
import ebk.ui.common.alert_dialog.AlertDialogInitData;
import ebk.ui.common.alert_dialog.AlertDialogResult;
import ebk.ui.common.custom_tab.CustomTabInitData;
import ebk.ui.common.image_gallery.ImageGalleryInitData;
import ebk.ui.common.pick_document.PickDocumentInitData;
import ebk.ui.common.pick_document.PickDocumentResult;
import ebk.ui.common.text_input.GetTextInputInitData;
import ebk.ui.payment.payment_features.PaymentItem;
import ebk.util.inline_values.ColorRes;
import ebk.util.inline_values.DrawableRes;
import ebk.util.inline_values.StringRes;
import ebk.util.inline_values.StyleRes;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return AuthErrorType.valueOf(parcel.readString());
            case 1:
                parcel.getClass();
                boolean z2 = parcel.readInt() != 0;
                ebk.ui.auth.authentication.d dVarValueOf = ebk.ui.auth.authentication.d.valueOf(parcel.readString());
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(ebk.ui.auth.authentication.d.valueOf(parcel.readString()));
                }
                return new AuthenticationModelState(z2, dVarValueOf, arrayList, ebk.ui.auth.authentication.c.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (Intent) parcel.readParcelable(AuthenticationModelState.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : h.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0, parcel.readInt() == 0 ? null : AuthErrorType.CREATOR.createFromParcel(parcel), ebk.ui.custom_views.pwd_security.a.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : i.valueOf(parcel.readString()), parcel.readInt() != 0 ? AuthError.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
            case 2:
                parcel.getClass();
                return new IPBlockedDialogInitData(parcel.readString());
            case 3:
                parcel.getClass();
                return new BookFeaturesInitData(ebk.ui.book_features.entities.c.valueOf(parcel.readString()), (Ad) parcel.readParcelable(BookFeaturesInitData.class.getClassLoader()), parcel.createStringArrayList(), parcel.createStringArrayList());
            case 4:
                parcel.getClass();
                parcel.readInt();
                return BookFeaturesResult$Cancelled.a;
            case 5:
                parcel.getClass();
                return new BookFeaturesResult$Failure((Throwable) parcel.readSerializable());
            case 6:
                parcel.getClass();
                parcel.readInt();
                return BookFeaturesResult$PaymentCancelled.a;
            case 7:
                parcel.getClass();
                return new BookFeaturesResult$Success(parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0);
            case 8:
                parcel.getClass();
                return new ArticleInfoInitData((Ad) parcel.readParcelable(ArticleInfoInitData.class.getClassLoader()), (Article) parcel.readParcelable(ArticleInfoInitData.class.getClassLoader()), parcel.readInt() != 0);
            case 9:
                parcel.getClass();
                return new ArticleInfoResult(parcel.readString());
            case 10:
                parcel.getClass();
                return new ArticleInfoModelState((Ad) parcel.readParcelable(ArticleInfoModelState.class.getClassLoader()), (Article) parcel.readParcelable(ArticleInfoModelState.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 11:
                parcel.getClass();
                return new AvailabilityRadiusInitData(parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt() != 0);
            case 12:
                parcel.getClass();
                return new AvailabilityRadiusResultData(parcel.readDouble());
            case 13:
                parcel.getClass();
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                while (iF != i3) {
                    iF = f.f(PaymentItem.CREATOR, parcel, arrayList2, iF, 1);
                }
                return new BookFeaturesPaymentInitData(arrayList2);
            case 14:
                parcel.getClass();
                return new BottomNavInitData(parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0);
            case 15:
                parcel.getClass();
                return new FavoritesModelState(parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0);
            case 16:
                parcel.getClass();
                return new AdDescriptionBottomSheetInitData(parcel.readString(), parcel.readString(), parcel.readString());
            case 17:
                parcel.getClass();
                return new AdDescriptionBottomSheetModelState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 18:
                parcel.getClass();
                return new BundleStripePaymentInitData((Ad) parcel.readParcelable(BundleStripePaymentInitData.class.getClassLoader()), parcel.readString(), parcel.readString());
            case 19:
                parcel.getClass();
                Ad ad = (Ad) parcel.readParcelable(BundleStripePaymentViewModelState.class.getClassLoader());
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                boolean z3 = true;
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = true;
                    z3 = false;
                }
                return new BundleStripePaymentViewModelState(ad, string, string2, string3, string4, string5, z3, parcel.readInt() != 0 ? z : false);
            case 20:
                parcel.getClass();
                parcel.readInt();
                return new SellHouseInitData();
            case 21:
                parcel.getClass();
                parcel.readInt();
                return new CategoryBottomSheetInitData();
            case 22:
                parcel.getClass();
                return new CESDialogInitData(parcel.readInt(), (Ad) parcel.readParcelable(CESDialogInitData.class.getClassLoader()), ebk.core.tracking.meridian.constants.f.valueOf(parcel.readString()), ebk.data.entities.models.ces.h.valueOf(parcel.readString()));
            case 23:
                parcel.getClass();
                Parcelable.Creator<StringRes> creator = StringRes.CREATOR;
                int i4 = creator.createFromParcel(parcel).a;
                int i5 = creator.createFromParcel(parcel).a;
                int i6 = DrawableRes.CREATOR.createFromParcel(parcel).a;
                int i7 = creator.createFromParcel(parcel).a;
                Parcelable.Creator<ColorRes> creator2 = ColorRes.CREATOR;
                return new AlertDialogInitData(i4, i5, i6, i7, creator2.createFromParcel(parcel).a, creator.createFromParcel(parcel).a, creator2.createFromParcel(parcel).a, parcel.readInt() != 0 ? 1 : 0, StyleRes.CREATOR.createFromParcel(parcel).a);
            case 24:
                parcel.getClass();
                return new AlertDialogResult(ebk.ui.common.alert_dialog.d.valueOf(parcel.readString()));
            case 25:
                parcel.getClass();
                return new CustomTabInitData(parcel.readString(), ebk.i.valueOf(parcel.readString()));
            case 26:
                parcel.getClass();
                return new ImageGalleryInitData(parcel.readInt(), kotlin.d.i(parcel.createStringArrayList()));
            case 27:
                parcel.getClass();
                return new PickDocumentInitData(parcel.createStringArrayList());
            case 28:
                parcel.getClass();
                return new PickDocumentResult((Uri) parcel.readParcelable(PickDocumentResult.class.getClassLoader()), parcel.readString(), parcel.readLong());
            default:
                parcel.getClass();
                return new GetTextInputInitData(ebk.ui.common.text_input.validators.a.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new AuthErrorType[i];
            case 1:
                return new AuthenticationModelState[i];
            case 2:
                return new IPBlockedDialogInitData[i];
            case 3:
                return new BookFeaturesInitData[i];
            case 4:
                return new BookFeaturesResult$Cancelled[i];
            case 5:
                return new BookFeaturesResult$Failure[i];
            case 6:
                return new BookFeaturesResult$PaymentCancelled[i];
            case 7:
                return new BookFeaturesResult$Success[i];
            case 8:
                return new ArticleInfoInitData[i];
            case 9:
                return new ArticleInfoResult[i];
            case 10:
                return new ArticleInfoModelState[i];
            case 11:
                return new AvailabilityRadiusInitData[i];
            case 12:
                return new AvailabilityRadiusResultData[i];
            case 13:
                return new BookFeaturesPaymentInitData[i];
            case 14:
                return new BottomNavInitData[i];
            case 15:
                return new FavoritesModelState[i];
            case 16:
                return new AdDescriptionBottomSheetInitData[i];
            case 17:
                return new AdDescriptionBottomSheetModelState[i];
            case 18:
                return new BundleStripePaymentInitData[i];
            case 19:
                return new BundleStripePaymentViewModelState[i];
            case 20:
                return new SellHouseInitData[i];
            case 21:
                return new CategoryBottomSheetInitData[i];
            case 22:
                return new CESDialogInitData[i];
            case 23:
                return new AlertDialogInitData[i];
            case 24:
                return new AlertDialogResult[i];
            case 25:
                return new CustomTabInitData[i];
            case 26:
                return new ImageGalleryInitData[i];
            case 27:
                return new PickDocumentInitData[i];
            case 28:
                return new PickDocumentResult[i];
            default:
                return new GetTextInputInitData[i];
        }
    }
}
