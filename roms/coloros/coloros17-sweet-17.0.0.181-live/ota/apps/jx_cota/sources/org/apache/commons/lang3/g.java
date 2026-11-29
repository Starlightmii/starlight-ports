package org.apache.commons.lang3;

import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7933a;

    public /* synthetic */ g(int i7) {
        this.f7933a = i7;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f7933a) {
            case 0:
                ClassUtils.lambda$static$1((Class) obj, (Class) obj2);
                break;
            default:
                ((List) obj).add(obj2);
                break;
        }
    }
}
