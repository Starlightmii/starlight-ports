package com.google.android.setupdesign;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupdesign.view.BottomScrollView;
import com.google.android.setupdesign.view.Illustration;
import com.google.android.setupdesign.view.NavigationBar;
import x6.d;
import x6.e;
import x6.g;

/* JADX INFO: loaded from: classes.dex */
public class SetupWizardLayout extends TemplateLayout {

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5967a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f5967a ? 1 : 0);
        }
    }

    public SetupWizardLayout(Context context) {
        super(context);
        j(null, R$attr.sudLayoutTheme);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = R$id.sud_layout_content;
        }
        return super.a(i9);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public View g(LayoutInflater layoutInflater, int i9) {
        if (i9 == 0) {
            i9 = R$layout.sud_template;
        }
        return d(layoutInflater, R$style.SudThemeMaterial_Light, i9);
    }

    public CharSequence getHeaderText() {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            return textViewA.getText();
        }
        return null;
    }

    public TextView getHeaderTextView() {
        return ((x6.a) c(x6.a.class)).a();
    }

    public NavigationBar getNavigationBar() {
        View viewB = ((d) c(d.class)).f13573a.b(R$id.sud_layout_navigation_bar);
        if (viewB instanceof NavigationBar) {
            return (NavigationBar) viewB;
        }
        return null;
    }

    public ColorStateList getProgressBarColor() {
        return ((e) c(e.class)).f13575b;
    }

    public ScrollView getScrollView() {
        View viewB = b(R$id.sud_bottom_scroll_view);
        if (viewB instanceof ScrollView) {
            return (ScrollView) viewB;
        }
        return null;
    }

    public final void j(AttributeSet attributeSet, int i9) {
        i(s6.e.class, new s6.e(this, null));
        i(x6.a.class, new x6.a(this, attributeSet, i9));
        i(e.class, new e(this));
        i(d.class, new d(this));
        i(g.class, new g());
        ScrollView scrollView = getScrollView();
        if (scrollView != null && !(scrollView instanceof BottomScrollView)) {
            Log.w("ScrollViewDelegate", "Cannot set non-BottomScrollView. Found=" + scrollView);
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudSetupWizardLayout, i9, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudSetupWizardLayout_sudBackground);
        if (drawable != null) {
            setLayoutBackground(drawable);
        } else {
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudSetupWizardLayout_sudBackgroundTile);
            if (drawable2 != null) {
                setBackgroundTile(drawable2);
            }
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudSetupWizardLayout_sudIllustration);
        if (drawable3 != null) {
            setIllustration(drawable3);
        } else {
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudSetupWizardLayout_sudIllustrationImage);
            Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudSetupWizardLayout_sudIllustrationHorizontalTile);
            if (drawable4 != null && drawable5 != null) {
                View viewB = b(R$id.sud_layout_decor);
                if (viewB instanceof Illustration) {
                    Illustration illustration = (Illustration) viewB;
                    if (getContext().getResources().getBoolean(R$bool.sudUseTabletLayout)) {
                        if (drawable5 instanceof BitmapDrawable) {
                            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable5;
                            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
                            bitmapDrawable.setGravity(48);
                        }
                        if (drawable4 instanceof BitmapDrawable) {
                            ((BitmapDrawable) drawable4).setGravity(51);
                        }
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable5, drawable4});
                        layerDrawable.setAutoMirrored(true);
                        drawable4 = layerDrawable;
                    } else {
                        drawable4.setAutoMirrored(true);
                    }
                    illustration.setIllustration(drawable4);
                }
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudSetupWizardLayout_sudDecorPaddingTop, -1);
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.sud_decor_padding_top);
        }
        setDecorPaddingTop(dimensionPixelSize);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SudSetupWizardLayout_sudIllustrationAspectRatio, -1.0f);
        if (f3 == -1.0f) {
            TypedValue typedValue = new TypedValue();
            getResources().getValue(R$dimen.sud_illustration_aspect_ratio, typedValue, true);
            f3 = typedValue.getFloat();
        }
        setIllustrationAspectRatio(f3);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setProgressBarShown(savedState.f5967a);
        } else {
            Log.w("SetupWizardLayout", "Ignoring restore instance state " + parcelable);
            super.onRestoreInstanceState(parcelable);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        boolean z10 = false;
        savedState.f5967a = false;
        View viewB = ((e) c(e.class)).f13574a.b(R$id.sud_layout_progress);
        if (viewB != null && viewB.getVisibility() == 0) {
            z10 = true;
        }
        savedState.f5967a = z10;
        return savedState;
    }

    public void setBackgroundTile(int i9) {
        setBackgroundTile(getContext().getResources().getDrawable(i9));
    }

    public void setDecorPaddingTop(int i9) {
        View viewB = b(R$id.sud_layout_decor);
        if (viewB != null) {
            viewB.setPadding(viewB.getPaddingLeft(), i9, viewB.getPaddingRight(), viewB.getPaddingBottom());
        }
    }

    public void setHeaderText(int i9) {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            textViewA.setText(i9);
        }
    }

    public void setIllustration(Drawable drawable) {
        View viewB = b(R$id.sud_layout_decor);
        if (viewB instanceof Illustration) {
            ((Illustration) viewB).setIllustration(drawable);
        }
    }

    public void setIllustrationAspectRatio(float f3) {
        View viewB = b(R$id.sud_layout_decor);
        if (viewB instanceof Illustration) {
            ((Illustration) viewB).setAspectRatio(f3);
        }
    }

    public void setLayoutBackground(Drawable drawable) {
        View viewB = b(R$id.sud_layout_decor);
        if (viewB != null) {
            viewB.setBackgroundDrawable(drawable);
        }
    }

    public void setProgressBarColor(ColorStateList colorStateList) {
        e eVar = (e) c(e.class);
        eVar.f13575b = colorStateList;
        ProgressBar progressBar = (ProgressBar) eVar.f13574a.b(R$id.sud_layout_progress);
        if (progressBar != null) {
            progressBar.setIndeterminateTintList(colorStateList);
            progressBar.setProgressBackgroundTintList(colorStateList);
        }
    }

    public void setProgressBarShown(boolean z10) {
        ((e) c(e.class)).a(z10);
    }

    public SetupWizardLayout(Context context, int i9) {
        super(context);
        j(null, R$attr.sudLayoutTheme);
    }

    private void setBackgroundTile(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            ((BitmapDrawable) drawable).setTileModeXY(tileMode, tileMode);
        }
        setLayoutBackground(drawable);
    }

    public void setHeaderText(CharSequence charSequence) {
        TextView textViewA = ((x6.a) c(x6.a.class)).a();
        if (textViewA != null) {
            textViewA.setText(charSequence);
        }
    }

    public SetupWizardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j(attributeSet, R$attr.sudLayoutTheme);
    }

    @TargetApi(11)
    public SetupWizardLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        j(attributeSet, i9);
    }
}
