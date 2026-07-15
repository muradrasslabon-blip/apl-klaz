package ebk.data.entities.models.tag;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.contact.v;
import ebk.data.entities.models.tab_content.f;
import io.ktor.http.g0;
import kotlin.h;
import kotlin.j;
import kotlin.k;
import kotlinx.serialization.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class TagType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ TagType[] $VALUES;
    private static final h $cachedSerializer$delegate;
    public static final Parcelable.Creator<TagType> CREATOR;
    public static final c Companion;
    public static final TagType Neutral = new TagType("Neutral", 0);
    public static final TagType Surface = new TagType("Surface", 1);
    public static final TagType Info = new TagType("Info", 2);
    public static final TagType Accent = new TagType("Accent", 3);
    public static final TagType Primary = new TagType("Primary", 4);
    public static final TagType Urgent = new TagType("Urgent", 5);
    public static final TagType Inverse = new TagType("Inverse", 6);
    public static final TagType Critical = new TagType("Critical", 7);
    public static final TagType UrgentContainer = new TagType("UrgentContainer", 8);

    private static final /* synthetic */ TagType[] $values() {
        return new TagType[]{Neutral, Surface, Info, Accent, Primary, Urgent, Inverse, Critical, UrgentContainer};
    }

    static {
        TagType[] tagTypeArr$values = $values();
        $VALUES = tagTypeArr$values;
        $ENTRIES = g0.d(tagTypeArr$values);
        Companion = new c();
        CREATOR = new v(25);
        $cachedSerializer$delegate = j.e(k.PUBLICATION, new f(15));
    }

    private TagType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        TagType[] tagTypeArrValues = values();
        tagTypeArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.tag.TagType", (Enum[]) tagTypeArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static TagType valueOf(String str) {
        return (TagType) Enum.valueOf(TagType.class, str);
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
