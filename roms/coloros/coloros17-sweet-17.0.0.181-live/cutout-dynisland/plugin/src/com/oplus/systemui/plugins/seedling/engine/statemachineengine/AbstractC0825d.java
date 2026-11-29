package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.LinkedHashSet;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.engine.statemachineengine.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0825d extends com.oplus.systemui.plugins.seedling.engine.utils.c {
    public String d;
    public q e;
    public LinkedHashSet f;
    public final String g;
    public String h;
    public final String i;

    public AbstractC0825d(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() == 0) {
            this.i = "State-" + this.b;
        } else {
            this.i = name;
        }
        this.g = str;
    }

    public abstract com.oplus.systemui.plugins.seedling.engine.taskengine.h h();

    public abstract com.oplus.systemui.plugins.seedling.engine.taskengine.h i();

    public abstract com.oplus.systemui.plugins.seedling.engine.taskengine.h j();

    public abstract Function k();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC0825d(String name) {
        this(name, null);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
