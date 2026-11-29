package com.oplus.systemui.livealert.seedling.origin;

import com.oplus.channel.server.IUserContext;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Function2 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                IUserContext userContext = (IUserContext) obj;
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(userContext, "userContext");
                C c = (C) this.c;
                if (zBooleanValue) {
                    pantanal.client.a aVar = c.i;
                    if (aVar != null) {
                        aVar.c();
                    }
                    c.b(true, userContext, c.c);
                }
                ((z) this.d).invoke(bool);
                return Unit.a;
            default:
                return CombinedContext.writeReplace$lambda$3((CoroutineContext[]) this.c, (Ref.IntRef) this.d, (Unit) obj, (CoroutineContext.Element) obj2);
        }
    }
}
