package x6;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.R$id;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GlifLayout f13567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13568b;
    public final ImageView.ScaleType c;

    public b(GlifLayout glifLayout, AttributeSet attributeSet, int i9) {
        ImageView imageViewA;
        ImageView imageViewA2;
        this.f13567a = glifLayout;
        Context context = glifLayout.getContext();
        ImageView imageViewA3 = a();
        if (imageViewA3 != null) {
            this.f13568b = imageViewA3.getLayoutParams().height;
            this.c = imageViewA3.getScaleType();
        } else {
            this.f13568b = 0;
            this.c = null;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudIconMixin, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudIconMixin_android_icon, 0);
        if (resourceId != 0 && (imageViewA2 = a()) != null) {
            imageViewA2.setImageResource(resourceId);
            imageViewA2.setVisibility(resourceId != 0 ? 0 : 8);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SudIconMixin_sudUpscaleIcon, false);
        ImageView imageViewA4 = a();
        if (imageViewA4 != null) {
            ViewGroup.LayoutParams layoutParams = imageViewA4.getLayoutParams();
            layoutParams.height = z10 ? imageViewA4.getMaxHeight() : this.f13568b;
            imageViewA4.setLayoutParams(layoutParams);
            imageViewA4.setScaleType(z10 ? ImageView.ScaleType.FIT_CENTER : this.c);
        }
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SudIconMixin_sudIconTint, 0);
        if (color != 0 && (imageViewA = a()) != null) {
            imageViewA.setColorFilter(color);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final ImageView a() {
        return (ImageView) this.f13567a.b(R$id.sud_layout_icon);
    }
}
