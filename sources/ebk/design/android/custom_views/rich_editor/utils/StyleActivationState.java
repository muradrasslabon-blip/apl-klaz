package ebk.design.android.custom_views.rich_editor.utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class StyleActivationState {
    private int latestPosition = -1;
    private boolean positionState;
    private Boolean userInputState;

    public final void clearUserInputState() {
        this.userInputState = null;
    }

    public final boolean isActive() {
        Boolean bool = this.userInputState;
        return bool != null ? bool.booleanValue() : this.positionState;
    }

    public final void setPositionState(int i, boolean z) {
        if (i != this.latestPosition) {
            this.userInputState = null;
        }
        this.positionState = z;
        this.latestPosition = i;
    }

    public final void setUserInputState(boolean z) {
        this.userInputState = Boolean.valueOf(z);
    }
}
