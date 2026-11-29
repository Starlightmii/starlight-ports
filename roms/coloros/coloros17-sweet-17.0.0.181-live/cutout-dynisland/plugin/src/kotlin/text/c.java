package kotlin.text;

import com.oplus.systemui.plugins.r8.Rc;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;

    public /* synthetic */ c(CharSequence charSequence, int i) {
        this.b = i;
        this.c = charSequence;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        CharSequence charSequence = this.c;
        Rc rc = (Rc) obj;
        switch (i) {
            case 0:
                return StringsKt__StringsKt.splitToSequence$lambda$20$StringsKt__StringsKt(charSequence, rc);
            default:
                return StringsKt__StringsKt.splitToSequence$lambda$18$StringsKt__StringsKt(charSequence, rc);
        }
    }
}
