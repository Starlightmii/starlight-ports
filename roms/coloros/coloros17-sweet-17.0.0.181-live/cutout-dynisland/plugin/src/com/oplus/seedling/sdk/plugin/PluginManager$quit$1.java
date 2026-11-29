package com.oplus.seedling.sdk.plugin;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.seedling.sdk.plugin.PluginManager", f = "PluginManager.kt", i = {0}, l = {323}, m = "quit$pantanal_client_release", n = {"this"}, s = {"L$0"})
public final class PluginManager$quit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PluginManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginManager$quit$1(PluginManager pluginManager, Continuation<? super PluginManager$quit$1> continuation) {
        super(continuation);
        this.this$0 = pluginManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.quit$pantanal_client_release(this);
    }
}
