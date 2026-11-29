package com.coui.component.responsiveui.window;

import com.coui.component.responsiveui.unit.Dp;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowSizeClass;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "a", "Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "getWindowWidthSizeClass", "()Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "windowWidthSizeClass", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "b", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "getWindowHeightSizeClass", "()Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "windowHeightSizeClass", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "c", "Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "getWindowTotalSizeClass", "()Lcom/coui/component/responsiveui/window/WindowTotalSizeClass;", "windowTotalSizeClass", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WindowSizeClass {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final WindowWidthSizeClass windowWidthSizeClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final WindowHeightSizeClass windowHeightSizeClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final WindowTotalSizeClass windowTotalSizeClass;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowSizeClass$Companion;", "", "Lcom/coui/component/responsiveui/unit/Dp;", Fields.WIDTH_FIELD, Fields.HEIGHT_FIELD, "Lcom/coui/component/responsiveui/window/WindowSizeClass;", "calculateFromSize", "(Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;)Lcom/coui/component/responsiveui/window/WindowSizeClass;", "", "TAG", "Ljava/lang/String;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public final WindowSizeClass calculateFromSize(Dp width, Dp height) {
            j.g(width, "width");
            j.g(height, "height");
            return new WindowSizeClass(WindowWidthSizeClass.INSTANCE.fromWidth(width), WindowHeightSizeClass.INSTANCE.fromHeight(height), WindowTotalSizeClass.INSTANCE.fromWidthAndHeight(width, height), null);
        }
    }

    public WindowSizeClass(WindowWidthSizeClass windowWidthSizeClass, WindowHeightSizeClass windowHeightSizeClass, WindowTotalSizeClass windowTotalSizeClass, f fVar) {
        this.windowWidthSizeClass = windowWidthSizeClass;
        this.windowHeightSizeClass = windowHeightSizeClass;
        this.windowTotalSizeClass = windowTotalSizeClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WindowSizeClass.class != other.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) other;
        return j.b(this.windowWidthSizeClass, windowSizeClass.windowWidthSizeClass) && j.b(this.windowHeightSizeClass, windowSizeClass.windowHeightSizeClass) && j.b(this.windowTotalSizeClass, windowSizeClass.windowTotalSizeClass);
    }

    public final WindowHeightSizeClass getWindowHeightSizeClass() {
        return this.windowHeightSizeClass;
    }

    public final WindowTotalSizeClass getWindowTotalSizeClass() {
        return this.windowTotalSizeClass;
    }

    public final WindowWidthSizeClass getWindowWidthSizeClass() {
        return this.windowWidthSizeClass;
    }

    public int hashCode() {
        return this.windowTotalSizeClass.hashCode() + ((this.windowHeightSizeClass.hashCode() + (this.windowWidthSizeClass.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "WindowSizeClass(" + this.windowWidthSizeClass + ", " + this.windowHeightSizeClass + ", " + this.windowTotalSizeClass + ')';
    }
}
