package com.amazon.aps.shared.metrics.model;

import kotlin.jvm.internal.n;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ApsMetricsCustomModel extends ApsMetricsEventBase {
    private final ApsMetricsCustomEventInfo event;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApsMetricsCustomModel(ApsMetricsCustomEventInfo apsMetricsCustomEventInfo) {
        super(0L, 1, null);
        apsMetricsCustomEventInfo.getClass();
        this.event = apsMetricsCustomEventInfo;
    }

    private final ApsMetricsCustomEventInfo component1() {
        return this.event;
    }

    public static /* synthetic */ ApsMetricsCustomModel copy$default(ApsMetricsCustomModel apsMetricsCustomModel, ApsMetricsCustomEventInfo apsMetricsCustomEventInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            apsMetricsCustomEventInfo = apsMetricsCustomModel.event;
        }
        return apsMetricsCustomModel.copy(apsMetricsCustomEventInfo);
    }

    public final ApsMetricsCustomModel copy(ApsMetricsCustomEventInfo apsMetricsCustomEventInfo) {
        apsMetricsCustomEventInfo.getClass();
        return new ApsMetricsCustomModel(apsMetricsCustomEventInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ApsMetricsCustomModel) && n.d(this.event, ((ApsMetricsCustomModel) obj).event);
    }

    @Override // com.amazon.aps.shared.metrics.model.ApsMetricsEventBase
    public String getJsonKeyName() {
        return ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM;
    }

    public int hashCode() {
        return this.event.hashCode();
    }

    @Override // com.amazon.aps.shared.metrics.model.ApsMetricsEventBase
    public boolean isToSendDeviceInfo() {
        return true;
    }

    @Override // com.amazon.aps.shared.metrics.model.ApsMetricsEventBase
    public JSONObject toJsonObject() {
        return this.event.toJsonObject();
    }

    public String toString() {
        return "ApsMetricsCustomModel(event=" + this.event + ")";
    }
}
