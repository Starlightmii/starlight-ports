package com.oplus.systemui.livealert.notification.source;

import android.content.ComponentName;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.livealert.seedling.source.SeedlingSourceProvider;
import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.common.transition.p;
import com.oplus.systemui.plugins.shared.template.component.module.v;
import com.oplus.utrace.db.DBWrapper;
import com.oplus.wrapper.window.TransitionInfo;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return ((Boolean) ((d) this.b).invoke(obj)).booleanValue();
            case 1:
                return ((Boolean) ((d) this.b).invoke(obj)).booleanValue();
            case 2:
                return ((Boolean) ((d) this.b).invoke(obj)).booleanValue();
            case 3:
                return SeedlingSourceProvider.pidObserver$lambda$7$lambda$6$lambda$1((g) this.b, obj);
            case 4:
                return SeedlingSourceProvider.pidObserver$lambda$7$lambda$6$lambda$5$lambda$4((z) this.b, obj);
            case 5:
                return ((Boolean) ((m) this.b).invoke(obj)).booleanValue();
            case 6:
                return ((Boolean) ((g) this.b).invoke(obj)).booleanValue();
            case 7:
                TransitionInfo.Change change = (TransitionInfo.Change) obj;
                Intrinsics.checkNotNullParameter(change, "change");
                if (((ComponentName) o.x(change, "getActivityComponent", null, new Object[0])) != null) {
                    return true;
                }
                return ((p) this.b).test(change);
            case 8:
                return ((Boolean) ((z) this.b).invoke(obj)).booleanValue();
            case 9:
                return ((Boolean) ((m) this.b).invoke(obj)).booleanValue();
            case 10:
                return ((Boolean) ((v) this.b).invoke(obj)).booleanValue();
            default:
                return DBWrapper.internalDeleteTrace$lambda$14((Function1) this.b, obj);
        }
    }
}
