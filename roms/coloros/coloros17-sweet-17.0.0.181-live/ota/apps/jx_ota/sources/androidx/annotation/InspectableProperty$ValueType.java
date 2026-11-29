package androidx.annotation;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"androidx/annotation/InspectableProperty$ValueType", "", "Landroidx/annotation/InspectableProperty$ValueType;", "NONE", "INFERRED", "INT_ENUM", "INT_FLAG", "COLOR", "GRAVITY", "RESOURCE_ID", "annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InspectableProperty$ValueType {
    public static final InspectableProperty$ValueType COLOR;
    public static final InspectableProperty$ValueType GRAVITY;
    public static final InspectableProperty$ValueType INFERRED;
    public static final InspectableProperty$ValueType INT_ENUM;
    public static final InspectableProperty$ValueType INT_FLAG;
    public static final InspectableProperty$ValueType NONE;
    public static final InspectableProperty$ValueType RESOURCE_ID;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ InspectableProperty$ValueType[] f367a;

    static {
        InspectableProperty$ValueType inspectableProperty$ValueType = new InspectableProperty$ValueType("NONE", 0);
        NONE = inspectableProperty$ValueType;
        InspectableProperty$ValueType inspectableProperty$ValueType2 = new InspectableProperty$ValueType("INFERRED", 1);
        INFERRED = inspectableProperty$ValueType2;
        InspectableProperty$ValueType inspectableProperty$ValueType3 = new InspectableProperty$ValueType("INT_ENUM", 2);
        INT_ENUM = inspectableProperty$ValueType3;
        InspectableProperty$ValueType inspectableProperty$ValueType4 = new InspectableProperty$ValueType("INT_FLAG", 3);
        INT_FLAG = inspectableProperty$ValueType4;
        InspectableProperty$ValueType inspectableProperty$ValueType5 = new InspectableProperty$ValueType("COLOR", 4);
        COLOR = inspectableProperty$ValueType5;
        InspectableProperty$ValueType inspectableProperty$ValueType6 = new InspectableProperty$ValueType("GRAVITY", 5);
        GRAVITY = inspectableProperty$ValueType6;
        InspectableProperty$ValueType inspectableProperty$ValueType7 = new InspectableProperty$ValueType("RESOURCE_ID", 6);
        RESOURCE_ID = inspectableProperty$ValueType7;
        f367a = new InspectableProperty$ValueType[]{inspectableProperty$ValueType, inspectableProperty$ValueType2, inspectableProperty$ValueType3, inspectableProperty$ValueType4, inspectableProperty$ValueType5, inspectableProperty$ValueType6, inspectableProperty$ValueType7};
    }

    public static InspectableProperty$ValueType valueOf(String str) {
        return (InspectableProperty$ValueType) Enum.valueOf(InspectableProperty$ValueType.class, str);
    }

    public static InspectableProperty$ValueType[] values() {
        return (InspectableProperty$ValueType[]) f367a.clone();
    }
}
