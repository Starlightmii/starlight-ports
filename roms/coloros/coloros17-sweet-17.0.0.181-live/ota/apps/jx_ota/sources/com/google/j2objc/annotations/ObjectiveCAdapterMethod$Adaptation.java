package com.google.j2objc.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectiveCAdapterMethod$Adaptation {
    public static final ObjectiveCAdapterMethod$Adaptation ACCEPT_NATIVE_BOOLS;
    public static final ObjectiveCAdapterMethod$Adaptation ACCEPT_NATIVE_ENUMS;
    public static final ObjectiveCAdapterMethod$Adaptation EXCEPTIONS_AS_ERRORS;
    public static final ObjectiveCAdapterMethod$Adaptation RETURN_ADAPTER_PROTOCOLS;
    public static final ObjectiveCAdapterMethod$Adaptation RETURN_LISTS_AS_NATIVE_ARRAYS;
    public static final ObjectiveCAdapterMethod$Adaptation RETURN_NATIVE_BOOLS;
    public static final ObjectiveCAdapterMethod$Adaptation RETURN_NATIVE_ENUMS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ObjectiveCAdapterMethod$Adaptation[] f7097a;

    static {
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation = new ObjectiveCAdapterMethod$Adaptation("EXCEPTIONS_AS_ERRORS", 0);
        EXCEPTIONS_AS_ERRORS = objectiveCAdapterMethod$Adaptation;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation2 = new ObjectiveCAdapterMethod$Adaptation("RETURN_NATIVE_BOOLS", 1);
        RETURN_NATIVE_BOOLS = objectiveCAdapterMethod$Adaptation2;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation3 = new ObjectiveCAdapterMethod$Adaptation("ACCEPT_NATIVE_BOOLS", 2);
        ACCEPT_NATIVE_BOOLS = objectiveCAdapterMethod$Adaptation3;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation4 = new ObjectiveCAdapterMethod$Adaptation("RETURN_NATIVE_ENUMS", 3);
        RETURN_NATIVE_ENUMS = objectiveCAdapterMethod$Adaptation4;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation5 = new ObjectiveCAdapterMethod$Adaptation("ACCEPT_NATIVE_ENUMS", 4);
        ACCEPT_NATIVE_ENUMS = objectiveCAdapterMethod$Adaptation5;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation6 = new ObjectiveCAdapterMethod$Adaptation("RETURN_ADAPTER_PROTOCOLS", 5);
        RETURN_ADAPTER_PROTOCOLS = objectiveCAdapterMethod$Adaptation6;
        ObjectiveCAdapterMethod$Adaptation objectiveCAdapterMethod$Adaptation7 = new ObjectiveCAdapterMethod$Adaptation("RETURN_LISTS_AS_NATIVE_ARRAYS", 6);
        RETURN_LISTS_AS_NATIVE_ARRAYS = objectiveCAdapterMethod$Adaptation7;
        f7097a = new ObjectiveCAdapterMethod$Adaptation[]{objectiveCAdapterMethod$Adaptation, objectiveCAdapterMethod$Adaptation2, objectiveCAdapterMethod$Adaptation3, objectiveCAdapterMethod$Adaptation4, objectiveCAdapterMethod$Adaptation5, objectiveCAdapterMethod$Adaptation6, objectiveCAdapterMethod$Adaptation7};
    }

    public static ObjectiveCAdapterMethod$Adaptation valueOf(String str) {
        return (ObjectiveCAdapterMethod$Adaptation) Enum.valueOf(ObjectiveCAdapterMethod$Adaptation.class, str);
    }

    public static ObjectiveCAdapterMethod$Adaptation[] values() {
        return (ObjectiveCAdapterMethod$Adaptation[]) f7097a.clone();
    }
}
