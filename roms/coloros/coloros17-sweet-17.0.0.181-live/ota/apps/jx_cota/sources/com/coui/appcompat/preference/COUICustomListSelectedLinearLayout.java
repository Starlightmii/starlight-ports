package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUICustomListSelectedLinearLayout extends COUICardListSelectedItemLayout {
    public final int A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f3486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3488z;

    public COUICustomListSelectedLinearLayout(Context context) {
        this(context, null);
    }

    public static int d(TextView textView, int i7, int i10, float[] fArr) {
        if (i10 == 0 || textView == null || textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) {
            return i10;
        }
        Layout layout = textView.getLayout();
        int lineCount = layout.getLineCount();
        if (i10 != 2) {
            if (i10 != 1) {
                return i10;
            }
            fArr[1] = layout.getLineBottom(0) + i7;
            return i10 - 1;
        }
        fArr[0] = layout.getLineTop(0) + i7;
        int i11 = i10 - 1;
        if (lineCount < 2) {
            return i11;
        }
        fArr[1] = layout.getLineBottom(1) + i7;
        return i10 - 2;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        AppCompatImageView appCompatImageView;
        int measuredHeight;
        int lineCount;
        int measuredHeight2;
        int lineCount2;
        int iRound;
        super.onMeasure(i7, i10);
        View viewFindViewById = findViewById(R$id.img_layout);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || (appCompatImageView = (AppCompatImageView) findViewById(R.id.icon)) == null) {
            return;
        }
        boolean z10 = findViewById(R$id.messageLayout) != null;
        TextView textView = (TextView) findViewById(R.id.title);
        TextView textView2 = (TextView) findViewById(R.id.summary);
        if (textView == null || textView.getVisibility() != 0) {
            measuredHeight = 0;
            lineCount = 0;
        } else {
            lineCount = textView.getLineCount();
            measuredHeight = textView.getMeasuredHeight() + this.A;
        }
        if (textView2 == null || textView2.getVisibility() != 0) {
            measuredHeight2 = 0;
            lineCount2 = 0;
        } else {
            lineCount2 = textView2.getLineCount();
            measuredHeight2 = textView2.getMeasuredHeight() + this.A;
        }
        int i11 = R$id.assignment;
        TextView textView3 = (TextView) findViewById(i11);
        int lineCount3 = (z10 || textView3 == null || textView3.getVisibility() != 0) ? 0 : textView3.getLineCount();
        if (this.f3487y) {
            iRound = Math.round(appCompatImageView.getMeasuredHeight() / getContext().getResources().getDisplayMetrics().density);
        } else {
            iRound = Math.round((appCompatImageView.getDrawable() == null ? 0 : appCompatImageView.getDrawable().getIntrinsicHeight()) / getContext().getResources().getDisplayMetrics().density);
        }
        int i12 = lineCount + lineCount2 + lineCount3;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (i12 > 2) {
            layoutParams.gravity = 48;
            float[] fArr = new float[2];
            int i13 = this.f3488z;
            int i14 = measuredHeight + i13;
            d((TextView) findViewById(i11), measuredHeight2 + i14, d((TextView) findViewById(R.id.summary), i14, d((TextView) findViewById(R.id.title), i13, 2, fArr), fArr), fArr);
            int iMax = Math.max((int) (((fArr[0] + fArr[1]) / 2.0f) - (viewFindViewById.getMeasuredHeight() / 2.0f)), getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default));
            if (layoutParams.topMargin != iMax) {
                layoutParams.topMargin = iMax;
            }
        } else {
            layoutParams.gravity = 16;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_icon_margin_top);
            if (iRound == 24) {
                dimensionPixelSize = i12 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_24icon_margin_top_multiline);
            } else if (iRound == 32) {
                dimensionPixelSize = i12 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_32icon_margin_top_multiline);
            } else if (iRound == 36) {
                dimensionPixelSize = i12 <= 1 ? getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_vertical_default) : getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_36icon_margin_top_multiline);
            } else if (iRound == 50) {
                dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_50icon_margin_vertical_default);
            }
            if (layoutParams.topMargin != dimensionPixelSize || layoutParams.bottomMargin != dimensionPixelSize) {
                layoutParams.topMargin = dimensionPixelSize;
                layoutParams.bottomMargin = dimensionPixelSize;
            }
        }
        viewFindViewById.setLayoutParams(layoutParams);
        super.onMeasure(i7, i10);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f3486x) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIconMarginDependOnImageView(boolean z10) {
        this.f3487y = z10;
    }

    public COUICustomListSelectedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3486x = false;
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomListSelectedLinearLayout);
        this.f3486x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomListSelectedLinearLayout_couiPreferenceWithDividerItem, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f3488z = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_text_content_padding_top);
        this.A = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_margin_between_line);
    }
}
