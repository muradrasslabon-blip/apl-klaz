package UjDApXYJO;

import android.app.Activity;
import android.app.Application;
import android.view.ViewGroup;
import com.behaviosec.android.IBehavioSecChunkConnector;
import com.behaviosec.android.IBehavioSecConnector;

/* JADX INFO: loaded from: classes.dex */
public interface ThcTXN extends Application.ActivityLifecycleCallbacks {
    void clearCurrentKeyboardTarget(String str, Activity activity);

    void clearRegistrations(Activity activity);

    boolean dismissOverlayViewGroup(Activity activity);

    TTUUcN getConfig();

    String getData(Activity activity);

    void keyboardTargetTextChanged(String str, String str2, String str3, Activity activity);

    void registerKeyboardTarget(String str, boolean z, Activity activity);

    void resetCounters();

    void resetData(Activity activity);

    void sendData(Activity activity);

    void setChunkConnector(IBehavioSecChunkConnector iBehavioSecChunkConnector);

    void setConfig(TTUUcN tTUUcN);

    void setConnector(IBehavioSecConnector iBehavioSecConnector);

    void setCurrentKeyboardTarget(String str, Activity activity);

    void setJourneyId(String str);

    boolean setOverlayViewGroup(Activity activity, ViewGroup viewGroup);

    void setPageName(Activity activity, String str);

    void startCollection(Activity activity);

    void stopCollection();
}
