package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f1773c;
    public final CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f1775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f1776g;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new d();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i7, int i10) {
        this.f1772b = Integer.MAX_VALUE;
        int i11 = R$layout.preference;
        this.f1771a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i7, i10);
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_icon, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_icon, 0));
        int i12 = R$styleable.Preference_key;
        int i13 = R$styleable.Preference_android_key;
        String string = typedArrayObtainStyledAttributes.getString(i12);
        this.f1774e = string == null ? typedArrayObtainStyledAttributes.getString(i13) : string;
        int i14 = R$styleable.Preference_title;
        int i15 = R$styleable.Preference_android_title;
        CharSequence text = typedArrayObtainStyledAttributes.getText(i14);
        this.f1773c = text == null ? typedArrayObtainStyledAttributes.getText(i15) : text;
        int i16 = R$styleable.Preference_summary;
        int i17 = R$styleable.Preference_android_summary;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(i16);
        this.d = text2 == null ? typedArrayObtainStyledAttributes.getText(i17) : text2;
        this.f1772b = typedArrayObtainStyledAttributes.getInt(R$styleable.Preference_order, typedArrayObtainStyledAttributes.getInt(R$styleable.Preference_android_order, Integer.MAX_VALUE));
        int i18 = R$styleable.Preference_fragment;
        int i19 = R$styleable.Preference_android_fragment;
        if (typedArrayObtainStyledAttributes.getString(i18) == null) {
            typedArrayObtainStyledAttributes.getString(i19);
        }
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_layout, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_layout, i11));
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_widgetLayout, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_widgetLayout, 0));
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_enabled, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_enabled, true));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_selectable, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_selectable, true));
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_persistent, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_persistent, true));
        int i20 = R$styleable.Preference_dependency;
        int i21 = R$styleable.Preference_android_dependency;
        if (typedArrayObtainStyledAttributes.getString(i20) == null) {
            typedArrayObtainStyledAttributes.getString(i21);
        }
        int i22 = R$styleable.Preference_allowDividerAbove;
        typedArrayObtainStyledAttributes.getBoolean(i22, typedArrayObtainStyledAttributes.getBoolean(i22, z10));
        int i23 = R$styleable.Preference_allowDividerBelow;
        typedArrayObtainStyledAttributes.getBoolean(i23, typedArrayObtainStyledAttributes.getBoolean(i23, z10));
        int i24 = R$styleable.Preference_defaultValue;
        if (typedArrayObtainStyledAttributes.hasValue(i24)) {
            this.f1775f = c(typedArrayObtainStyledAttributes, i24);
        } else {
            int i25 = R$styleable.Preference_android_defaultValue;
            if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                this.f1775f = c(typedArrayObtainStyledAttributes, i25);
            }
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_shouldDisableView, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_shouldDisableView, true));
        int i26 = R$styleable.Preference_singleLineTitle;
        if (typedArrayObtainStyledAttributes.hasValue(i26)) {
            typedArrayObtainStyledAttributes.getBoolean(i26, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_singleLineTitle, true));
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_iconSpaceReserved, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_iconSpaceReserved, false));
        int i27 = R$styleable.Preference_isPreferenceVisible;
        typedArrayObtainStyledAttributes.getBoolean(i27, typedArrayObtainStyledAttributes.getBoolean(i27, true));
        int i28 = R$styleable.Preference_enableCopying;
        typedArrayObtainStyledAttributes.getBoolean(i28, typedArrayObtainStyledAttributes.getBoolean(i28, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CharSequence a() {
        e eVar = this.f1776g;
        return eVar != null ? eVar.k(this) : this.d;
    }

    public void b() {
    }

    public Object c(TypedArray typedArray, int i7) {
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i7 = preference2.f1772b;
        int i10 = this.f1772b;
        if (i10 != i7) {
            return i10 - i7;
        }
        CharSequence charSequence = preference2.f1773c;
        CharSequence charSequence2 = this.f1773c;
        if (charSequence2 == charSequence) {
            return 0;
        }
        if (charSequence2 == null) {
            return 1;
        }
        if (charSequence == null) {
            return -1;
        }
        return charSequence2.toString().compareToIgnoreCase(charSequence.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f1773c;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceA = a();
        if (!TextUtils.isEmpty(charSequenceA)) {
            sb.append(charSequenceA);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z.a.b(context, R$attr.preferenceStyle, R.attr.preferenceStyle), 0);
    }
}
