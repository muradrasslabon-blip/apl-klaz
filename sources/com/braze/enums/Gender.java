package com.braze.enums;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.behaviosec.android.IBehavioSecFieldCallback;
import com.braze.models.IPutIntoJson;
import io.ktor.http.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class Gender implements IPutIntoJson<String> {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ Gender[] $VALUES;
    public static final Companion Companion;
    private final String value;
    public static final Gender MALE = new Gender("MALE", 0, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS);
    public static final Gender FEMALE = new Gender("FEMALE", 1, IBehavioSecFieldCallback.NORMAL_COLLECTION);
    public static final Gender OTHER = new Gender("OTHER", 2, "o");
    public static final Gender UNKNOWN = new Gender("UNKNOWN", 3, ApsMetricsDataMap.APSMETRICS_FIELD_URL);
    public static final Gender NOT_APPLICABLE = new Gender("NOT_APPLICABLE", 4, ApsMetricsDataMap.APSMETRICS_FIELD_NAME);
    public static final Gender PREFER_NOT_TO_SAY = new Gender("PREFER_NOT_TO_SAY", 5, ApsMetricsDataMap.APSMETRICS_FIELD_PERFORMANCE);

    private static final /* synthetic */ Gender[] $values() {
        return new Gender[]{MALE, FEMALE, OTHER, UNKNOWN, NOT_APPLICABLE, PREFER_NOT_TO_SAY};
    }

    static {
        Gender[] genderArr$values = $values();
        $VALUES = genderArr$values;
        $ENTRIES = g0.d(genderArr$values);
        Companion = new Companion(null);
    }

    private Gender(String str, int i, String str2) {
        this.value = str2;
    }

    public static Gender valueOf(String str) {
        return (Gender) Enum.valueOf(Gender.class, str);
    }

    public static Gender[] values() {
        return (Gender[]) $VALUES.clone();
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.braze.models.IPutIntoJson
    public String forJsonPut() {
        return this.value;
    }
}
