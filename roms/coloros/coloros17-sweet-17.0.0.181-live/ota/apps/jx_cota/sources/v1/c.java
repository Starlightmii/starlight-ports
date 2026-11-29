package v1;

/* JADX INFO: loaded from: classes.dex */
public enum c {
    AutoCloseSource,
    /* JADX INFO: Fake field, exist only in values array */
    AllowComment,
    AllowUnQuotedFieldNames,
    AllowSingleQuotes,
    InternFieldNames,
    AllowISO8601DateFormat,
    AllowArbitraryCommas,
    UseBigDecimal,
    IgnoreNotMatch,
    SortFeidFastMatch,
    /* JADX INFO: Fake field, exist only in values array */
    DisableASM,
    DisableCircularReferenceDetect,
    InitStringFieldAsEmpty,
    SupportArrayToBean,
    OrderedField,
    DisableSpecialKeyDetect,
    UseObjectArray,
    SupportNonPublicField,
    IgnoreAutoType,
    DisableFieldSmartMatch,
    /* JADX INFO: Fake field, exist only in values array */
    SafeMode,
    NonStringKeyAsString,
    CustomMapDeserializer,
    ErrorOnEnumNotMatch,
    /* JADX INFO: Fake field, exist only in values array */
    SafeMode,
    TrimStringFieldValue,
    UseNativeJavaObject;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9748a = 1 << ordinal();

    c() {
    }

    public static int a(c[] cVarArr) {
        if (cVarArr == null) {
            return 0;
        }
        int i7 = 0;
        for (c cVar : cVarArr) {
            i7 |= cVar.f9748a;
        }
        return i7;
    }
}
