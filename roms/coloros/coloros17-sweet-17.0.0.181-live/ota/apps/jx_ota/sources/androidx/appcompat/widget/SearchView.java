package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.customview.view.AbsSavedState;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements g.b {
    public static final /* synthetic */ int U = 0;
    public final CharSequence A;
    public View.OnFocusChangeListener B;
    public View.OnClickListener C;
    public boolean D;
    public boolean E;
    public c0.a F;
    public boolean G;
    public CharSequence H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public CharSequence M;
    public boolean N;
    public int O;
    public SearchableInfo P;
    public Bundle Q;
    public final r2 R;
    public final r2 S;
    public final WeakHashMap T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAutoComplete f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f643b;
    public final View c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d3 f649j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f650p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f652s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f653t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f654u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Drawable f655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f656w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Intent f657y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Intent f658z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b3();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f659a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f659a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f659a + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(Boolean.valueOf(this.f659a));
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final c3 f663h;

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i9 = configuration.screenWidthDp;
            int i10 = configuration.screenHeightDp;
            if (i9 >= 960 && i10 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i9 < 600) {
                return (i9 < 640 || i10 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f660e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f662g) {
                c3 c3Var = this.f663h;
                removeCallbacks(c3Var);
                post(c3Var);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z10, int i9, Rect rect) {
            super.onFocusChanged(z10, i9, rect);
            SearchView searchView = this.f661f;
            searchView.m(searchView.E);
            searchView.post(searchView.R);
            SearchAutoComplete searchAutoComplete = searchView.f642a;
            if (searchAutoComplete.hasFocus()) {
                x2.a(searchAutoComplete);
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i9, KeyEvent keyEvent) {
            if (i9 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f661f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i9, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f661f.hasFocus() && getVisibility() == 0) {
                this.f662g = true;
                Context context = getContext();
                int i9 = SearchView.U;
                if (context.getResources().getConfiguration().orientation == 2) {
                    x2.b(this, 1);
                    if (enoughToFilter()) {
                        showDropDown();
                    }
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            c3 c3Var = this.f663h;
            if (!z10) {
                this.f662g = false;
                removeCallbacks(c3Var);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f662g = true;
                    return;
                }
                this.f662g = false;
                removeCallbacks(c3Var);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f661f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i9) {
            super.setThreshold(i9);
            this.f660e = i9;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i9) {
            super(context, attributeSet, i9);
            this.f663h = new c3(this);
            this.f660e = getThreshold();
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f642a;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public final Intent a(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.M);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.Q;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.P.getSearchActivity());
        return intent;
    }

    public final Intent b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.Q;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void c() {
        SearchAutoComplete searchAutoComplete = this.f642a;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.D) {
            clearFocus();
            m(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.J = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f642a;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.J = false;
    }

    public final void d(int i9) {
        int position;
        String strH;
        Cursor cursor = this.F.c;
        if (cursor != null && cursor.moveToPosition(i9)) {
            Intent intentA = null;
            try {
                int i10 = f3.D;
                String strH2 = f3.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.P.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = f3.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.P.getSuggestIntentData();
                }
                if (strH3 != null && (strH = f3.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentA = a(strH2, strH3 == null ? null : Uri.parse(strH3), f3.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), f3.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e3) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e3);
            }
            if (intentA != null) {
                try {
                    getContext().startActivity(intentA);
                } catch (RuntimeException e10) {
                    Log.e("SearchView", "Failed launch activity: " + intentA, e10);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f642a;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void e(int i9) {
        Editable text = this.f642a.getText();
        Cursor cursor = this.F.c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i9)) {
            setQuery(text);
            return;
        }
        String strC = this.F.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void f(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void g() {
        SearchAutoComplete searchAutoComplete = this.f642a;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.P != null) {
            getContext().startActivity(a("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public int getImeOptions() {
        return this.f642a.getImeOptions();
    }

    public int getInputType() {
        return this.f642a.getInputType();
    }

    public int getMaxWidth() {
        return this.K;
    }

    public CharSequence getQuery() {
        return this.f642a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.H;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.P;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.A : getContext().getText(this.P.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.x;
    }

    public int getSuggestionRowLayout() {
        return this.f656w;
    }

    public c0.a getSuggestionsAdapter() {
        return this.F;
    }

    public final void h() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f642a.getText());
        int i9 = (!zIsEmpty || (this.D && !this.N)) ? 0 : 8;
        ImageView imageView = this.f646g;
        imageView.setVisibility(i9);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void i() {
        int[] iArr = this.f642a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.D;
        SearchAutoComplete searchAutoComplete = this.f642a;
        CharSequence charSequence2 = charSequence;
        if (z10 && (drawable = this.f655v) != null) {
            charSequence2 = charSequence;
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            charSequence2 = spannableStringBuilder;
        }
        charSequence2 = charSequence;
        searchAutoComplete.setHint(charSequence2);
    }

    public final void k() {
        this.d.setVisibility(((this.G || this.L) && !this.E && (this.f645f.getVisibility() == 0 || this.f647h.getVisibility() == 0)) ? 0 : 8);
    }

    public final void l(boolean z10) {
        boolean z11 = this.G;
        this.f645f.setVisibility((!z11 || !(z11 || this.L) || this.E || !hasFocus() || (!z10 && this.L)) ? 8 : 0);
    }

    public final void m(boolean z10) {
        this.E = z10;
        int i9 = 8;
        int i10 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f642a.getText());
        this.f644e.setVisibility(i10);
        l(!zIsEmpty);
        this.f643b.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f654u;
        imageView.setVisibility((imageView.getDrawable() == null || this.D) ? 8 : 0);
        h();
        if (this.L && !this.E && zIsEmpty) {
            this.f645f.setVisibility(8);
            i9 = 0;
        }
        this.f647h.setVisibility(i9);
        k();
    }

    @Override // g.b
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.f642a;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.M = "";
        clearFocus();
        m(true);
        searchAutoComplete.setImeOptions(this.O);
        this.N = false;
    }

    @Override // g.b
    public final void onActionViewExpanded() {
        if (this.N) {
            return;
        }
        this.N = true;
        SearchAutoComplete searchAutoComplete = this.f642a;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.O = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.R);
        post(this.S);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (z10) {
            int[] iArr = this.f652s;
            SearchAutoComplete searchAutoComplete = this.f642a;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f653t;
            getLocationInWindow(iArr2);
            int i13 = iArr[1] - iArr2[1];
            int i14 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i14;
            int height = searchAutoComplete.getHeight() + i13;
            Rect rect = this.f650p;
            rect.set(i14, i13, width, height);
            int i15 = rect.left;
            int i16 = rect.right;
            int i17 = i12 - i10;
            Rect rect2 = this.f651r;
            rect2.set(i15, 0, i16, i17);
            d3 d3Var = this.f649j;
            if (d3Var == null) {
                d3 d3Var2 = new d3(rect2, rect, searchAutoComplete);
                this.f649j = d3Var2;
                setTouchDelegate(d3Var2);
            } else {
                d3Var.f745b.set(rect2);
                Rect rect3 = d3Var.d;
                rect3.set(rect2);
                int i18 = -d3Var.f746e;
                rect3.inset(i18, i18);
                d3Var.c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        if (this.E) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode == Integer.MIN_VALUE) {
            int i12 = this.K;
            size = i12 > 0 ? Math.min(i12, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.K;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i11 = this.K) > 0) {
            size = Math.min(i11, size);
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m(savedState.f659a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f659a = this.E;
        return savedState;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.R);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i9, Rect rect) {
        if (this.J || !isFocusable()) {
            return false;
        }
        if (this.E) {
            return super.requestFocus(i9, rect);
        }
        boolean zRequestFocus = this.f642a.requestFocus(i9, rect);
        if (zRequestFocus) {
            m(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.Q = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            c();
            return;
        }
        m(false);
        SearchAutoComplete searchAutoComplete = this.f642a;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.C;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.D == z10) {
            return;
        }
        this.D = z10;
        m(z10);
        j();
    }

    public void setImeOptions(int i9) {
        this.f642a.setImeOptions(i9);
    }

    public void setInputType(int i9) {
        this.f642a.setInputType(i9);
    }

    public void setMaxWidth(int i9) {
        this.K = i9;
        requestLayout();
    }

    public void setOnCloseListener(y2 y2Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.B = onFocusChangeListener;
    }

    public void setOnQueryTextListener(z2 z2Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.C = onClickListener;
    }

    public void setOnSuggestionListener(a3 a3Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.H = charSequence;
        j();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.I = z10;
        c0.a aVar = this.F;
        if (aVar instanceof f3) {
            ((f3) aVar).f762v = z10 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.P = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f642a;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.P.getImeOptions());
            int inputType = this.P.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.P.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            c0.a aVar = this.F;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.P.getSuggestAuthority() != null) {
                f3 f3Var = new f3(getContext(), this, this.P, this.T);
                this.F = f3Var;
                searchAutoComplete.setAdapter(f3Var);
                ((f3) this.F).f762v = this.I ? 2 : 1;
            }
            j();
        }
        SearchableInfo searchableInfo2 = this.P;
        boolean z10 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.P.getVoiceSearchLaunchWebSearch()) {
                intent = this.f657y;
            } else if (this.P.getVoiceSearchLaunchRecognizer()) {
                intent = this.f658z;
            }
            if (intent != null) {
                z10 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.L = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        m(this.E);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.G = z10;
        m(this.E);
    }

    public void setSuggestionsAdapter(c0.a aVar) {
        this.F = aVar;
        this.f642a.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f650p = new Rect();
        this.f651r = new Rect();
        this.f652s = new int[2];
        this.f653t = new int[2];
        this.R = new r2(this, 0);
        int i10 = 1;
        this.S = new r2(this, i10);
        this.T = new WeakHashMap();
        u2 u2Var = new u2(this);
        v2 v2Var = new v2(this);
        w2 w2Var = new w2(this);
        q0 q0Var = new q0(this, i10);
        w1 w1Var = new w1(this, i10);
        q2 q2Var = new q2(this);
        int[] iArr = R$styleable.SearchView;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context, iArr, attributeSet, n3VarF.f820b, i9, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i11 = R$styleable.SearchView_layout;
        int i12 = R$layout.abc_search_view;
        TypedArray typedArray = n3VarF.f820b;
        layoutInflaterFrom.inflate(typedArray.getResourceId(i11, i12), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f642a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f643b = findViewById(R$id.search_edit_frame);
        View viewFindViewById = findViewById(R$id.search_plate);
        this.c = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.submit_area);
        this.d = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R$id.search_button);
        this.f644e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.search_go_btn);
        this.f645f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R$id.search_close_btn);
        this.f646g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R$id.search_voice_btn);
        this.f647h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R$id.search_mag_icon);
        this.f654u = imageView5;
        androidx.core.view.e0.q(viewFindViewById, n3VarF.b(R$styleable.SearchView_queryBackground));
        androidx.core.view.e0.q(viewFindViewById2, n3VarF.b(R$styleable.SearchView_submitBackground));
        int i13 = R$styleable.SearchView_searchIcon;
        imageView.setImageDrawable(n3VarF.b(i13));
        imageView2.setImageDrawable(n3VarF.b(R$styleable.SearchView_goIcon));
        imageView3.setImageDrawable(n3VarF.b(R$styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(n3VarF.b(R$styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(n3VarF.b(i13));
        this.f655v = n3VarF.b(R$styleable.SearchView_searchHintIcon);
        z3.a(imageView, getResources().getString(R$string.abc_searchview_description_search));
        this.f656w = typedArray.getResourceId(R$styleable.SearchView_suggestionRowLayout, R$layout.abc_search_dropdown_item_icons_2line);
        this.x = typedArray.getResourceId(R$styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(u2Var);
        imageView3.setOnClickListener(u2Var);
        imageView2.setOnClickListener(u2Var);
        imageView4.setOnClickListener(u2Var);
        searchAutoComplete.setOnClickListener(u2Var);
        searchAutoComplete.addTextChangedListener(q2Var);
        searchAutoComplete.setOnEditorActionListener(w2Var);
        searchAutoComplete.setOnItemClickListener(q0Var);
        searchAutoComplete.setOnItemSelectedListener(w1Var);
        searchAutoComplete.setOnKeyListener(v2Var);
        searchAutoComplete.setOnFocusChangeListener(new s2(this));
        setIconifiedByDefault(typedArray.getBoolean(R$styleable.SearchView_iconifiedByDefault, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.A = typedArray.getText(R$styleable.SearchView_defaultQueryHint);
        this.H = typedArray.getText(R$styleable.SearchView_queryHint);
        int i14 = typedArray.getInt(R$styleable.SearchView_android_imeOptions, -1);
        if (i14 != -1) {
            setImeOptions(i14);
        }
        int i15 = typedArray.getInt(R$styleable.SearchView_android_inputType, -1);
        if (i15 != -1) {
            setInputType(i15);
        }
        setFocusable(typedArray.getBoolean(R$styleable.SearchView_android_focusable, true));
        n3VarF.g();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f657y = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f658z = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f648i = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new t2(this));
        }
        m(this.D);
        j();
    }
}
