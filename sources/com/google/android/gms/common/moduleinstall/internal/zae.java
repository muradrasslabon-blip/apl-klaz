package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface zae extends IInterface {
    void zab(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse);

    void zac(Status status, ModuleInstallResponse moduleInstallResponse);

    void zad(Status status, ModuleInstallIntentResponse moduleInstallIntentResponse);

    void zae(Status status);
}
