package kotlin.text;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class StringsKt extends StringsKt___StringsKt {
    private StringsKt() {
    }

    public static /* bridge */ /* synthetic */ String B(String str, String str2, String str3) {
        return StringsKt__StringsJVMKt.replace$default(str, str2, str3, false, 4, (Object) null);
    }

    public static /* bridge */ /* synthetic */ List D(CharSequence charSequence, String[] strArr, int i, int i2) {
        return StringsKt__StringsKt.split$default(charSequence, strArr, false, i, i2, (Object) null);
    }

    public static /* bridge */ /* synthetic */ List E(String str, char[] cArr) {
        return StringsKt__StringsKt.split$default((CharSequence) str, cArr, false, 0, 6, (Object) null);
    }

    public static /* bridge */ /* synthetic */ boolean o(char c, String str) {
        return StringsKt__StringsKt.contains$default((CharSequence) str, c, false, 2, (Object) null);
    }

    public static /* bridge */ /* synthetic */ boolean p(CharSequence charSequence, CharSequence charSequence2) {
        return StringsKt__StringsKt.contains$default(charSequence, charSequence2, false, 2, (Object) null);
    }

    public static /* bridge */ /* synthetic */ int w(char c, String str) {
        return StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
    }
}
