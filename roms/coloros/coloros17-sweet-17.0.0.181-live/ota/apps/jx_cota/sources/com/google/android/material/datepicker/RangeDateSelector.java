package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<h0.b> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new y(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f4415c;
    public Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f4416e;

    public static void a(RangeDateSelector rangeDateSelector, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, v vVar) {
        Long l2 = rangeDateSelector.d;
        if (l2 == null || rangeDateSelector.f4416e == null) {
            if (textInputLayout.getError() != null && rangeDateSelector.f4413a.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError(null);
            }
            if (textInputLayout2.getError() != null && StringUtils.SPACE.contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError(null);
            }
            vVar.a();
            return;
        }
        if (l2.longValue() > rangeDateSelector.f4416e.longValue()) {
            textInputLayout.setError(rangeDateSelector.f4413a);
            textInputLayout2.setError(StringUtils.SPACE);
            vVar.a();
        } else {
            Long l4 = rangeDateSelector.d;
            rangeDateSelector.f4414b = l4;
            Long l10 = rangeDateSelector.f4416e;
            rangeDateSelector.f4415c = l10;
            vVar.b(new h0.b(l4, l10));
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String b(Context context) {
        h0.b bVar;
        Resources resources = context.getResources();
        Long l2 = this.f4414b;
        if (l2 == null && this.f4415c == null) {
            return resources.getString(R$string.mtrl_picker_range_header_unselected);
        }
        Long l4 = this.f4415c;
        if (l4 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_start_selected, com.bumptech.glide.c.f(l2.longValue()));
        }
        if (l2 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_end_selected, com.bumptech.glide.c.f(l4.longValue()));
        }
        Calendar calendarE = i0.e();
        Calendar calendarF = i0.f(null);
        calendarF.setTimeInMillis(l2.longValue());
        Calendar calendarF2 = i0.f(null);
        calendarF2.setTimeInMillis(l4.longValue());
        if (calendarF.get(1) == calendarF2.get(1)) {
            bVar = calendarF.get(1) == calendarE.get(1) ? new h0.b(com.bumptech.glide.c.g(l2.longValue(), Locale.getDefault()), com.bumptech.glide.c.g(l4.longValue(), Locale.getDefault())) : new h0.b(com.bumptech.glide.c.g(l2.longValue(), Locale.getDefault()), com.bumptech.glide.c.j(l4.longValue(), Locale.getDefault()));
        } else {
            bVar = new h0.b(com.bumptech.glide.c.j(l2.longValue(), Locale.getDefault()), com.bumptech.glide.c.j(l4.longValue(), Locale.getDefault()));
        }
        return resources.getString(R$string.mtrl_picker_range_header_selected, bVar.f6115a, bVar.f6116b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int c(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return x1.b0.A(Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R$dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R$attr.materialCalendarTheme : R$attr.materialCalendarFullscreenTheme, context, w.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList d() {
        if (this.f4414b == null || this.f4415c == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h0.b(this.f4414b, this.f4415c));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final View f(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, v vVar) {
        View viewInflate = layoutInflater.inflate(R$layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f4413a = viewInflate.getResources().getString(R$string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatC = i0.c();
        Long l2 = this.f4414b;
        if (l2 != null) {
            editText.setText(simpleDateFormatC.format(l2));
            this.d = this.f4414b;
        }
        Long l4 = this.f4415c;
        if (l4 != null) {
            editText2.setText(simpleDateFormatC.format(l4));
            this.f4416e = this.f4415c;
        }
        String strD = i0.d(viewInflate.getResources(), simpleDateFormatC);
        textInputLayout.setPlaceholderText(strD);
        textInputLayout2.setPlaceholderText(strD);
        editText.addTextChangedListener(new e0(this, strD, simpleDateFormatC, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, vVar, 0));
        editText2.addTextChangedListener(new e0(this, strD, simpleDateFormatC, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, vVar, 1));
        ViewUtils.requestFocusAndShowKeyboard(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean g() {
        Long l2 = this.f4414b;
        return (l2 == null || this.f4415c == null || l2.longValue() > this.f4415c.longValue()) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        Long l2 = this.f4414b;
        if (l2 != null) {
            arrayList.add(l2);
        }
        Long l4 = this.f4415c;
        if (l4 != null) {
            arrayList.add(l4);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object i() {
        return new h0.b(this.f4414b, this.f4415c);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void j(long j) {
        Long l2 = this.f4414b;
        if (l2 == null) {
            this.f4414b = Long.valueOf(j);
        } else if (this.f4415c == null && l2.longValue() <= j) {
            this.f4415c = Long.valueOf(j);
        } else {
            this.f4415c = null;
            this.f4414b = Long.valueOf(j);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeValue(this.f4414b);
        parcel.writeValue(this.f4415c);
    }
}
