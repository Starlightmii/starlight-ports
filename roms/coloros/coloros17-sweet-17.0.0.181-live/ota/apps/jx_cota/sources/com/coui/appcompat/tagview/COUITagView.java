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
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class COUITagView extends COUITagBackgroundView {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f4036o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ImageView f4037p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f4038q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context) {
        this(context, null);
        i.e(context, "context");
    }

    public final void setImageBitmap(Bitmap bitmap) {
        i.e(bitmap, "bitmap");
        ImageView imageView = this.f4037p;
        if (imageView == null) {
            i.h("imageView");
            throw null;
        }
        imageView.setImageBitmap(bitmap);
        ImageView imageView2 = this.f4037p;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("imageView");
            throw null;
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        i.e(drawable, "drawable");
        ImageView imageView = this.f4037p;
        if (imageView == null) {
            i.h("imageView");
            throw null;
        }
        imageView.setImageDrawable(drawable);
        ImageView imageView2 = this.f4037p;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("imageView");
            throw null;
        }
    }

    public final void setImageResoure(int i7) {
        ImageView imageView = this.f4037p;
        if (imageView == null) {
            i.h("imageView");
            throw null;
        }
        imageView.setImageResource(i7);
        ImageView imageView2 = this.f4037p;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("imageView");
            throw null;
        }
    }

    public final void setLeftImageBitmap(Bitmap bitmap) {
        i.e(bitmap, "bitmap");
        ImageView imageView = this.f4036o;
        if (imageView == null) {
            i.h("leftImageView");
            throw null;
        }
        imageView.setImageBitmap(bitmap);
        ImageView imageView2 = this.f4036o;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("leftImageView");
            throw null;
        }
    }

    public final void setLeftImageDrawable(Drawable drawable) {
        i.e(drawable, "drawable");
        ImageView imageView = this.f4036o;
        if (imageView == null) {
            i.h("leftImageView");
            throw null;
        }
        imageView.setImageDrawable(drawable);
        ImageView imageView2 = this.f4036o;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("leftImageView");
            throw null;
        }
    }

    public final void setLeftImageResoure(int i7) {
        ImageView imageView = this.f4036o;
        if (imageView == null) {
            i.h("leftImageView");
            throw null;
        }
        imageView.setImageResource(i7);
        ImageView imageView2 = this.f4036o;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        } else {
            i.h("leftImageView");
            throw null;
        }
    }

    public final void setTagText(String str) {
        i.e(str, "tagText");
        TextView textView = this.f4038q;
        if (textView == null) {
            i.h("tagView");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.f4038q;
        if (textView2 != null) {
            textView2.setVisibility(0);
        } else {
            i.h("tagView");
            throw null;
        }
    }

    public final void setTagTextColor(int i7) {
        TextView textView = this.f4038q;
        if (textView != null) {
            textView.setTextColor(i7);
        } else {
            i.h("tagView");
            throw null;
        }
    }

    public final void setTagTextSize(int i7) {
        TextView textView = this.f4038q;
        if (textView != null) {
            textView.setTextSize(0, i7);
        } else {
            i.h("tagView");
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        i.e(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUITagView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        i.e(context, "context");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.coui_tag_view_layout, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tagBackground);
        i.d(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.tagLeftImageView);
        i.d(viewFindViewById2, "findViewById(...)");
        this.f4036o = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tagImageView);
        i.d(viewFindViewById3, "findViewById(...)");
        this.f4037p = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tagTextView);
        i.d(viewFindViewById4, "findViewById(...)");
        this.f4038q = (TextView) viewFindViewById4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITagView, i7, 0);
        i.d(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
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
            ImageView imageView = this.f4036o;
            if (imageView == null) {
                i.h("leftImageView");
                throw null;
            }
            imageView.setImageDrawable(drawable);
        } else {
            ImageView imageView2 = this.f4036o;
            if (imageView2 == null) {
                i.h("leftImageView");
                throw null;
            }
            imageView2.setVisibility(8);
        }
        if (drawable2 != null) {
            if (color2 != 0) {
                drawable2.setTint(color2);
            }
            ImageView imageView3 = this.f4037p;
            if (imageView3 == null) {
                i.h("imageView");
                throw null;
            }
            imageView3.setImageDrawable(drawable2);
        } else {
            ImageView imageView4 = this.f4037p;
            if (imageView4 == null) {
                i.h("imageView");
                throw null;
            }
            imageView4.setVisibility(8);
        }
        if (string != null) {
            TextView textView = this.f4038q;
            if (textView == null) {
                i.h("tagView");
                throw null;
            }
            textView.setText(string);
        } else {
            TextView textView2 = this.f4038q;
            if (textView2 == null) {
                i.h("tagView");
                throw null;
            }
            textView2.setVisibility(8);
        }
        TextView textView3 = this.f4038q;
        if (textView3 != null) {
            textView3.setTextColor(color3);
            TextView textView4 = this.f4038q;
            if (textView4 != null) {
                textView4.setTextSize(0, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                return;
            } else {
                i.h("tagView");
                throw null;
            }
        }
        i.h("tagView");
        throw null;
    }
}
