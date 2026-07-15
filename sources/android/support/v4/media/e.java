package android.support.v4.media;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.g;
import android.support.v4.os.ResultReceiver;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import androidx.versionedparcelable.ParcelImpl;
import com.adyen.checkout.action.core.GenericActionConfiguration;
import com.adyen.checkout.adyen3ds2.Adyen3DS2Configuration;
import com.adyen.checkout.adyen3ds2.internal.data.model.ChallengeToken;
import com.adyen.checkout.adyen3ds2.internal.data.model.FingerprintToken;
import com.adyen.checkout.adyen3ds2.internal.data.model.SubmitFingerprintRequest;
import com.adyen.checkout.adyen3ds2.internal.data.model.SubmitFingerprintResponse;
import com.adyen.checkout.await.AwaitConfiguration;
import com.adyen.checkout.card.AddressConfiguration;
import com.adyen.checkout.card.CardConfiguration;
import com.adyen.checkout.card.InstallmentConfiguration;
import com.adyen.checkout.card.internal.data.model.BinLookupRequest;
import com.adyen.checkout.card.internal.data.model.BinLookupResponse;
import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.card.n;
import com.adyen.checkout.card.o;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.Address;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.AnalyticsConfiguration;
import com.adyen.checkout.components.core.AppData;
import com.adyen.checkout.components.core.BalanceResult;
import com.adyen.checkout.components.core.Configuration;
import com.adyen.checkout.components.core.InputDetail;
import com.adyen.checkout.components.core.Installments;
import com.adyen.checkout.components.core.Item;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.customization.UiCustomization;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        ArrayList arrayList;
        int iF = 0;
        int iF2 = 0;
        android.support.v4.os.b bVar = null;
        ArrayList arrayList2 = null;
        JSONObject jSONObject = null;
        ArrayList arrayList3 = null;
        switch (this.a) {
            case 0:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new e(0);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 1:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras = g.b(extras);
                }
                Uri mediaUri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (mediaUri == null) {
                    bundle = extras;
                } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    bundle = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = extras;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.i = mediaDescription;
                return mediaDescriptionCompat;
            case 2:
                return new MediaMetadataCompat(parcel);
            case 3:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 4:
                ResultReceiver resultReceiver = new ResultReceiver();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = android.support.v4.os.c.b;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(android.support.v4.os.b.Q);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof android.support.v4.os.b)) {
                        android.support.v4.os.a aVar = new android.support.v4.os.a();
                        aVar.a = strongBinder;
                        bVar = aVar;
                    } else {
                        bVar = (android.support.v4.os.b) iInterfaceQueryLocalInterface;
                    }
                }
                resultReceiver.a = bVar;
                return resultReceiver;
            case 5:
                parcel.getClass();
                return new ActivityResult(parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
            case 6:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new IntentSenderRequest((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 7:
                return new DrmInitData(parcel);
            case 8:
                return new StreamKey(parcel);
            case 9:
                return new ParcelImpl(parcel);
            case 10:
                parcel.getClass();
                Locale locale = (Locale) parcel.readSerializable();
                Environment environment = (Environment) parcel.readParcelable(GenericActionConfiguration.class.getClassLoader());
                String string = parcel.readString();
                AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) parcel.readParcelable(GenericActionConfiguration.class.getClassLoader());
                Amount amount = (Amount) parcel.readParcelable(GenericActionConfiguration.class.getClassLoader());
                int i2 = parcel.readInt();
                HashMap map = new HashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    map.put(parcel.readSerializable(), parcel.readParcelable(GenericActionConfiguration.class.getClassLoader()));
                }
                return new GenericActionConfiguration(locale, environment, string, analyticsConfiguration, amount, map);
            case 11:
                parcel.getClass();
                return new Adyen3DS2Configuration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(Adyen3DS2Configuration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(Adyen3DS2Configuration.class.getClassLoader()), (Amount) parcel.readParcelable(Adyen3DS2Configuration.class.getClassLoader()), (UiCustomization) parcel.readParcelable(Adyen3DS2Configuration.class.getClassLoader()), parcel.readString());
            case 12:
                parcel.getClass();
                return new ChallengeToken(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 13:
                parcel.getClass();
                return new FingerprintToken(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 14:
                parcel.getClass();
                return new SubmitFingerprintRequest(parcel.readString(), parcel.readString());
            case 15:
                parcel.getClass();
                return new SubmitFingerprintResponse((Action) parcel.readParcelable(SubmitFingerprintResponse.class.getClassLoader()), parcel.readString(), parcel.readString());
            case 16:
                parcel.getClass();
                return new AwaitConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(AwaitConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(AwaitConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(AwaitConfiguration.class.getClassLoader()));
            case 17:
                parcel.getClass();
                Locale locale2 = (Locale) parcel.readSerializable();
                Environment environment2 = (Environment) parcel.readParcelable(CardConfiguration.class.getClassLoader());
                String string2 = parcel.readString();
                AnalyticsConfiguration analyticsConfiguration2 = (AnalyticsConfiguration) parcel.readParcelable(CardConfiguration.class.getClassLoader());
                Amount amount2 = (Amount) parcel.readParcelable(CardConfiguration.class.getClassLoader());
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
                Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i4 = parcel.readInt();
                    arrayList = new ArrayList(i4);
                    int iG = 0;
                    while (iG != i4) {
                        iG = androidx.room.coroutines.f.g(CardConfiguration.class, parcel, arrayList, iG, 1);
                    }
                }
                return new CardConfiguration(locale2, environment2, string2, analyticsConfiguration2, amount2, boolValueOf, boolValueOf2, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : o.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : n.valueOf(parcel.readString()), parcel.readInt() != 0 ? InstallmentConfiguration.CREATOR.createFromParcel(parcel) : null, (AddressConfiguration) parcel.readParcelable(CardConfiguration.class.getClassLoader()), (GenericActionConfiguration) parcel.readParcelable(CardConfiguration.class.getClassLoader()));
            case 18:
                parcel.getClass();
                return new BinLookupRequest(parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
            case 19:
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    arrayList3 = new ArrayList(i5);
                    while (iF2 != i5) {
                        iF2 = androidx.room.coroutines.f.f(Brand.CREATOR, parcel, arrayList3, iF2, 1);
                    }
                }
                return new BinLookupResponse(arrayList3, parcel.readString(), parcel.readString());
            case 20:
                parcel.getClass();
                return new Brand(parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                String string3 = parcel.readString();
                int i6 = parcel.readInt();
                if (i6 != 0) {
                    if (i6 != 1) {
                        com.google.gson.internal.b.n("Invalid flag.");
                        return null;
                    }
                    String string4 = parcel.readString();
                    if (string4 == null) {
                        string4 = "";
                    }
                    jSONObject = new JSONObject(string4);
                }
                return new ActionComponentData(string3, jSONObject);
            case 22:
                parcel.getClass();
                return new Address(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 23:
                parcel.getClass();
                return new Amount(parcel.readString(), parcel.readLong());
            case 24:
                parcel.getClass();
                return new AnalyticsConfiguration(parcel.readInt() != 0 ? com.adyen.checkout.components.core.e.valueOf(parcel.readString()) : null);
            case 25:
                parcel.getClass();
                return new AppData(parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new BalanceResult(parcel.readInt() == 0 ? null : Amount.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Amount.CREATOR.createFromParcel(parcel) : null);
            case 27:
                parcel.getClass();
                return new Configuration(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 28:
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    int i7 = parcel.readInt();
                    arrayList2 = new ArrayList(i7);
                    while (iF != i7) {
                        iF = androidx.room.coroutines.f.f(Item.CREATOR, parcel, arrayList2, iF, 1);
                    }
                }
                return new InputDetail(arrayList2);
            default:
                parcel.getClass();
                return new Installments(parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new MediaBrowserCompat$MediaItem[i];
            case 1:
                return new MediaDescriptionCompat[i];
            case 2:
                return new MediaMetadataCompat[i];
            case 3:
                return new RatingCompat[i];
            case 4:
                return new ResultReceiver[i];
            case 5:
                return new ActivityResult[i];
            case 6:
                return new IntentSenderRequest[i];
            case 7:
                return new DrmInitData[i];
            case 8:
                return new StreamKey[i];
            case 9:
                return new ParcelImpl[i];
            case 10:
                return new GenericActionConfiguration[i];
            case 11:
                return new Adyen3DS2Configuration[i];
            case 12:
                return new ChallengeToken[i];
            case 13:
                return new FingerprintToken[i];
            case 14:
                return new SubmitFingerprintRequest[i];
            case 15:
                return new SubmitFingerprintResponse[i];
            case 16:
                return new AwaitConfiguration[i];
            case 17:
                return new CardConfiguration[i];
            case 18:
                return new BinLookupRequest[i];
            case 19:
                return new BinLookupResponse[i];
            case 20:
                return new Brand[i];
            case 21:
                return new ActionComponentData[i];
            case 22:
                return new Address[i];
            case 23:
                return new Amount[i];
            case 24:
                return new AnalyticsConfiguration[i];
            case 25:
                return new AppData[i];
            case 26:
                return new BalanceResult[i];
            case 27:
                return new Configuration[i];
            case 28:
                return new InputDetail[i];
            default:
                return new Installments[i];
        }
    }
}
