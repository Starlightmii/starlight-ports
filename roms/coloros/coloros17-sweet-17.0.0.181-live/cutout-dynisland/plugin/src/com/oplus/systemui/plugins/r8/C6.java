package com.oplus.systemui.plugins.r8;

import com.oplus.channel.server.ClientProxyImpl;
import com.oplus.channel.server.data.Command;
import com.oplus.channel.server.data.CommandDataManager;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ C6(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ClientProxyImpl.m6unObserve$lambda3(this.b, (Command) obj);
            case 1:
                return ClientProxyImpl.m5stopObserve$lambda4(this.b, (Command) obj);
            case 2:
                return ClientProxyImpl.m1replaceObserve$lambda6(this.b, (Command) obj);
            case 3:
                return CommandDataManager.m8removeObserveCachedCommandData$lambda8$lambda7$lambda6(this.b, (Command) obj);
            case 4:
                ServiceInfo it = (ServiceInfo) obj;
                String weatherServiceId = this.b;
                Intrinsics.checkNotNullParameter(weatherServiceId, "$weatherServiceId");
                Intrinsics.checkNotNullParameter(it, "it");
                return Intrinsics.areEqual(it.getServiceId(), weatherServiceId);
            default:
                ServiceInfo it2 = (ServiceInfo) obj;
                String weatherServiceId2 = this.b;
                Intrinsics.checkNotNullParameter(weatherServiceId2, "$weatherServiceId");
                Intrinsics.checkNotNullParameter(it2, "it");
                return Intrinsics.areEqual(it2.getServiceId(), weatherServiceId2);
        }
    }
}
