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
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements g.c {
    public static final /* synthetic */ int O = 0;
    public boolean A;
    public CharSequence B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public CharSequence G;
    public boolean H;
    public int I;
    public SearchableInfo J;
    public Bundle K;
    public final q2 L;
    public final q2 M;
    public final WeakHashMap N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAutoComplete f582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f584c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f589i;
    public c3 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f592m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f593n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f594o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Drawable f595p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f596q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Intent f598s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Intent f599t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CharSequence f600u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View.OnFocusChangeListener f601v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View.OnClickListener f602w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f603x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f604y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n0.b f605z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a3();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f606a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f606a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f606a + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeValue(Boolean.valueOf(this.f606a));
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f608f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f609g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final b3 f610h;

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i7 = configuration.screenWidthDp;
            int i10 = configuration.screenHeightDp;
            if (i7 >= 960 && i10 >= 720 && configuration.orientation == 2) {
                return CpioConstants.C_IRUSR;
            }
            if (i7 < 600) {
                return (i7 < 640 || i10 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f607e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f609g) {
                b3 b3Var = this.f610h;
                removeCallbacks(b3Var);
                post(b3Var);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z10, int i7, Rect rect) {
            super.onFocusChanged(z10, i7, rect);
            SearchView searchView = this.f608f;
            searchView.m(searchView.f604y);
            searchView.post(searchView.L);
            SearchAutoComplete searchAutoComplete = searchView.f582a;
            if (searchAutoComplete.hasFocus()) {
                w2.a(searchAutoComplete);
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i7, KeyEvent keyEvent) {
            if (i7 == 4) {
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
                        this.f608f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i7, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f608f.hasFocus() && getVisibility() == 0) {
                this.f609g = true;
                Context context = getContext();
                int i7 = SearchView.O;
                if (context.getResources().getConfiguration().orientation == 2) {
                    w2.b(this, 1);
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
            b3 b3Var = this.f610h;
            if (!z10) {
                this.f609g = false;
                removeCallbacks(b3Var);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f609g = true;
                    return;
                }
                this.f609g = false;
                removeCallbacks(b3Var);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f608f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i7) {
            super.setThreshold(i7);
            this.f607e = i7;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i7) {
            super(context, attributeSet, i7);
            this.f610h = new b3(this);
            this.f607e = getThreshold();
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
        SearchAutoComplete searchAutoComplete = this.f582a;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public final Intent a(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.G);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.K;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.J.getSearchActivity());
        return intent;
    }

    public final Intent b(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.K;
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
        SearchAutoComplete searchAutoComplete = this.f582a;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f603x) {
            clearFocus();
            m(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.D = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f582a;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.D = false;
    }

    public final void d(int i7) {
        int position;
        String strH;
        Cursor cursor = this.f605z.f7211c;
        if (cursor != null && cursor.moveToPosition(i7)) {
            Intent intentA = null;
            try {
                int i10 = e3.f719x;
                String strH2 = e3.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.J.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = e3.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.J.getSuggestIntentData();
                }
                if (strH3 != null && (strH = e3.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentA = a(strH2, strH3 == null ? null : Uri.parse(strH3), e3.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), e3.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e10) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            }
            if (intentA != null) {
                try {
                    getContext().startActivity(intentA);
                } catch (RuntimeException e11) {
                    Log.e("SearchView", "Failed launch activity: " + intentA, e11);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f582a;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void e(int i7) {
        Editable text = this.f582a.getText();
        Cursor cursor = this.f605z.f7211c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i7)) {
            setQuery(text);
            return;
        }
        String strC = this.f605z.c(cursor);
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
        SearchAutoComplete searchAutoComplete = this.f582a;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.J != null) {
            getContext().startActivity(a("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public int getImeOptions() {
        return this.f582a.getImeOptions();
    }

    public int getInputType() {
        return this.f582a.getInputType();
    }

    public int getMaxWidth() {
        return this.E;
    }

    public CharSequence getQuery() {
        return this.f582a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.B;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.J;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f600u : getContext().getText(this.J.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f597r;
    }

    public int getSuggestionRowLayout() {
        return this.f596q;
    }

    public n0.b getSuggestionsAdapter() {
        return this.f605z;
    }

    public final void h() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f582a.getText());
        int i7 = (!zIsEmpty || (this.f603x && !this.H)) ? 0 : 8;
        ImageView imageView = this.f587g;
        imageView.setVisibility(i7);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void i() {
        int[] iArr = this.f582a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f584c.getBackground();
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
        boolean z10 = this.f603x;
        SearchAutoComplete searchAutoComplete = this.f582a;
        CharSequence charSequence2 = charSequence;
        if (z10 && (drawable = this.f595p) != null) {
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
        this.d.setVisibility(((this.A || this.F) && !this.f604y && (this.f586f.getVisibility() == 0 || this.f588h.getVisibility() == 0)) ? 0 : 8);
    }

    public final void l(boolean z10) {
        boolean z11 = this.A;
        this.f586f.setVisibility((!z11 || !(z11 || this.F) || this.f604y || !hasFocus() || (!z10 && this.F)) ? 8 : 0);
    }

    public final void m(boolean z10) {
        this.f604y = z10;
        int i7 = 8;
        int i10 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f582a.getText());
        this.f585e.setVisibility(i10);
        l(!zIsEmpty);
        this.f583b.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f594o;
        imageView.setVisibility((imageView.getDrawable() == null || this.f603x) ? 8 : 0);
        h();
        if (this.F && !this.f604y && zIsEmpty) {
            this.f586f.setVisibility(8);
            i7 = 0;
        }
        this.f588h.setVisibility(i7);
        k();
    }

    @Override // g.c
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.f582a;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.G = "";
        clearFocus();
        m(true);
        searchAutoComplete.setImeOptions(this.I);
        this.H = false;
    }

    @Override // g.c
    public final void onActionViewExpanded() {
        if (this.H) {
            return;
        }
        this.H = true;
        SearchAutoComplete searchAutoComplete = this.f582a;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.I = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.L);
        post(this.M);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (z10) {
            int[] iArr = this.f592m;
            SearchAutoComplete searchAutoComplete = this.f582a;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f593n;
            getLocationInWindow(iArr2);
            int i13 = iArr[1] - iArr2[1];
            int i14 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i14;
            int height = searchAutoComplete.getHeight() + i13;
            Rect rect = this.f590k;
            rect.set(i14, i13, width, height);
            int i15 = rect.left;
            int i16 = rect.right;
            int i17 = i12 - i10;
            Rect rect2 = this.f591l;
            rect2.set(i15, 0, i16, i17);
            c3 c3Var = this.j;
            if (c3Var == null) {
                c3 c3Var2 = new c3(searchAutoComplete, rect2, rect);
                this.j = c3Var2;
                setTouchDelegate(c3Var2);
            } else {
                c3Var.f673b.set(rect2);
                Rect rect3 = c3Var.d;
                rect3.set(rect2);
                int i18 = -c3Var.f675e;
                rect3.inset(i18, i18);
                c3Var.f674c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i7, int i10) {
        int i11;
        if (this.f604y) {
            super.onMeasure(i7, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            int i12 = this.E;
            size = i12 > 0 ? Math.min(i12, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.E;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i11 = this.E) > 0) {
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
        m(savedState.f606a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f606a = this.f604y;
        return savedState;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i7, Rect rect) {
        if (this.D || !isFocusable()) {
            return false;
        }
        if (this.f604y) {
            return super.requestFocus(i7, rect);
        }
        boolean zRequestFocus = this.f582a.requestFocus(i7, rect);
        if (zRequestFocus) {
            m(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.K = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            c();
            return;
        }
        m(false);
        SearchAutoComplete searchAutoComplete = this.f582a;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f602w;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f603x == z10) {
            return;
        }
        this.f603x = z10;
        m(z10);
        j();
    }

    public void setImeOptions(int i7) {
        this.f582a.setImeOptions(i7);
    }

    public void setInputType(int i7) {
        this.f582a.setInputType(i7);
    }

    public void setMaxWidth(int i7) {
        this.E = i7;
        requestLayout();
    }

    public void setOnCloseListener(x2 x2Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f601v = onFocusChangeListener;
    }

    public void setOnQueryTextListener(y2 y2Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f602w = onClickListener;
    }

    public void setOnSuggestionListener(z2 z2Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.B = charSequence;
        j();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.C = z10;
        n0.b bVar = this.f605z;
        if (bVar instanceof e3) {
            ((e3) bVar).f727p = z10 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z10;
        this.J = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f582a;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.J.getImeOptions());
            int inputType = this.J.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.J.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            n0.b bVar = this.f605z;
            if (bVar != null) {
                bVar.b(null);
            }
            if (this.J.getSuggestAuthority() != null) {
                e3 e3Var = new e3(getContext(), this, this.J, this.N);
                this.f605z = e3Var;
                searchAutoComplete.setAdapter(e3Var);
                ((e3) this.f605z).f727p = this.C ? 2 : 1;
            }
            j();
        }
        SearchableInfo searchableInfo2 = this.J;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.J.getVoiceSearchLaunchWebSearch()) {
                intent = this.f598s;
            } else if (this.J.getVoiceSearchLaunchRecognizer()) {
                intent = this.f599t;
            }
            z10 = (intent == null || getContext().getPackageManager().resolveActivity(intent, IcTuple.NESTED_CLASS_FLAG) == null) ? false : true;
        }
        this.F = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        m(this.f604y);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.A = z10;
        m(this.f604y);
    }

    public void setSuggestionsAdapter(n0.b bVar) {
        this.f605z = bVar;
        this.f582a.setAdapter(bVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f590k = new Rect();
        this.f591l = new Rect();
        this.f592m = new int[2];
        this.f593n = new int[2];
        this.L = new q2(this, 0);
        int i10 = 1;
        this.M = new q2(this, i10);
        this.N = new WeakHashMap();
        t2 t2Var = new t2(this);
        u2 u2Var = new u2(this);
        v2 v2Var = new v2(this);
        q0 q0Var = new q0(i10, this);
        w1 w1Var = new w1(i10, this);
        p2 p2Var = new p2(this);
        int[] iArr = R$styleable.SearchView;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(this, context, iArr, attributeSet, l3VarF.f796b, i7, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i11 = R$styleable.SearchView_layout;
        int i12 = R$layout.abc_search_view;
        TypedArray typedArray = l3VarF.f796b;
        layoutInflaterFrom.inflate(typedArray.getResourceId(i11, i12), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f582a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f583b = findViewById(R$id.search_edit_frame);
        View viewFindViewById = findViewById(R$id.search_plate);
        this.f584c = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.submit_area);
        this.d = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R$id.search_button);
        this.f585e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.search_go_btn);
        this.f586f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R$id.search_close_btn);
        this.f587g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R$id.search_voice_btn);
        this.f588h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R$id.search_mag_icon);
        this.f594o = imageView5;
        viewFindViewById.setBackground(l3VarF.b(R$styleable.SearchView_queryBackground));
        viewFindViewById2.setBackground(l3VarF.b(R$styleable.SearchView_submitBackground));
        int i13 = R$styleable.SearchView_searchIcon;
        imageView.setImageDrawable(l3VarF.b(i13));
        imageView2.setImageDrawable(l3VarF.b(R$styleable.SearchView_goIcon));
        imageView3.setImageDrawable(l3VarF.b(R$styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(l3VarF.b(R$styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(l3VarF.b(i13));
        this.f595p = l3VarF.b(R$styleable.SearchView_searchHintIcon);
        x3.a(imageView, getResources().getString(R$string.abc_searchview_description_search));
        this.f596q = typedArray.getResourceId(R$styleable.SearchView_suggestionRowLayout, R$layout.abc_search_dropdown_item_icons_2line);
        this.f597r = typedArray.getResourceId(R$styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(t2Var);
        imageView3.setOnClickListener(t2Var);
        imageView2.setOnClickListener(t2Var);
        imageView4.setOnClickListener(t2Var);
        searchAutoComplete.setOnClickListener(t2Var);
        searchAutoComplete.addTextChangedListener(p2Var);
        searchAutoComplete.setOnEditorActionListener(v2Var);
        searchAutoComplete.setOnItemClickListener(q0Var);
        searchAutoComplete.setOnItemSelectedListener(w1Var);
        searchAutoComplete.setOnKeyListener(u2Var);
        searchAutoComplete.setOnFocusChangeListener(new r2(this));
        setIconifiedByDefault(typedArray.getBoolean(R$styleable.SearchView_iconifiedByDefault, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.SearchView_android_maxWidth, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f600u = typedArray.getText(R$styleable.SearchView_defaultQueryHint);
        this.B = typedArray.getText(R$styleable.SearchView_queryHint);
        int i14 = typedArray.getInt(R$styleable.SearchView_android_imeOptions, -1);
        if (i14 != -1) {
            setImeOptions(i14);
        }
        int i15 = typedArray.getInt(R$styleable.SearchView_android_inputType, -1);
        if (i15 != -1) {
            setInputType(i15);
        }
        setFocusable(typedArray.getBoolean(R$styleable.SearchView_android_focusable, true));
        l3VarF.g();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f598s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f599t = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f589i = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new s2(this));
        }
        m(this.f603x);
        j();
    }
}
