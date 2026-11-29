package com.coui.appcompat.animation.touchanimation.param;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/coui/appcompat/animation/touchanimation/param/DragDirection;", "", "X", "Y", "XY", "coui-support-animation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DragDirection {
    public static final DragDirection X;
    public static final DragDirection XY;
    public static final DragDirection Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DragDirection[] f3304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f3305b;

    static {
        DragDirection dragDirection = new DragDirection("X", 0);
        X = dragDirection;
        DragDirection dragDirection2 = new DragDirection("Y", 1);
        Y = dragDirection2;
        DragDirection dragDirection3 = new DragDirection("XY", 2);
        XY = dragDirection3;
        DragDirection[] dragDirectionArr = {dragDirection, dragDirection2, dragDirection3};
        f3304a = dragDirectionArr;
        f3305b = b.a(dragDirectionArr);
    }

    public static a getEntries() {
        return f3305b;
    }

    public static DragDirection valueOf(String str) {
        return (DragDirection) Enum.valueOf(DragDirection.class, str);
    }

    public static DragDirection[] values() {
        return (DragDirection[]) f3304a.clone();
    }
}
