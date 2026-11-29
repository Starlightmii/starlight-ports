package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.k0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.EdgeToEdgeUtils;
import com.google.android.material.internal.ViewUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u<S> extends androidx.fragment.app.q {
    public int A0;
    public int B0;
    public CharSequence C0;
    public int D0;
    public CharSequence E0;
    public TextView F0;
    public CheckableImageButton G0;
    public i6.h H0;
    public Button I0;
    public boolean J0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final LinkedHashSet f5542o0 = new LinkedHashSet();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinkedHashSet f5543p0 = new LinkedHashSet();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final LinkedHashSet f5544q0 = new LinkedHashSet();
    public final LinkedHashSet r0 = new LinkedHashSet();
    public int s0;
    public DateSelector t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public b0 f5545u0;
    public CalendarConstraints v0;
    public MaterialCalendar w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f5546x0;
    public CharSequence y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f5547z0;

    public static int e0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        Month month = new Month(g0.e());
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding);
        int i9 = month.d;
        return ((i9 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i9) + (dimensionPixelOffset * 2);
    }

    public static boolean f0(int i9, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e9.a.V(context, R$attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i9});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i9 = 0;
        int i10 = 1;
        View viewInflate = layoutInflater.inflate(this.f5547z0 ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f5547z0) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -2));
        } else {
            viewInflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.F0 = textView;
        WeakHashMap weakHashMap = t0.f1408a;
        androidx.core.view.h0.f(textView, 1);
        this.G0 = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        CharSequence charSequence = this.y0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f5546x0);
        }
        this.G0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.G0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, hg.c.s(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], hg.c.s(context, R$drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.G0.setChecked(this.A0 != 0);
        t0.j(this.G0, null);
        i0(this.G0);
        this.G0.setOnClickListener(new r(2, this));
        this.I0 = (Button) viewInflate.findViewById(R$id.confirm_button);
        if (d0().g()) {
            this.I0.setEnabled(true);
        } else {
            this.I0.setEnabled(false);
        }
        this.I0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence2 = this.C0;
        if (charSequence2 != null) {
            this.I0.setText(charSequence2);
        } else {
            int i11 = this.B0;
            if (i11 != 0) {
                this.I0.setText(i11);
            }
        }
        this.I0.setOnClickListener(new r(i9, this));
        Button button = (Button) viewInflate.findViewById(R$id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.E0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i12 = this.D0;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        button.setOnClickListener(new r(i10, this));
        return viewInflate;
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void J(Bundle bundle) {
        super.J(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.s0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.t0);
        CalendarConstraints calendarConstraints = this.v0;
        b bVar = new b();
        int i9 = b.c;
        int i10 = b.c;
        new DateValidatorPointForward(Long.MIN_VALUE);
        long j2 = calendarConstraints.f5469a.f5491f;
        long j3 = calendarConstraints.f5470b.f5491f;
        bVar.f5499a = Long.valueOf(calendarConstraints.d.f5491f);
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.c;
        bVar.f5500b = dateValidator;
        Month month = this.w0.f5479c0;
        if (month != null) {
            bVar.f5499a = Long.valueOf(month.f5491f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month monthL = Month.l(j2);
        Month monthL2 = Month.l(j3);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l4 = bVar.f5499a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(monthL, monthL2, dateValidator2, l4 == null ? null : Month.l(l4.longValue())));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f5546x0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.y0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.B0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.C0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.D0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.E0);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void K() {
        super.K();
        Dialog dialog = this.f1731j0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f5547z0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.H0);
            if (!this.J0) {
                View viewFindViewById = V().findViewById(R$id.fullscreen_header);
                EdgeToEdgeUtils.applyEdgeToEdge(window, true, ViewUtils.getBackgroundColor(viewFindViewById), null);
                s sVar = new s(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop(), 0);
                WeakHashMap weakHashMap = t0.f1408a;
                k0.u(viewFindViewById, sVar);
                this.J0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = n().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.H0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.f1731j0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new w5.a(dialog2, rect));
        }
        g0();
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void L() {
        this.f5545u0.Y.clear();
        super.L();
    }

    @Override // androidx.fragment.app.q
    public final Dialog b0() {
        Context contextU = U();
        Context contextU2 = U();
        int iC = this.s0;
        if (iC == 0) {
            iC = d0().c(contextU2);
        }
        Dialog dialog = new Dialog(contextU, iC);
        Context context = dialog.getContext();
        this.f5547z0 = f0(R.attr.windowFullscreen, context);
        int iV = e9.a.V(context, R$attr.colorSurface, u.class.getCanonicalName());
        i6.h hVar = new i6.h(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        this.H0 = hVar;
        hVar.j(context);
        this.H0.m(ColorStateList.valueOf(iV));
        i6.h hVar2 = this.H0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = t0.f1408a;
        hVar2.l(k0.i(decorView));
        return dialog;
    }

    public final DateSelector d0() {
        if (this.t0 == null) {
            this.t0 = (DateSelector) this.f1758f.getParcelable("DATE_SELECTOR_KEY");
        }
        return this.t0;
    }

    public final void g0() {
        b0 vVar;
        Context contextU = U();
        int iC = this.s0;
        if (iC == 0) {
            iC = d0().c(contextU);
        }
        DateSelector dateSelectorD0 = d0();
        CalendarConstraints calendarConstraints = this.v0;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iC);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelectorD0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.d);
        materialCalendar.Y(bundle);
        this.w0 = materialCalendar;
        if (this.G0.isChecked()) {
            DateSelector dateSelectorD1 = d0();
            CalendarConstraints calendarConstraints2 = this.v0;
            vVar = new v();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iC);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelectorD1);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            vVar.Y(bundle2);
        } else {
            vVar = this.w0;
        }
        this.f5545u0 = vVar;
        h0();
        androidx.fragment.app.k0 k0VarJ = j();
        k0VarJ.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(k0VarJ);
        aVar.g(R$id.mtrl_calendar_frame, this.f5545u0);
        if (aVar.f1638g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar.f1639h = false;
        aVar.f1648q.v(aVar, false);
        this.f5545u0.a0(new t(0, this));
    }

    public final void h0() {
        String strB = d0().b(k());
        this.F0.setContentDescription(String.format(o(R$string.mtrl_picker_announce_current_selection), strB));
        this.F0.setText(strB);
    }

    public final void i0(CheckableImageButton checkableImageButton) {
        this.G0.setContentDescription(this.G0.isChecked() ? checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f5544q0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.r0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.L;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle == null) {
            bundle = this.f1758f;
        }
        this.s0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.t0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.v0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f5546x0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.y0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.A0 = bundle.getInt("INPUT_MODE_KEY");
        this.B0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.C0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.D0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.E0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
    }
}
