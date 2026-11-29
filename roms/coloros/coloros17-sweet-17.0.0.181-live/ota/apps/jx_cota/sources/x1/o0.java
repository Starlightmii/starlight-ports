package x1;

/* JADX INFO: loaded from: classes.dex */
public enum o0 {
    QuoteFieldNames,
    UseSingleQuotes,
    WriteMapNullValue,
    WriteEnumUsingToString,
    WriteEnumUsingName,
    UseISO8601DateFormat,
    WriteNullListAsEmpty,
    WriteNullStringAsEmpty,
    WriteNullNumberAsZero,
    WriteNullBooleanAsFalse,
    SkipTransientField,
    SortField,
    /* JADX INFO: Fake field, exist only in values array */
    WriteTabAsSpecial,
    PrettyFormat,
    WriteClassName,
    DisableCircularReferenceDetect,
    WriteSlashAsSpecial,
    BrowserCompatible,
    WriteDateUseDateFormat,
    NotWriteRootClassName,
    /* JADX INFO: Fake field, exist only in values array */
    DisableCheckSpecialChar,
    BeanToArray,
    WriteNonStringKeyAsString,
    NotWriteDefaultValue,
    BrowserSecure,
    IgnoreNonFieldGetter,
    WriteNonStringValueAsString,
    IgnoreErrorGetter,
    WriteBigDecimalAsPlain,
    MapSortField;

    public static final o0[] D;
    public static final int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10352a = 1 << ordinal();

    static {
        o0 o0Var = WriteMapNullValue;
        o0 o0Var2 = WriteNullListAsEmpty;
        o0 o0Var3 = WriteNullStringAsEmpty;
        o0 o0Var4 = WriteNullNumberAsZero;
        o0 o0Var5 = WriteNullBooleanAsFalse;
        D = new o0[0];
        E = o0Var.f10352a | o0Var5.f10352a | o0Var2.f10352a | o0Var4.f10352a | o0Var3.f10352a;
    }

    o0() {
    }

    public static boolean a(int i7, int i10, o0 o0Var) {
        int i11 = o0Var.f10352a;
        return ((i7 & i11) == 0 && (i10 & i11) == 0) ? false : true;
    }

    public static boolean b(int i7, o0 o0Var) {
        return (i7 & o0Var.f10352a) != 0;
    }

    public static int c(o0[] o0VarArr) {
        if (o0VarArr == null) {
            return 0;
        }
        int i7 = 0;
        for (o0 o0Var : o0VarArr) {
            i7 |= o0Var.f10352a;
        }
        return i7;
    }
}
