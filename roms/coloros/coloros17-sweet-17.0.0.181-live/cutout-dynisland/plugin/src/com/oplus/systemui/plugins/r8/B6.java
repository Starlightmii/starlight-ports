package com.oplus.systemui.plugins.r8;

import com.oplus.channel.server.ClientProxyImpl;
import com.oplus.channel.server.data.Command;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B6 implements Predicate {
    public final /* synthetic */ int a;

    public /* synthetic */ B6(int i) {
        this.a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ClientProxyImpl.m0pullCommand$lambda9((Command) obj);
            case 1:
                ServiceInfo it = (ServiceInfo) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return Intrinsics.areEqual(it.getServiceId(), "53687709702");
            default:
                ServiceInfo it2 = (ServiceInfo) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Intrinsics.areEqual(it2.getServiceId(), "53687709702");
        }
    }
}
