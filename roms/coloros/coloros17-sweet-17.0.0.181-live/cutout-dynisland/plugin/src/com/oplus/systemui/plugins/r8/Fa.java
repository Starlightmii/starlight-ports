package com.oplus.systemui.plugins.r8;

import java.io.File;
import java.util.Iterator;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Fa implements InterfaceC0464pl {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final Object c;

    public Fa(File start) {
        FileWalkDirection direction = FileWalkDirection.b;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.b = start;
        this.c = direction;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0464pl
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new Da(this);
            case 1:
                return new Da(this, (byte) 0);
            case 2:
                return new Bb(this);
            default:
                return new C0271io(this);
        }
    }

    public Fa(Fa sequence, com.oplus.systemui.livealert.classic.origin.m predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.b = sequence;
        this.c = predicate;
    }

    public Fa(InterfaceC0464pl sequence, Function1 transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.b = sequence;
        this.c = transformer;
    }

    public Fa(Aj getInitialValue, Function1 getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.b = getInitialValue;
        this.c = getNextValue;
    }
}
