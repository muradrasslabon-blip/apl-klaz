package com.google.android.ads.mediationtestsuite.dataobjects;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ads.mediationtestsuite.utils.q;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class Network implements Parcelable {
    public static final Parcelable.Creator<Network> CREATOR = new AnonymousClass1();

    @b("buyerNetworkId")
    private Integer buyerNetworkId;
    private List<NetworkConfig> configs;
    private NetworkSDK detectedSDK;

    @b("initializerClass")
    private String initializerClass;

    @b(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;

    @b("sdks")
    private final List<NetworkSDK> sdks;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.Network$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class AnonymousClass1 implements Parcelable.Creator<Network> {
        @Override // android.os.Parcelable.Creator
        public final Network createFromParcel(Parcel parcel) {
            return new Network(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final Network[] newArray(int i) {
            return new Network[i];
        }
    }

    private Network(Parcel parcel) {
        NetworkSDK[] networkSDKArr = (NetworkSDK[]) parcel.readParcelableArray(NetworkSDK.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.sdks = arrayList;
        Collections.addAll(arrayList, networkSDKArr);
        this.name = parcel.readString();
        this.initializerClass = parcel.readString();
        this.configs = new ArrayList();
    }

    public final void a(NetworkConfig networkConfig) {
        this.configs.add(networkConfig);
    }

    public final void b() {
        for (NetworkSDK networkSDK : this.sdks) {
            if (networkSDK.c()) {
                this.detectedSDK = networkSDK;
            }
        }
    }

    public final Integer c() {
        return this.buyerNetworkId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.initializerClass;
    }

    public final boolean equals(Object obj) {
        return obj instanceof Network ? this.name.equals(((Network) obj).f()) : this == obj;
    }

    public final String f() {
        return (q.d().b && this.name.equals("AdMob")) ? "Ad Manager" : this.name;
    }

    public final boolean h() {
        NetworkSDK networkSDK = this.detectedSDK;
        return networkSDK != null && networkSDK.b();
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final boolean i() {
        NetworkSDK networkSDK = this.detectedSDK;
        return networkSDK != null && networkSDK.c();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        NetworkSDK[] networkSDKArrNewArray = NetworkSDK.CREATOR.newArray(this.sdks.size());
        this.sdks.toArray(networkSDKArrNewArray);
        parcel.writeParcelableArray(networkSDKArrNewArray, 0);
        parcel.writeString(this.name);
        parcel.writeString(this.initializerClass);
    }

    public Network() {
        this.sdks = new ArrayList();
        this.configs = new ArrayList();
    }

    public /* synthetic */ Network(Parcel parcel, AnonymousClass1 anonymousClass1) {
        this(parcel);
    }
}
