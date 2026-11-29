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

/* JADX INFO: loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<androidx.core.util.c> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new w(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f5494b = null;
    public Long c = null;
    public Long d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f5495e = null;

    public static void a(RangeDateSelector rangeDateSelector, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, t tVar) {
        Long l4 = rangeDateSelector.d;
        if (l4 == null || rangeDateSelector.f5495e == null) {
            if (textInputLayout.getError() != null && rangeDateSelector.f5493a.contentEquals(textInputLayout.getError())) {
                textInputLayout.setError(null);
            }
            if (textInputLayout2.getError() != null && " ".contentEquals(textInputLayout2.getError())) {
                textInputLayout2.setError(null);
            }
            tVar.a();
            return;
        }
        if (l4.longValue() > rangeDateSelector.f5495e.longValue()) {
            textInputLayout.setError(rangeDateSelector.f5493a);
            textInputLayout2.setError(" ");
            tVar.a();
        } else {
            Long l10 = rangeDateSelector.d;
            rangeDateSelector.f5494b = l10;
            Long l11 = rangeDateSelector.f5495e;
            rangeDateSelector.c = l11;
            tVar.b(new androidx.core.util.c(l10, l11));
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final String b(Context context) {
        androidx.core.util.c cVar;
        Resources resources = context.getResources();
        Long l4 = this.f5494b;
        if (l4 == null && this.c == null) {
            return resources.getString(R$string.mtrl_picker_range_header_unselected);
        }
        Long l10 = this.c;
        if (l10 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_start_selected, kotlin.reflect.w.p(l4.longValue()));
        }
        if (l4 == null) {
            return resources.getString(R$string.mtrl_picker_range_header_only_end_selected, kotlin.reflect.w.p(l10.longValue()));
        }
        Calendar calendarE = g0.e();
        Calendar calendarF = g0.f(null);
        calendarF.setTimeInMillis(l4.longValue());
        Calendar calendarF2 = g0.f(null);
        calendarF2.setTimeInMillis(l10.longValue());
        if (calendarF.get(1) == calendarF2.get(1)) {
            cVar = calendarF.get(1) == calendarE.get(1) ? new androidx.core.util.c(kotlin.reflect.w.r(l4.longValue(), Locale.getDefault()), kotlin.reflect.w.r(l10.longValue(), Locale.getDefault())) : new androidx.core.util.c(kotlin.reflect.w.r(l4.longValue(), Locale.getDefault()), kotlin.reflect.w.w(l10.longValue(), Locale.getDefault()));
        } else {
            cVar = new androidx.core.util.c(kotlin.reflect.w.w(l4.longValue(), Locale.getDefault()), kotlin.reflect.w.w(l10.longValue(), Locale.getDefault()));
        }
        return resources.getString(R$string.mtrl_picker_range_header_selected, cVar.f1374a, cVar.f1375b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final int c(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return e9.a.V(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R$dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R$attr.materialCalendarTheme : R$attr.materialCalendarFullscreenTheme, u.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList d() {
        if (this.f5494b == null || this.c == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new androidx.core.util.c(this.f5494b, this.c));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final View f(LayoutInflater layoutInflater, ViewGroup viewGroup, CalendarConstraints calendarConstraints, t tVar) {
        View viewInflate = layoutInflater.inflate(R$layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R$id.mtrl_picker_text_input_range_end);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f5493a = viewInflate.getResources().getString(R$string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatC = g0.c();
        Long l4 = this.f5494b;
        if (l4 != null) {
            editText.setText(simpleDateFormatC.format(l4));
            this.d = this.f5494b;
        }
        Long l10 = this.c;
        if (l10 != null) {
            editText2.setText(simpleDateFormatC.format(l10));
            this.f5495e = this.c;
        }
        String strD = g0.d(viewInflate.getResources(), simpleDateFormatC);
        textInputLayout.setPlaceholderText(strD);
        textInputLayout2.setPlaceholderText(strD);
        editText.addTextChangedListener(new c0(this, strD, simpleDateFormatC, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, tVar, 0));
        editText2.addTextChangedListener(new c0(this, strD, simpleDateFormatC, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, tVar, 1));
        ViewUtils.requestFocusAndShowKeyboard(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final boolean g() {
        Long l4 = this.f5494b;
        return (l4 == null || this.c == null || l4.longValue() > this.c.longValue()) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        Long l4 = this.f5494b;
        if (l4 != null) {
            arrayList.add(l4);
        }
        Long l10 = this.c;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final Object i() {
        return new androidx.core.util.c(this.f5494b, this.c);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public final void j(long j2) {
        Long l4 = this.f5494b;
        if (l4 == null) {
            this.f5494b = Long.valueOf(j2);
        } else if (this.c == null && l4.longValue() <= j2) {
            this.c = Long.valueOf(j2);
        } else {
            this.c = null;
            this.f5494b = Long.valueOf(j2);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeValue(this.f5494b);
        parcel.writeValue(this.c);
    }
}
