package kotlinx.coroutines.channels;

import com.oplus.systemui.plugins.r8.AbstractC0474q3;
import com.oplus.systemui.plugins.r8.C0309k6;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BufferedChannelKt$createSegmentFunction$1 extends FunctionReferenceImpl implements Function2<Long, C0309k6, C0309k6> {
    public static final BufferedChannelKt$createSegmentFunction$1 b = new BufferedChannelKt$createSegmentFunction$1();

    public BufferedChannelKt$createSegmentFunction$1() {
        super(2, AbstractC0474q3.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0309k6 invoke(Long l, C0309k6 c0309k6) {
        long jLongValue = l.longValue();
        C0309k6 c0309k7 = c0309k6;
        C0309k6 c0309k8 = AbstractC0474q3.a;
        a aVar = c0309k7.f;
        Intrinsics.checkNotNull(aVar);
        return new C0309k6(jLongValue, c0309k7, aVar, 0);
    }
}
