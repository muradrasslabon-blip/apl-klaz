package com.adyen.checkout.sessions.core.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.AnalyticsConfiguration;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionSetupConfiguration;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.checkout.voucher.VoucherConfiguration;
import com.auth0.android.provider.BrowserPicker;
import com.auth0.android.provider.CustomTabsOptions;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ i(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new SessionCancelOrderResponse(parcel.readString(), parcel.readString());
            case 1:
                parcel.getClass();
                return new SessionDetails(parcel.readString(), parcel.readString(), (Amount) parcel.readParcelable(SessionDetails.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? SessionSetupConfiguration.CREATOR.createFromParcel(parcel) : null, parcel.readString(), (Environment) parcel.readParcelable(SessionDetails.class.getClassLoader()), parcel.readString());
            case 2:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                if (i != 0) {
                    if (i != 1) {
                        com.google.gson.internal.b.n("Invalid flag.");
                        return null;
                    }
                    String string3 = parcel.readString();
                    if (string3 == null) {
                        string3 = "";
                    }
                    jSONObject = new JSONObject(string3);
                }
                return new SessionDetailsRequest(string, string2, jSONObject);
            case 3:
                parcel.getClass();
                return new SessionDetailsResponse(parcel.readString(), parcel.readString(), parcel.readString(), (Action) parcel.readParcelable(SessionDetailsResponse.class.getClassLoader()), parcel.readString(), (OrderResponse) parcel.readParcelable(SessionDetailsResponse.class.getClassLoader()));
            case 4:
                parcel.getClass();
                return new SessionDisableTokenRequest(parcel.readString(), parcel.readString());
            case 5:
                parcel.getClass();
                return new SessionDisableTokenResponse(parcel.readString());
            case 6:
                parcel.getClass();
                return new SessionOrderRequest(parcel.readString());
            case 7:
                parcel.getClass();
                return new SessionOrderResponse(parcel.readString(), parcel.readString(), parcel.readString());
            case 8:
                parcel.getClass();
                return new SessionPaymentsRequest(parcel.readString(), (PaymentComponentData) parcel.readParcelable(SessionPaymentsRequest.class.getClassLoader()));
            case 9:
                parcel.getClass();
                return new SessionPaymentsResponse(parcel.readString(), parcel.readString(), parcel.readString(), (Action) parcel.readParcelable(SessionPaymentsResponse.class.getClassLoader()), (OrderResponse) parcel.readParcelable(SessionPaymentsResponse.class.getClassLoader()), parcel.readString());
            case 10:
                parcel.getClass();
                return new SessionSetupRequest(parcel.readString(), (OrderRequest) parcel.readParcelable(SessionSetupRequest.class.getClassLoader()));
            case 11:
                parcel.getClass();
                return new AddressItem(parcel.readString(), parcel.readString());
            case 12:
                parcel.getClass();
                return new VoucherConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(VoucherConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(VoucherConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(VoucherConfiguration.class.getClassLoader()));
            case 13:
                return new BrowserPicker(parcel);
            case 14:
                return new CustomTabsOptions(parcel);
            case 15:
                return new WrappedParcelable(parcel);
            case 16:
                return new Format(parcel);
            case 17:
                String string4 = parcel.readString();
                string4.getClass();
                return new AppInfoTable(parcel.readInt(), string4);
            case 18:
                return new EventMessage(parcel);
            case 19:
                return new PictureFrame(parcel);
            case 20:
                return new VorbisComment(parcel);
            case 21:
                return new IcyHeaders(parcel);
            case 22:
                return new IcyInfo(parcel);
            case 23:
                return new ApicFrame(parcel);
            case 24:
                return new BinaryFrame(parcel);
            case 25:
                return new ChapterFrame(parcel);
            case 26:
                return new ChapterTocFrame(parcel);
            case 27:
                return new CommentFrame(parcel);
            case 28:
                return new GeobFrame(parcel);
            default:
                return new InternalFrame(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new SessionCancelOrderResponse[i];
            case 1:
                return new SessionDetails[i];
            case 2:
                return new SessionDetailsRequest[i];
            case 3:
                return new SessionDetailsResponse[i];
            case 4:
                return new SessionDisableTokenRequest[i];
            case 5:
                return new SessionDisableTokenResponse[i];
            case 6:
                return new SessionOrderRequest[i];
            case 7:
                return new SessionOrderResponse[i];
            case 8:
                return new SessionPaymentsRequest[i];
            case 9:
                return new SessionPaymentsResponse[i];
            case 10:
                return new SessionSetupRequest[i];
            case 11:
                return new AddressItem[i];
            case 12:
                return new VoucherConfiguration[i];
            case 13:
                return new BrowserPicker[i];
            case 14:
                return new CustomTabsOptions[i];
            case 15:
                return new WrappedParcelable[i];
            case 16:
                return new Format[i];
            case 17:
                return new AppInfoTable[i];
            case 18:
                return new EventMessage[i];
            case 19:
                return new PictureFrame[i];
            case 20:
                return new VorbisComment[i];
            case 21:
                return new IcyHeaders[i];
            case 22:
                return new IcyInfo[i];
            case 23:
                return new ApicFrame[i];
            case 24:
                return new BinaryFrame[i];
            case 25:
                return new ChapterFrame[i];
            case 26:
                return new ChapterTocFrame[i];
            case 27:
                return new CommentFrame[i];
            case 28:
                return new GeobFrame[i];
            default:
                return new InternalFrame[i];
        }
    }
}
