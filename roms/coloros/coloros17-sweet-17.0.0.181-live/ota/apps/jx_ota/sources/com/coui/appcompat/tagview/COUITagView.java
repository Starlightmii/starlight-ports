package com.coui.appcompat.tagview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.support.appcompat.R$color;
import com.support.reddot.R$dimen;
import com.support.reddot.R$id;
import com.support.reddot.R$layout;
import com.support.reddot.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000fJ\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0013J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b \u0010\u000fJ\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/coui/appcompat/tagview/COUITagView;", "Lcom/coui/appcompat/tagview/COUITagBackgroundView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "resId", "Lkotlin/n;", "setLeftImageResoure", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setLeftImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "bitmap", "setLeftImageBitmap", "(Landroid/graphics/Bitmap;)V", "setImageResoure", "setImageDrawable", "setImageBitmap", "", "tagText", "setTagText", "(Ljava/lang/String;)V", "tagTextColor", "setTagTextColor", "tagTextSize", "setTagTextSize", "coui-support-reddot_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class COUITagView extends COUITagBackgroundView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f4762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f4763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f4764w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context) {
        this(context, null);
        j.g(context, "context");
    }

    public final void setImageBitmap(Bitmap bitmap) {
        j.g(bitmap, "bitmap");
        ImageView imageView = this.f4763v;
        if (imageView == null) {
            j.n("imageView");
            throw null;
        }
        imageView.setImageBitmap(bitmap);
        ImageView imageView2 = this.f4763v;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("imageView");
            throw null;
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        j.g(drawable, "drawable");
        ImageView imageView = this.f4763v;
        if (imageView == null) {
            j.n("imageView");
            throw null;
        }
        imageView.setImageDrawable(drawable);
        ImageView imageView2 = this.f4763v;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("imageView");
            throw null;
        }
    }

    public final void setImageResoure(int resId) {
        ImageView imageView = this.f4763v;
        if (imageView == null) {
            j.n("imageView");
            throw null;
        }
        imageView.setImageResource(resId);
        ImageView imageView2 = this.f4763v;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("imageView");
            throw null;
        }
    }

    public final void setLeftImageBitmap(Bitmap bitmap) {
        j.g(bitmap, "bitmap");
        ImageView imageView = this.f4762u;
        if (imageView == null) {
            j.n("leftImageView");
            throw null;
        }
        imageView.setImageBitmap(bitmap);
        ImageView imageView2 = this.f4762u;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("leftImageView");
            throw null;
        }
    }

    public final void setLeftImageDrawable(Drawable drawable) {
        j.g(drawable, "drawable");
        ImageView imageView = this.f4762u;
        if (imageView == null) {
            j.n("leftImageView");
            throw null;
        }
        imageView.setImageDrawable(drawable);
        ImageView imageView2 = this.f4762u;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("leftImageView");
            throw null;
        }
    }

    public final void setLeftImageResoure(int resId) {
        ImageView imageView = this.f4762u;
        if (imageView == null) {
            j.n("leftImageView");
            throw null;
        }
        imageView.setImageResource(resId);
        ImageView imageView2 = this.f4762u;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            j.n("leftImageView");
            throw null;
        }
    }

    public final void setTagText(String tagText) {
        j.g(tagText, "tagText");
        TextView textView = this.f4764w;
        if (textView == null) {
            j.n("tagView");
            throw null;
        }
        textView.setText(tagText);
        TextView textView2 = this.f4764w;
        if (textView2 != null) {
            textView2.setVisibility(0);
        } else {
            j.n("tagView");
            throw null;
        }
    }

    public final void setTagTextColor(int tagTextColor) {
        TextView textView = this.f4764w;
        if (textView != null) {
            textView.setTextColor(tagTextColor);
        } else {
            j.n("tagView");
            throw null;
        }
    }

    public final void setTagTextSize(int tagTextSize) {
        TextView textView = this.f4764w;
        if (textView != null) {
            textView.setTextSize(0, tagTextSize);
        } else {
            j.n("tagView");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        j.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        j.g(context, "context");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.coui_tag_view_layout, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tagBackground);
        j.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.tagLeftImageView);
        j.f(viewFindViewById2, "findViewById(...)");
        this.f4762u = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tagImageView);
        j.f(viewFindViewById3, "findViewById(...)");
        this.f4763v = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tagTextView);
        j.f(viewFindViewById4, "findViewById(...)");
        this.f4764w = (TextView) viewFindViewById4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITagView, i9, 0);
        j.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUITagView_couiTagViewLeftDrawable);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITagView_couiTagViewLeftDrawableTint, 0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUITagView_couiDrawableTagViewImage);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITagView_couiDrawableTagViewImageTint, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUITagView_couiTagViewText);
        int color3 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUITagView_couiTagViewTextColor, context.getColor(R$color.coui_color_white));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUITagView_couiTagViewTextSize, context.getResources().getDimensionPixelSize(R$dimen.coui_default_tag_textsize));
        if (drawable != null) {
            if (color != 0) {
                drawable.setTint(color);
            }
            ImageView imageView = this.f4762u;
            if (imageView == null) {
                j.n("leftImageView");
                throw null;
            }
            imageView.setImageDrawable(drawable);
        } else {
            ImageView imageView2 = this.f4762u;
            if (imageView2 == null) {
                j.n("leftImageView");
                throw null;
            }
            imageView2.setVisibility(8);
        }
        if (drawable2 != null) {
            if (color2 != 0) {
                drawable2.setTint(color2);
            }
            ImageView imageView3 = this.f4763v;
            if (imageView3 == null) {
                j.n("imageView");
                throw null;
            }
            imageView3.setImageDrawable(drawable2);
        } else {
            ImageView imageView4 = this.f4763v;
            if (imageView4 == null) {
                j.n("imageView");
                throw null;
            }
            imageView4.setVisibility(8);
        }
        if (string != null) {
            TextView textView = this.f4764w;
            if (textView == null) {
                j.n("tagView");
                throw null;
            }
            textView.setText(string);
        } else {
            TextView textView2 = this.f4764w;
            if (textView2 == null) {
                j.n("tagView");
                throw null;
            }
            textView2.setVisibility(8);
        }
        TextView textView3 = this.f4764w;
        if (textView3 != null) {
            textView3.setTextColor(color3);
            TextView textView4 = this.f4764w;
            if (textView4 != null) {
                textView4.setTextSize(0, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                return;
            } else {
                j.n("tagView");
                throw null;
            }
        }
        j.n("tagView");
        throw null;
    }
}
