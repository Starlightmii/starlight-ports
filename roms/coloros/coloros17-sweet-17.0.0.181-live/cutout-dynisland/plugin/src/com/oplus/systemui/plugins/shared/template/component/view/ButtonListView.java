package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.H6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ButtonListView extends LinearLayout {
    public int b;
    public int c;
    public String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 5;
        this.c = context.getResources().getDimensionPixelSize(R.dimen.button_actions_icon_space);
        setOrientation(0);
        setGravity(16);
    }

    public final void a(List list, String str, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        ArrayList arrayList2 = new ArrayList(string.length());
        for (int i2 = 0; i2 < string.length(); i2++) {
            arrayList2.add(Integer.valueOf(CharsKt.digitToInt(string.charAt(i2))));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            int iIntValue = ((Number) obj).intValue();
            if (1 <= iIntValue && iIntValue < 6) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.size() != list.size() || list.size() == 1) {
            c(list, arrayList);
            return;
        }
        setGravity(16);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setGravity(8388627);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.setGravity(8388629);
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        int i4 = 0;
        for (Object obj2 : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                H6.V();
                throw null;
            }
            int iIntValue2 = ((Number) arrayList3.get(i4)).intValue();
            IconLabelView iconLabelView = (IconLabelView) arrayList.get(i4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            if (iIntValue2 == 1) {
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(this.c / 2);
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            } else if (iIntValue2 != 5) {
                layoutParams.setMarginStart(this.c / 2);
                layoutParams.setMarginEnd(this.c / 2);
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.setMarginStart(this.c / 2);
                layoutParams.setMarginEnd(0);
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            }
            if (iIntValue2 < 4) {
                linearLayout.addView(iconLabelView, layoutParams);
            } else {
                linearLayout2.addView(iconLabelView, layoutParams);
            }
            i4 = i5;
        }
        if (linearLayout.getChildCount() != 0) {
            addView(linearLayout);
        }
        if (linearLayout.getChildCount() != 0 && linearLayout2.getChildCount() != 0) {
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
            view.setMinimumWidth(this.c);
            addView(view);
        }
        if (linearLayout2.getChildCount() != 0) {
            addView(linearLayout2);
        }
    }

    public final void b(List list, ArrayList arrayList) {
        setGravity(16);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            View view = (IconLabelView) arrayList.get(i);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(i == 0 ? 0 : this.c / 2);
            layoutParams.setMarginEnd(i == H6.R(list) ? 0 : this.c / 2);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            addView(view, layoutParams);
            i = i2;
        }
    }

    public final void c(List list, ArrayList arrayList) {
        setGravity(17);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            View view = (IconLabelView) arrayList.get(i);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginStart(i == 0 ? 0 : this.c / 2);
            layoutParams.setMarginEnd(i == H6.R(list) ? 0 : this.c / 2);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            addView(view, layoutParams);
            i = i2;
        }
    }

    public final void setMaxNum(int i) {
        this.b = i;
    }
}
