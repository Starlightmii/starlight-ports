package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvf/c;", "it", "", "invoke", "(Lvf/c;)Ljava/lang/String;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class StringsKt__StringsKt$splitToSequence$2 extends Lambda implements sf.b {
    final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$splitToSequence$2(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    @Override // sf.b
    public final String invoke(vf.c it) {
        kotlin.jvm.internal.j.g(it, "it");
        return o.s0(this.$this_splitToSequence, it);
    }
}
