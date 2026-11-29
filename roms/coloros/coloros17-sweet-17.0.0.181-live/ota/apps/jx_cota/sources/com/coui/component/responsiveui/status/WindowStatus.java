package com.coui.component.responsiveui.status;

import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import com.coui.component.responsiveui.window.WindowSizeClass;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class WindowStatus implements IWindowStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WindowSizeClass f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutGridWindowSize f4173c;

    public WindowStatus(int i7, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        i.e(windowSizeClass, "windowSizeClass");
        i.e(layoutGridWindowSize, "layoutGridWindowSize");
        this.f4171a = i7;
        this.f4172b = windowSizeClass;
        this.f4173c = layoutGridWindowSize;
    }

    public static /* synthetic */ WindowStatus copy$default(WindowStatus windowStatus, int i7, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = windowStatus.f4171a;
        }
        if ((i10 & 2) != 0) {
            windowSizeClass = windowStatus.f4172b;
        }
        if ((i10 & 4) != 0) {
            layoutGridWindowSize = windowStatus.f4173c;
        }
        return windowStatus.copy(i7, windowSizeClass, layoutGridWindowSize);
    }

    public final int component1() {
        return this.f4171a;
    }

    public final WindowSizeClass component2() {
        return this.f4172b;
    }

    public final LayoutGridWindowSize component3() {
        return this.f4173c;
    }

    public final WindowStatus copy(int i7, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize) {
        i.e(windowSizeClass, "windowSizeClass");
        i.e(layoutGridWindowSize, "layoutGridWindowSize");
        return new WindowStatus(i7, windowSizeClass, layoutGridWindowSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowStatus)) {
            return false;
        }
        WindowStatus windowStatus = (WindowStatus) obj;
        return this.f4171a == windowStatus.f4171a && i.a(this.f4172b, windowStatus.f4172b) && i.a(this.f4173c, windowStatus.f4173c);
    }

    public final LayoutGridWindowSize getLayoutGridWindowSize() {
        return this.f4173c;
    }

    public final int getOrientation() {
        return this.f4171a;
    }

    public final WindowSizeClass getWindowSizeClass() {
        return this.f4172b;
    }

    public int hashCode() {
        return this.f4173c.hashCode() + ((this.f4172b.hashCode() + (Integer.hashCode(this.f4171a) * 31)) * 31);
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public LayoutGridWindowSize layoutGridWindowSize() {
        return this.f4173c;
    }

    public final void setLayoutGridWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        i.e(layoutGridWindowSize, "<set-?>");
        this.f4173c = layoutGridWindowSize;
    }

    public final void setOrientation(int i7) {
        this.f4171a = i7;
    }

    public final void setWindowSizeClass(WindowSizeClass windowSizeClass) {
        i.e(windowSizeClass, "<set-?>");
        this.f4172b = windowSizeClass;
    }

    public String toString() {
        return "WindowStatus { orientation = " + this.f4171a + ", windowSizeClass = " + this.f4172b + ", windowSize = " + this.f4173c + " }";
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public int windowOrientation() {
        return this.f4171a;
    }

    @Override // com.coui.component.responsiveui.status.IWindowStatus
    public WindowSizeClass windowSizeClass() {
        return this.f4172b;
    }

    public /* synthetic */ WindowStatus(int i7, WindowSizeClass windowSizeClass, LayoutGridWindowSize layoutGridWindowSize, int i10, f fVar) {
        this((i10 & 1) != 0 ? 0 : i7, windowSizeClass, layoutGridWindowSize);
    }
}
