package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "it", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class StringsKt__IndentKt$prependIndent$1 extends Lambda implements sf.b {
    final /* synthetic */ String $indent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__IndentKt$prependIndent$1(String str) {
        super(1);
        this.$indent = str;
    }

    @Override // sf.b
    public final String invoke(String it) {
        kotlin.jvm.internal.j.g(it, "it");
        if (o.h0(it)) {
            return it.length() < this.$indent.length() ? this.$indent : it;
        }
        return androidx.view.e.p(new StringBuilder(), this.$indent, it);
    }
}
