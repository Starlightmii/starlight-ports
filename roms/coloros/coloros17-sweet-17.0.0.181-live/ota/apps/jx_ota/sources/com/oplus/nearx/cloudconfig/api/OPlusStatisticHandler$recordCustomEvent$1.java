package com.oplus.nearx.cloudconfig.api;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "tag", Message.MESSAGE, "", "throwable", "Lkotlin/n;", "invoke", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class OPlusStatisticHandler$recordCustomEvent$1 extends Lambda implements d {
    final /* synthetic */ c this$0;

    public OPlusStatisticHandler$recordCustomEvent$1(c cVar) {
        super(3);
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (String) obj2, (Throwable) obj3);
        return n.f10928a;
    }

    public final void invoke(String tag, String message, Throwable th) {
        j.h(tag, "tag");
        j.h(message, "message");
        throw null;
    }
}
