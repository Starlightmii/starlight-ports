package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import com.oplus.systemui.plugins.r8.C0512re;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final kotlinx.coroutines.android.a a;

    static {
        R8 r8 = R8.a;
        a = Nf.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.systemui.plugins.r8.pe, com.oplus.systemui.plugins.shared.template.common.m] */
    public static final a a(View view, CoroutineContext coroutineContext, Function3 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(block, "block");
        CoroutineContext coroutineContextPlus = a.plus(coroutineContext);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? mVar = new m(view);
        Lifecycle$State state = Lifecycle$State.d;
        C0512re c0512re = mVar.b;
        c0512re.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        c0512re.c("setCurrentState");
        c0512re.e(state);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(mVar), coroutineContextPlus, new RepeatWhenAttachedKt$createLifecycleOwnerAndRun$1$1(block, mVar, view, null), 2);
        objectRef.element = mVar;
        return new a(objectRef);
    }
}
