package com.coui.component.responsiveui.window;

import com.coui.component.responsiveui.unit.Dp;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class WindowSizeClass {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowWidthSizeClass f4181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowHeightSizeClass f4182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowTotalSizeClass f4183c;

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final WindowSizeClass calculateFromSize(Dp dp, Dp dp2) {
            i.e(dp, "width");
            i.e(dp2, "height");
            return new WindowSizeClass(WindowWidthSizeClass.Companion.fromWidth(dp), WindowHeightSizeClass.Companion.fromHeight(dp2), WindowTotalSizeClass.Companion.fromWidthAndHeight(dp, dp2), null);
        }
    }

    public WindowSizeClass(WindowWidthSizeClass windowWidthSizeClass, WindowHeightSizeClass windowHeightSizeClass, WindowTotalSizeClass windowTotalSizeClass, f fVar) {
        this.f4181a = windowWidthSizeClass;
        this.f4182b = windowHeightSizeClass;
        this.f4183c = windowTotalSizeClass;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WindowSizeClass.class != obj.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) obj;
        return i.a(this.f4181a, windowSizeClass.f4181a) && i.a(this.f4182b, windowSizeClass.f4182b) && i.a(this.f4183c, windowSizeClass.f4183c);
    }

    public final WindowHeightSizeClass getWindowHeightSizeClass() {
        return this.f4182b;
    }

    public final WindowTotalSizeClass getWindowTotalSizeClass() {
        return this.f4183c;
    }

    public final WindowWidthSizeClass getWindowWidthSizeClass() {
        return this.f4181a;
    }

    public int hashCode() {
        return this.f4183c.hashCode() + ((this.f4182b.hashCode() + (this.f4181a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "WindowSizeClass(" + this.f4181a + ", " + this.f4182b + ", " + this.f4183c + ')';
    }
}
