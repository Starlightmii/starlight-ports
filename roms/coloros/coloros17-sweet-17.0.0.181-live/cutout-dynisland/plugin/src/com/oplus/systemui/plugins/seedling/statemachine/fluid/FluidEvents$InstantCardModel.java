package com.oplus.systemui.plugins.seedling.statemachine.fluid;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FluidEvents$InstantCardModel {
    public static final FluidEvents$InstantCardModel b;
    public static final FluidEvents$InstantCardModel c;
    public static final FluidEvents$InstantCardModel d;
    public static final /* synthetic */ FluidEvents$InstantCardModel[] e;

    static {
        FluidEvents$InstantCardModel fluidEvents$InstantCardModel = new FluidEvents$InstantCardModel("SMALL", 0);
        b = fluidEvents$InstantCardModel;
        FluidEvents$InstantCardModel fluidEvents$InstantCardModel2 = new FluidEvents$InstantCardModel("EXPAND", 1);
        c = fluidEvents$InstantCardModel2;
        FluidEvents$InstantCardModel fluidEvents$InstantCardModel3 = new FluidEvents$InstantCardModel("IRREGULAR", 2);
        d = fluidEvents$InstantCardModel3;
        FluidEvents$InstantCardModel[] fluidEvents$InstantCardModelArr = {fluidEvents$InstantCardModel, fluidEvents$InstantCardModel2, fluidEvents$InstantCardModel3};
        e = fluidEvents$InstantCardModelArr;
        kotlin.enums.a.a(fluidEvents$InstantCardModelArr);
    }

    public static FluidEvents$InstantCardModel valueOf(String str) {
        return (FluidEvents$InstantCardModel) Enum.valueOf(FluidEvents$InstantCardModel.class, str);
    }

    public static FluidEvents$InstantCardModel[] values() {
        return (FluidEvents$InstantCardModel[]) e.clone();
    }
}
