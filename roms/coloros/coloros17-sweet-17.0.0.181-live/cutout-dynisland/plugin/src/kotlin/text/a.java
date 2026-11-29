package kotlin.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(String str, int i) {
        this.b = i;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        String str = this.c;
        String str2 = (String) obj;
        switch (i) {
            case 0:
                return StringsKt__IndentKt.prependIndent$lambda$5$StringsKt__IndentKt(str, str2);
            default:
                return StringsKt__IndentKt.getIndentFunction$lambda$9$StringsKt__IndentKt(str, str2);
        }
    }
}
