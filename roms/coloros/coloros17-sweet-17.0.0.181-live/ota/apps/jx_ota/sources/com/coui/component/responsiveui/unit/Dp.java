package com.coui.component.responsiveui.unit;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/coui/component/responsiveui/unit/Dp;", "", "", "value", "<init>", "(F)V", "Landroid/content/Context;", "context", "toPixel", "(Landroid/content/Context;)F", "other", "", "compareTo", "(Lcom/coui/component/responsiveui/unit/Dp;)I", "plus", "(Lcom/coui/component/responsiveui/unit/Dp;)Lcom/coui/component/responsiveui/unit/Dp;", "minus", "div", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "getValue", "()F", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Dp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final float value;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/coui/component/responsiveui/unit/Dp$Companion;", "", "Landroid/content/Context;", "context", "", "pixel", "Lcom/coui/component/responsiveui/unit/Dp;", "pixel2Dp", "(Landroid/content/Context;I)Lcom/coui/component/responsiveui/unit/Dp;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public final Dp pixel2Dp(Context context, int pixel) {
            j.g(context, "context");
            return DpKt.pixel2Dp(pixel, context);
        }
    }

    public Dp(float f3) {
        this.value = f3;
    }

    public final int compareTo(Dp other) {
        j.g(other, "other");
        return Float.compare(this.value, other.value);
    }

    public final Dp div(Dp other) {
        j.g(other, "other");
        return new Dp(this.value / other.value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Dp.class == other.getClass() && Float.compare(this.value, ((Dp) other).value) == 0;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return Float.hashCode(this.value);
    }

    public final Dp minus(Dp other) {
        j.g(other, "other");
        return new Dp(this.value - other.value);
    }

    public final Dp plus(Dp other) {
        j.g(other, "other");
        return new Dp(this.value + other.value);
    }

    public final float toPixel(Context context) {
        j.g(context, "context");
        return this.value * context.getResources().getDisplayMetrics().density;
    }

    public String toString() {
        return this.value + " dp";
    }
}
