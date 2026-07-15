package androidx.browser.customtabs;

import android.adservices.topics.GetTopicsRequest;
import android.app.ActivityOptions;
import android.app.job.JobScheduler;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginGetCredentialOption;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.CallingAppInfo;
import android.service.credentials.ClearCredentialStateRequest;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.widget.TextView;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.y;
import androidx.credentials.internal.FrameworkClassParsingException;
import com.google.android.gms.ads.MobileAds;
import io.ktor.util.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.e0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final void a(CursorAnchorInfo.Builder builder, w0 w0Var, androidx.compose.ui.geometry.c cVar) {
        if (cVar.j()) {
            return;
        }
        y yVar = w0Var.b;
        int i = yVar.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iD = r.d(yVar.e(cVar.b), 0, i);
        int iD2 = r.d(yVar.e(cVar.d), 0, i);
        if (iD > iD2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(w0Var.g(iD), yVar.f(iD), w0Var.h(iD), yVar.b(iD));
            if (iD == iD2) {
                return;
            } else {
                iD++;
            }
        }
    }

    public static GetTopicsRequest b(androidx.privacysandbox.ads.adservices.topics.b bVar) {
        bVar.getClass();
        GetTopicsRequest getTopicsRequestBuild = new GetTopicsRequest.Builder().setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(bVar.a).build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }

    public static GetTopicsRequest c(androidx.privacysandbox.ads.adservices.topics.b bVar) {
        bVar.getClass();
        GetTopicsRequest getTopicsRequestBuild = new GetTopicsRequest.Builder().setAdsSdkName(MobileAds.ERROR_DOMAIN).build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }

    public static coil3.network.g d(BeginCreateCredentialRequest beginCreateCredentialRequest) {
        try {
            String type = beginCreateCredentialRequest.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -543568185) {
                if (iHashCode == -95037569 && type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    Bundle data = beginCreateCredentialRequest.getData();
                    data.getClass();
                    CallingAppInfo callingAppInfo = beginCreateCredentialRequest.getCallingAppInfo();
                    if (callingAppInfo != null) {
                        String packageName = callingAppInfo.getPackageName();
                        packageName.getClass();
                        callingAppInfo.getSigningInfo().getClass();
                        callingAppInfo.getOrigin();
                        if (packageName.length() <= 0) {
                            throw new IllegalArgumentException("packageName must not be empty");
                        }
                    }
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        data.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        androidx.credentials.provider.a aVar = new androidx.credentials.provider.a();
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                data.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", string);
                                return aVar;
                            } catch (Exception unused) {
                            }
                        }
                        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                }
            } else if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                beginCreateCredentialRequest.getData().getClass();
                CallingAppInfo callingAppInfo2 = beginCreateCredentialRequest.getCallingAppInfo();
                if (callingAppInfo2 != null) {
                    String packageName2 = callingAppInfo2.getPackageName();
                    packageName2.getClass();
                    callingAppInfo2.getSigningInfo().getClass();
                    callingAppInfo2.getOrigin();
                    if (packageName2.length() <= 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                try {
                    return new androidx.credentials.provider.a();
                } catch (Exception unused3) {
                    throw new FrameworkClassParsingException();
                }
            }
            String type2 = beginCreateCredentialRequest.getType();
            type2.getClass();
            Bundle data2 = beginCreateCredentialRequest.getData();
            data2.getClass();
            CallingAppInfo callingAppInfo3 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo3 != null) {
                String packageName3 = callingAppInfo3.getPackageName();
                packageName3.getClass();
                callingAppInfo3.getSigningInfo().getClass();
                callingAppInfo3.getOrigin();
                if (packageName3.length() <= 0) {
                    throw new IllegalArgumentException("packageName must not be empty");
                }
            }
            return new androidx.credentials.provider.a(type2, data2);
        } catch (FrameworkClassParsingException unused4) {
            String type3 = beginCreateCredentialRequest.getType();
            type3.getClass();
            Bundle data3 = beginCreateCredentialRequest.getData();
            data3.getClass();
            CallingAppInfo callingAppInfo4 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo4 != null) {
                String packageName4 = callingAppInfo4.getPackageName();
                packageName4.getClass();
                callingAppInfo4.getSigningInfo().getClass();
                callingAppInfo4.getOrigin();
                if (packageName4.length() <= 0) {
                    com.google.gson.internal.b.n("packageName must not be empty");
                    return null;
                }
            }
            return new androidx.credentials.provider.a(type3, data3);
        }
    }

    public static com.google.firebase.heartbeatinfo.e e(BeginGetCredentialRequest beginGetCredentialRequest) throws FrameworkClassParsingException {
        androidx.credentials.provider.b bVar;
        androidx.credentials.provider.b bVar2;
        ArrayList arrayList = new ArrayList();
        List<BeginGetCredentialOption> beginGetCredentialOptions = beginGetCredentialRequest.getBeginGetCredentialOptions();
        beginGetCredentialOptions.getClass();
        for (BeginGetCredentialOption beginGetCredentialOption : beginGetCredentialOptions) {
            String id = beginGetCredentialOption.getId();
            id.getClass();
            String type = beginGetCredentialOption.getType();
            type.getClass();
            Bundle candidateQueryData = beginGetCredentialOption.getCandidateQueryData();
            candidateQueryData.getClass();
            if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                ArrayList<String> stringArrayList = candidateQueryData.getStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS");
                if (stringArrayList != null) {
                    e0.y0(stringArrayList);
                }
                bVar2 = new androidx.credentials.provider.b();
            } else {
                if (type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    try {
                        String string = candidateQueryData.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        candidateQueryData.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        bVar = new androidx.credentials.provider.b();
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                            } catch (Exception unused) {
                            }
                        }
                        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                }
                bVar = new androidx.credentials.provider.b();
                if (id.length() <= 0) {
                    com.google.gson.internal.b.n("id should not be empty");
                    return null;
                }
                if (type.length() <= 0) {
                    com.google.gson.internal.b.n("type should not be empty");
                    return null;
                }
                bVar2 = bVar;
            }
            arrayList.add(bVar2);
        }
        CallingAppInfo callingAppInfo = beginGetCredentialRequest.getCallingAppInfo();
        if (callingAppInfo != null) {
            String packageName = callingAppInfo.getPackageName();
            packageName.getClass();
            callingAppInfo.getSigningInfo().getClass();
            callingAppInfo.getOrigin();
            if (packageName.length() <= 0) {
                com.google.gson.internal.b.n("packageName must not be empty");
                return null;
            }
        }
        return new com.google.firebase.heartbeatinfo.e(7);
    }

    public static com.google.firebase.perf.logging.b f(ClearCredentialStateRequest clearCredentialStateRequest) {
        String packageName = clearCredentialStateRequest.getCallingAppInfo().getPackageName();
        packageName.getClass();
        clearCredentialStateRequest.getCallingAppInfo().getSigningInfo().getClass();
        clearCredentialStateRequest.getCallingAppInfo().getOrigin();
        if (packageName.length() > 0) {
            return new com.google.firebase.perf.logging.b(7);
        }
        com.google.gson.internal.b.n("packageName must not be empty");
        return null;
    }

    public static Context g(Context context, int i) {
        return context.createDeviceContext(i);
    }

    public static JobScheduler h(JobScheduler jobScheduler) {
        JobScheduler jobSchedulerForNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        jobSchedulerForNamespace.getClass();
        return jobSchedulerForNamespace;
    }

    public static AccessibilityNodeInfo.AccessibilityAction i() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float j(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static void k(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence l(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int m(Context context) {
        context.getClass();
        return context.getDeviceId();
    }

    public static int n(Context context) {
        return context.getDeviceId();
    }

    public static int[] o(androidx.compose.ui.text.android.i iVar, RectF rectF, int i, final androidx.compose.animation.core.e0 e0Var) {
        SegmentFinder graphemeClusterSegmentFinder;
        if (i == 1) {
            graphemeClusterSegmentFinder = new androidx.compose.ui.text.android.selection.a(new androidx.compose.foundation.text.input.internal.e0(17, iVar.f.getText(), iVar.j()));
        } else {
            graphemeClusterSegmentFinder = new GraphemeClusterSegmentFinder(iVar.f.getText(), iVar.a);
        }
        return iVar.f.getRangeForRect(rectF, graphemeClusterSegmentFinder, new Layout.TextInclusionStrategy() { // from class: androidx.compose.ui.text.android.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) e0Var.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static int p(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int q(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static boolean r(Bitmap bitmap) {
        return bitmap.hasGainmap();
    }

    public static boolean s(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static boolean t(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isRequestFromAccessibilityTool();
    }

    public static final void u(CameraCaptureSession.CaptureCallback captureCallback, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        captureCallback.onReadoutStarted(cameraCaptureSession, captureRequest, j, j2);
    }

    public static void v(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static void w(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(z);
    }

    public static void x(TextView textView, int i, float f) {
        textView.setLineHeight(i, f);
    }

    public static final void y(LinkedHashMap linkedHashMap) {
        linkedHashMap.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
    }

    public static void z(ActivityOptions activityOptions) {
        activityOptions.setShareIdentityEnabled(false);
    }
}
