package com.google.android.ads.mediationtestsuite.dataobjects;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.t;
import androidx.compose.material.c;
import com.ebay.kleinanzeigen.R;
import com.google.android.ads.mediationtestsuite.activities.ConfigurationItemDetailActivity;
import com.google.android.ads.mediationtestsuite.activities.a;
import com.google.android.ads.mediationtestsuite.utils.i;
import com.google.android.ads.mediationtestsuite.viewmodels.TestState;
import com.google.android.ads.mediationtestsuite.viewmodels.q;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkConfig implements Parcelable, Matchable {
    public static final Parcelable.Creator<NetworkConfig> CREATOR = new AnonymousClass1();
    private static int nextConfigId = 1;
    private String adUnitId;
    private NetworkAdapter adapter;
    private ConfigurationItem configurationItem;
    private boolean hasMissingParameters;
    private int id;
    private boolean isRtbAdapter;
    private String label;
    private TestResult lastTestResult;
    private Map<String, String> serverParameters;

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.NetworkConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class AnonymousClass1 implements Parcelable.Creator<NetworkConfig> {
        @Override // android.os.Parcelable.Creator
        public final NetworkConfig createFromParcel(Parcel parcel) {
            return new NetworkConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final NetworkConfig[] newArray(int i) {
            return new NetworkConfig[i];
        }
    }

    /* JADX INFO: renamed from: com.google.android.ads.mediationtestsuite.dataobjects.NetworkConfig$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$TestResult;

        static {
            int[] iArr = new int[TestResult.values().length];
            $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$TestResult = iArr;
            try {
                iArr[TestResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$TestResult[TestResult.UNTESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public NetworkConfig(AdFormat adFormat, NetworkResponse networkResponse) {
        String str;
        this.isRtbAdapter = false;
        this.hasMissingParameters = false;
        int i = nextConfigId;
        nextConfigId = i + 1;
        this.id = i;
        this.serverParameters = new HashMap();
        if (networkResponse.c()) {
            this.isRtbAdapter = networkResponse.d();
            Map<String, String> mapB = networkResponse.b();
            if (networkResponse.a() == null || !networkResponse.a().equals(AdUnit.CUSTOM_EVENT_ADAPTER_CLASS)) {
                String strA = networkResponse.a();
                NetworkAdapterDataStore networkAdapterDataStore = i.e;
                NetworkAdapter networkAdapterA = networkAdapterDataStore == null ? null : networkAdapterDataStore.a(adFormat, this.isRtbAdapter, strA);
                this.adapter = networkAdapterA;
                this.serverParameters = mapB;
                if (networkAdapterA != null) {
                    Iterator it = networkAdapterA.k().values().iterator();
                    while (it.hasNext()) {
                        if (this.serverParameters.get((String) it.next()) == null) {
                            this.hasMissingParameters = true;
                        }
                    }
                    this.label = this.adapter.h().f();
                }
            } else {
                NetworkAdapter networkAdapter = new NetworkAdapter();
                for (String str2 : mapB.keySet()) {
                    str = mapB.get(str2);
                    str2.getClass();
                    switch (str2) {
                        case "class_name":
                            networkAdapter.q(str);
                            break;
                        case "label":
                            String[] strArrSplit = str.split("\\.");
                            networkAdapter.u(String.format(i.a().getString(R.string.gmts_ad_source_custom_event_title_format), strArrSplit[strArrSplit.length - 1]));
                            this.label = networkAdapter.i();
                            break;
                        case "parameter":
                            this.serverParameters.put(MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, str);
                            break;
                    }
                }
                networkAdapter.s(adFormat);
                networkAdapter.k().put(i.a().getString(R.string.gmts_parameter_label), MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD);
                networkAdapter.a();
                this.adapter = networkAdapter;
            }
            this.lastTestResult = TestResult.UNTESTED;
            if (this.adapter == null || z()) {
                return;
            }
            this.lastTestResult = TestResult.FAILURE_UNABLE_TO_TEST;
        }
    }

    public final boolean A() {
        NetworkAdapter networkAdapter = this.adapter;
        if (networkAdapter != null) {
            Network networkH = networkAdapter.h();
            if (this.adapter.n()) {
                if (networkH == null) {
                    return true;
                }
                if (networkH.i() && networkH.h()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B(String str) {
        this.adUnitId = str;
    }

    public final void C(ConfigurationItem configurationItem) {
        this.configurationItem = configurationItem;
    }

    public final void E(TestResult testResult) {
        TestResult testResult2 = this.lastTestResult;
        this.lastTestResult = testResult;
        if (testResult2 != testResult) {
            for (ConfigurationItemDetailActivity configurationItemDetailActivity : i.d) {
                configurationItemDetailActivity.getClass();
                if (configurationItemDetailActivity.d.contains(new q(this))) {
                    configurationItemDetailActivity.d.clear();
                    configurationItemDetailActivity.d.addAll(configurationItemDetailActivity.c.h(configurationItemDetailActivity, configurationItemDetailActivity.i));
                    configurationItemDetailActivity.runOnUiThread(new t(configurationItemDetailActivity, 25));
                }
            }
            ConfigurationItem configurationItem = this.configurationItem;
            if (configurationItem.i() || configurationItem.k()) {
                for (a aVar : i.c) {
                    aVar.getActivity().runOnUiThread(new t(aVar, 26));
                }
            }
        }
    }

    public final boolean I() {
        return this.lastTestResult == TestResult.SUCCESS;
    }

    public final TestState a() {
        if (!z()) {
            return null;
        }
        int i = AnonymousClass2.$SwitchMap$com$google$android$ads$mediationtestsuite$dataobjects$TestResult[this.lastTestResult.ordinal()];
        return i != 1 ? i != 2 ? TestState.ERROR : TestState.WARNING : TestState.OK;
    }

    @Override // com.google.android.ads.mediationtestsuite.dataobjects.Matchable
    public final boolean b(CharSequence charSequence) {
        String lowerCase = charSequence.toString().toLowerCase();
        String str = this.label;
        if (str != null && str.toLowerCase(Locale.ENGLISH).contains(lowerCase)) {
            return true;
        }
        String str2 = this.adUnitId;
        if (str2 != null && str2.toLowerCase(Locale.ENGLISH).contains(lowerCase)) {
            return true;
        }
        NetworkAdapter networkAdapter = this.adapter;
        if (networkAdapter != null && networkAdapter.c().toLowerCase(Locale.ENGLISH).contains(lowerCase)) {
            return true;
        }
        NetworkAdapter networkAdapter2 = this.adapter;
        return networkAdapter2 != null && networkAdapter2.e().getDisplayString().toLowerCase(Locale.ENGLISH).startsWith(lowerCase);
    }

    public final String c() {
        return this.adUnitId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        String str;
        return (this.adapter.c().equals(AdUnit.GOOGLE_ADAPTER_CLASS) || (str = this.adUnitId) == null) ? this.configurationItem.a(this) : str;
    }

    public final NetworkAdapter f() {
        return this.adapter;
    }

    public final TestState h() {
        NetworkAdapter networkAdapter;
        return (w() || ((networkAdapter = this.adapter) != null && networkAdapter.n())) ? TestState.OK : TestState.ERROR;
    }

    public final AdapterStatus i() {
        Map<String, AdapterStatus> adapterStatusMap = MobileAds.getInitializationStatus().getAdapterStatusMap();
        if (this.adapter.f() != null) {
            return adapterStatusMap.get(this.adapter.f());
        }
        return null;
    }

    public final String j() {
        VersionInfo versionInfoL = this.adapter.l();
        if (versionInfoL == null) {
            return null;
        }
        int microVersion = versionInfoL.getMicroVersion();
        return String.format("%d.%d.%d.%d", Integer.valueOf(versionInfoL.getMajorVersion()), Integer.valueOf(versionInfoL.getMinorVersion()), Integer.valueOf((int) Math.floor(((double) microVersion) / 100.0d)), Integer.valueOf(microVersion % 100));
    }

    public final int k() {
        return this.id;
    }

    public final String l() {
        return this.label;
    }

    public final TestResult n() {
        return this.lastTestResult;
    }

    public final TestState o() {
        Network networkH;
        NetworkAdapter networkAdapter = this.adapter;
        if (networkAdapter == null || (networkH = networkAdapter.h()) == null) {
            return null;
        }
        return networkH.h() ? TestState.OK : TestState.ERROR;
    }

    public final String q(Context context) {
        if (!A()) {
            return context.getResources().getString(R.string.gmts_error_missing_components_message);
        }
        if (this.isRtbAdapter) {
            boolean zB = com.google.android.ads.mediationtestsuite.utils.q.b(i.a());
            String string = context.getResources().getString(R.string.gmts_link_text_learn_more);
            AdapterStatus adapterStatusI = i();
            if (adapterStatusI == null || adapterStatusI.getInitializationState() != AdapterStatus.State.READY) {
                return context.getResources().getString(R.string.gmts_open_bidding_load_error_inititialization_format, c.i("<a href=\"", com.google.android.ads.mediationtestsuite.utils.q.a().i(), "\">", string, "</a>"));
            }
            if (!zB) {
                return context.getResources().getString(R.string.gmts_open_bidding_load_error_test_device_format, c.i("<a href=\"", com.google.android.ads.mediationtestsuite.utils.q.a().d(), "\">", string, "</a>"));
            }
        }
        return context.getResources().getString(R.string.gmts_error_missing_components_message);
    }

    public final TestState s() {
        Network networkH;
        NetworkAdapter networkAdapter = this.adapter;
        if (networkAdapter == null || (networkH = networkAdapter.h()) == null) {
            return null;
        }
        return networkH.i() ? TestState.OK : TestState.ERROR;
    }

    public final String t() {
        if (w()) {
            return MobileAds.getVersionString();
        }
        VersionInfo versionInfoJ = this.adapter.j();
        if (versionInfoJ != null) {
            return String.format("%d.%d.%d", Integer.valueOf(versionInfoJ.getMajorVersion()), Integer.valueOf(versionInfoJ.getMinorVersion()), Integer.valueOf(versionInfoJ.getMicroVersion()));
        }
        return null;
    }

    public final Map u() {
        return this.serverParameters;
    }

    public final boolean w() {
        return this.adapter.c().equals(AdUnit.GOOGLE_ADAPTER_CLASS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.label);
        parcel.writeInt(this.lastTestResult.ordinal());
        parcel.writeParcelable(this.adapter, 0);
        parcel.writeInt(this.serverParameters.size());
        for (String str : this.serverParameters.keySet()) {
            parcel.writeString(str);
            parcel.writeString(this.serverParameters.get(str));
        }
        parcel.writeString(this.adUnitId);
    }

    public final boolean x() {
        return this.isRtbAdapter;
    }

    public final boolean z() {
        AdapterStatus adapterStatusI;
        if (A()) {
            if (!this.isRtbAdapter) {
                return true;
            }
            if (com.google.android.ads.mediationtestsuite.utils.q.b(i.a()) && (adapterStatusI = i()) != null && adapterStatusI.getInitializationState() == AdapterStatus.State.READY) {
                return true;
            }
        }
        return false;
    }

    public NetworkConfig(Parcel parcel) {
        this.isRtbAdapter = false;
        this.hasMissingParameters = false;
        this.id = parcel.readInt();
        this.label = parcel.readString();
        this.lastTestResult = TestResult.values()[parcel.readInt()];
        this.adapter = (NetworkAdapter) parcel.readParcelable(NetworkAdapter.class.getClassLoader());
        this.serverParameters = new HashMap();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.serverParameters.put(parcel.readString(), parcel.readString());
        }
        this.adUnitId = parcel.readString();
    }
}
