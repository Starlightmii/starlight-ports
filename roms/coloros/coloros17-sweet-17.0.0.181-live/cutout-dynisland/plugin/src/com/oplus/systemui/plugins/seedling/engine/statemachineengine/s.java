package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Consumer c;

    public /* synthetic */ s(Consumer consumer, int i) {
        this.b = i;
        this.c = consumer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return "removeEmptyListener:" + this.c;
            case 1:
                return "emptyEvent: emptyListener:" + this.c;
            default:
                return "addEmptyListener:" + this.c;
        }
    }
}
