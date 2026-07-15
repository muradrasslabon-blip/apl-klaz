package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.android.ads.mediationtestsuite.viewmodels.TestState;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ConfigurationItem {
    protected TestState adapterTestState;
    protected TestState manifestTestState;
    protected TestState sdkTestState;

    public ConfigurationItem() {
        TestState testState = TestState.OK;
        this.sdkTestState = testState;
        this.adapterTestState = testState;
        this.manifestTestState = testState;
    }

    public abstract String a(NetworkConfig networkConfig);

    public final TestState c() {
        return this.adapterTestState;
    }

    public abstract String d();

    public final TestState e() {
        return this.manifestTestState;
    }

    public abstract String f();

    public abstract List g();

    public final TestState h() {
        return this.sdkTestState;
    }

    public boolean i() {
        if (j()) {
            return false;
        }
        Iterator it = g().iterator();
        while (it.hasNext()) {
            if (((NetworkConfig) it.next()).n() != TestResult.SUCCESS) {
                return false;
            }
        }
        return true;
    }

    public final boolean j() {
        int iE = TestState.OK.e();
        return this.adapterTestState.e() < iE || this.manifestTestState.e() < iE || this.sdkTestState.e() < iE;
    }

    public final boolean k() {
        Iterator it = g().iterator();
        while (it.hasNext()) {
            if (((NetworkConfig) it.next()).n().isFailure()) {
                return true;
            }
        }
        return false;
    }

    public final void l(NetworkConfig networkConfig) {
        Network networkH = networkConfig.f().h();
        if (networkConfig.h().e() < this.adapterTestState.e()) {
            this.adapterTestState = networkConfig.h();
        }
        if (networkH != null && !networkH.i()) {
            this.sdkTestState = TestState.ERROR;
        }
        if (networkH == null || networkH.h()) {
            return;
        }
        this.manifestTestState = TestState.ERROR;
    }
}
