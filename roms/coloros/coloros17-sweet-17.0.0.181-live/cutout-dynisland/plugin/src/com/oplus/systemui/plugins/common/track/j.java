package com.oplus.systemui.plugins.common.track;

import android.os.SystemClock;
import com.oplus.systemui.plugins.common.util.l;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Ref.LongRef b;

    public j(ArrayList arrayList, Ref.LongRef longRef) {
        this.a = arrayList;
        this.b = longRef;
    }

    @Override // com.oplus.systemui.plugins.common.util.l
    public final void a(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = this.a;
        Ref.LongRef longRef = this.b;
        if (z) {
            arrayList.set(0, Long.valueOf((jElapsedRealtime - longRef.element) + ((Number) arrayList.get(0)).longValue()));
        } else {
            arrayList.set(1, Long.valueOf((jElapsedRealtime - longRef.element) + ((Number) arrayList.get(1)).longValue()));
        }
        longRef.element = jElapsedRealtime;
    }
}
