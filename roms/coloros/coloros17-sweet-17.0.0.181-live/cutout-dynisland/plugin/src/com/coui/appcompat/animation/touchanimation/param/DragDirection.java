package com.coui.appcompat.animation.touchanimation.param;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DragDirection {
    public static final DragDirection b;
    public static final DragDirection c;
    public static final DragDirection d;
    public static final /* synthetic */ DragDirection[] e;

    static {
        DragDirection dragDirection = new DragDirection("X", 0);
        b = dragDirection;
        DragDirection dragDirection2 = new DragDirection("Y", 1);
        c = dragDirection2;
        DragDirection dragDirection3 = new DragDirection("XY", 2);
        d = dragDirection3;
        DragDirection[] dragDirectionArr = {dragDirection, dragDirection2, dragDirection3};
        e = dragDirectionArr;
        a.a(dragDirectionArr);
    }

    public static DragDirection valueOf(String str) {
        return (DragDirection) Enum.valueOf(DragDirection.class, str);
    }

    public static DragDirection[] values() {
        return (DragDirection[]) e.clone();
    }
}
