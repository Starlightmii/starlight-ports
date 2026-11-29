package org.apache.commons.compress.harmony.pack200;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import org.apache.commons.lang3.concurrent.BackgroundInitializer;
import org.apache.commons.lang3.concurrent.MultiBackgroundInitializer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f7660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7661c;

    public /* synthetic */ d(Map map, Object obj, int i7) {
        this.f7659a = i7;
        this.f7660b = map;
        this.f7661c = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f7659a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f7661c;
                BandSet.lambda$encodeWithPopulationCodec$1(this.f7660b, arrayList, (Integer) obj, (Integer) obj2);
                break;
            default:
                MultiBackgroundInitializer.lambda$initialize$1((HashMap) this.f7660b, (HashMap) this.f7661c, (String) obj, (BackgroundInitializer) obj2);
                break;
        }
    }
}
