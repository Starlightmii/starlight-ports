package kotlin.collections.unsigned;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.m;
import sf.a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lkotlin/l;", "invoke", "()Ljava/util/Iterator;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class UArraysKt___UArraysKt$withIndex$4 extends Lambda implements a {
    final /* synthetic */ short[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UArraysKt___UArraysKt$withIndex$4(short[] sArr) {
        super(0);
        this.$this_withIndex = sArr;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final Iterator<l> mo43invoke() {
        return new m(this.$this_withIndex, 0);
    }
}
