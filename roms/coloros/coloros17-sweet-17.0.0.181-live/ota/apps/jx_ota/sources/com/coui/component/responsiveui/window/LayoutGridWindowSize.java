package com.coui.component.responsiveui.window;

import android.content.Context;
import com.coui.component.responsiveui.unit.Dp;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\bB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u000b\u0012\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "", "", Fields.WIDTH_FIELD, Fields.HEIGHT_FIELD, "<init>", "(II)V", "windowSize", "(Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/unit/Dp;", "(Landroid/content/Context;Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "component1", "component2", "copy", "(II)Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "a", "I", "getWidth", "setWidth", "(I)V", "b", "getHeight", "setHeight", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LayoutGridWindowSize {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int height;

    public LayoutGridWindowSize(int i9, int i10) {
        this.width = i9;
        this.height = i10;
    }

    public static /* synthetic */ LayoutGridWindowSize copy$default(LayoutGridWindowSize layoutGridWindowSize, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = layoutGridWindowSize.width;
        }
        if ((i11 & 2) != 0) {
            i10 = layoutGridWindowSize.height;
        }
        return layoutGridWindowSize.copy(i9, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final LayoutGridWindowSize copy(int width, int height) {
        return new LayoutGridWindowSize(width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && LayoutGridWindowSize.class == other.getClass()) {
            LayoutGridWindowSize layoutGridWindowSize = (LayoutGridWindowSize) other;
            if (this.width == layoutGridWindowSize.width && this.height == layoutGridWindowSize.height) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final void setHeight(int i9) {
        this.height = i9;
    }

    public final void setWidth(int i9) {
        this.width = i9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("(width = ");
        sb2.append(this.width);
        sb2.append(", height = ");
        return a.g(sb2, this.height, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayoutGridWindowSize(LayoutGridWindowSize windowSize) {
        this(windowSize.width, windowSize.height);
        j.g(windowSize, "windowSize");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayoutGridWindowSize(Context context, Dp width, Dp height) {
        this((int) width.toPixel(context), (int) height.toPixel(context));
        j.g(context, "context");
        j.g(width, "width");
        j.g(height, "height");
    }
}
