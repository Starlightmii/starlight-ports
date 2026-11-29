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
import androidx.fragment.app.p0;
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
import i0.o0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w<S> extends androidx.fragment.app.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4487a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f4488b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4489c = new LinkedHashSet();
    public final LinkedHashSet d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DateSelector f4491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0 f4492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CalendarConstraints f4493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f4494i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f4499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f4501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f4502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CheckableImageButton f4503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public w6.h f4504t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Button f4505u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4506v;

    public static int l(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        Month month = new Month(i0.e());
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding);
        int i7 = month.d;
        return a0.c.h(i7, 1, dimensionPixelOffset2, (dimensionPixelSize * i7) + (dimensionPixelOffset * 2));
    }

    public static boolean m(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(x1.b0.A(R$attr.materialCalendarStyle, context, s.class.getCanonicalName()), new int[]{i7});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public final DateSelector k() {
        if (this.f4491f == null) {
            this.f4491f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f4491f;
    }

    public final void n() {
        d0 xVar;
        Context contextRequireContext = requireContext();
        int iC = this.f4490e;
        if (iC == 0) {
            iC = k().c(contextRequireContext);
        }
        DateSelector dateSelectorK = k();
        CalendarConstraints calendarConstraints = this.f4493h;
        s sVar = new s();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iC);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelectorK);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.d);
        sVar.setArguments(bundle);
        this.f4494i = sVar;
        if (this.f4503s.isChecked()) {
            DateSelector dateSelectorK2 = k();
            CalendarConstraints calendarConstraints2 = this.f4493h;
            xVar = new x();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iC);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelectorK2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            xVar.setArguments(bundle2);
        } else {
            xVar = this.f4494i;
        }
        this.f4492g = xVar;
        o();
        p0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        int i7 = R$id.mtrl_calendar_frame;
        d0 d0Var = this.f4492g;
        if (i7 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        aVar.c(i7, d0Var, null, 2);
        if (aVar.f1643g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar.f1644h = false;
        aVar.f1478q.y(aVar, false);
        this.f4492g.j(new v(this, 0));
    }

    public final void o() {
        String strB = k().b(getContext());
        this.f4502r.setContentDescription(String.format(getString(R$string.mtrl_picker_announce_current_selection), strB));
        this.f4502r.setText(strB);
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f4489c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4490e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f4491f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f4493h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.j = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f4495k = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f4497m = bundle.getInt("INPUT_MODE_KEY");
        this.f4498n = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4499o = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f4500p = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4501q = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
    }

    @Override // androidx.fragment.app.q
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int iC = this.f4490e;
        if (iC == 0) {
            iC = k().c(contextRequireContext2);
        }
        Dialog dialog = new Dialog(contextRequireContext, iC);
        Context context = dialog.getContext();
        this.f4496l = m(context, R.attr.windowFullscreen);
        int iA = x1.b0.A(R$attr.colorSurface, context, w.class.getCanonicalName());
        w6.h hVar = new w6.h(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        this.f4504t = hVar;
        hVar.j(context);
        this.f4504t.l(ColorStateList.valueOf(iA));
        w6.h hVar2 = this.f4504t;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = o0.f6329a;
        hVar2.k(i0.f0.i(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f4496l ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f4496l) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(l(context), -2));
        } else {
            viewInflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(l(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.f4502r = textView;
        WeakHashMap weakHashMap = o0.f6329a;
        textView.setAccessibilityLiveRegion(1);
        this.f4503s = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        CharSequence charSequence = this.f4495k;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.j);
        }
        this.f4503s.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f4503s;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, pa.e.n(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], pa.e.n(context, R$drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f4503s.setChecked(this.f4497m != 0);
        o0.j(this.f4503s, null);
        p(this.f4503s);
        this.f4503s.setOnClickListener(new t(this, 2));
        this.f4505u = (Button) viewInflate.findViewById(R$id.confirm_button);
        if (k().g()) {
            this.f4505u.setEnabled(true);
        } else {
            this.f4505u.setEnabled(false);
        }
        this.f4505u.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence2 = this.f4499o;
        if (charSequence2 != null) {
            this.f4505u.setText(charSequence2);
        } else {
            int i7 = this.f4498n;
            if (i7 != 0) {
                this.f4505u.setText(i7);
            }
        }
        this.f4505u.setOnClickListener(new t(this, 0));
        Button button = (Button) viewInflate.findViewById(R$id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.f4501q;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i10 = this.f4500p;
            if (i10 != 0) {
                button.setText(i10);
            }
        }
        button.setOnClickListener(new t(this, 1));
        return viewInflate;
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f4490e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f4491f);
        CalendarConstraints calendarConstraints = this.f4493h;
        b bVar = new b();
        int i7 = b.f4420c;
        int i10 = b.f4420c;
        bVar.f4422b = new DateValidatorPointForward(Long.MIN_VALUE);
        long j = calendarConstraints.f4395a.f4411f;
        long j3 = calendarConstraints.f4396b.f4411f;
        bVar.f4421a = Long.valueOf(calendarConstraints.d.f4411f);
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.f4397c;
        bVar.f4422b = dateValidator;
        Month month = this.f4494i.f4474e;
        if (month != null) {
            bVar.f4421a = Long.valueOf(month.f4411f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month monthL = Month.l(j);
        Month monthL2 = Month.l(j3);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l2 = bVar.f4421a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(monthL, monthL2, dateValidator2, l2 == null ? null : Month.l(l2.longValue())));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.j);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f4495k);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f4498n);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f4499o);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f4500p);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f4501q);
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f4496l) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f4504t);
            if (!this.f4506v) {
                View viewFindViewById = requireView().findViewById(R$id.fullscreen_header);
                EdgeToEdgeUtils.applyEdgeToEdge(window, true, ViewUtils.getBackgroundColor(viewFindViewById), null);
                int paddingTop = viewFindViewById.getPaddingTop();
                int i7 = viewFindViewById.getLayoutParams().height;
                u uVar = new u();
                uVar.f4482a = i7;
                uVar.f4484c = viewFindViewById;
                uVar.f4483b = paddingTop;
                WeakHashMap weakHashMap = o0.f6329a;
                i0.f0.u(viewFindViewById, uVar);
                this.f4506v = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f4504t, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new k6.a(requireDialog(), rect));
        }
        n();
    }

    @Override // androidx.fragment.app.q, androidx.fragment.app.Fragment
    public final void onStop() {
        this.f4492g.f4435a.clear();
        super.onStop();
    }

    public final void p(CheckableImageButton checkableImageButton) {
        this.f4503s.setContentDescription(this.f4503s.isChecked() ? checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
    }
}
