package o5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ThemeEnforcement;
import hg.c;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BadgeState$State f12008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BadgeState$State f12009b = new BadgeState$State();
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f12010e;

    public b(Context context, int i9, int i10, BadgeState$State badgeState$State) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        badgeState$State = badgeState$State == null ? new BadgeState$State() : badgeState$State;
        int i11 = badgeState$State.f5296a;
        if (i11 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i11);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
                attributeSet = attributeSetAsAttributeSet;
            } catch (IOException | XmlPullParserException e3) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
                notFoundException.initCause(e3);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R$styleable.Badge, i9, styleAttribute == 0 ? i10 : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius));
        this.f12010e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius));
        BadgeState$State badgeState$State2 = this.f12009b;
        int i12 = badgeState$State.d;
        badgeState$State2.d = i12 == -2 ? 255 : i12;
        CharSequence charSequence = badgeState$State.f5301h;
        badgeState$State2.f5301h = charSequence == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : charSequence;
        BadgeState$State badgeState$State3 = this.f12009b;
        int i13 = badgeState$State.f5302i;
        badgeState$State3.f5302i = i13 == 0 ? R$plurals.mtrl_badge_content_description : i13;
        int i14 = badgeState$State.f5303j;
        badgeState$State3.f5303j = i14 == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : i14;
        Boolean bool = badgeState$State.f5305r;
        badgeState$State3.f5305r = Boolean.valueOf(bool == null || bool.booleanValue());
        BadgeState$State badgeState$State4 = this.f12009b;
        int i15 = badgeState$State.f5299f;
        badgeState$State4.f5299f = i15 == -2 ? typedArrayObtainStyledAttributes.getInt(R$styleable.Badge_maxCharacterCount, 4) : i15;
        int i16 = badgeState$State.f5298e;
        if (i16 != -2) {
            this.f12009b.f5298e = i16;
        } else {
            int i17 = R$styleable.Badge_number;
            if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                this.f12009b.f5298e = typedArrayObtainStyledAttributes.getInt(i17, 0);
            } else {
                this.f12009b.f5298e = -1;
            }
        }
        BadgeState$State badgeState$State5 = this.f12009b;
        Integer num = badgeState$State.f5297b;
        badgeState$State5.f5297b = Integer.valueOf(num == null ? c.p(context, typedArrayObtainStyledAttributes, R$styleable.Badge_backgroundColor).getDefaultColor() : num.intValue());
        Integer num2 = badgeState$State.c;
        if (num2 != null) {
            this.f12009b.c = num2;
        } else {
            int i18 = R$styleable.Badge_badgeTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i18)) {
                this.f12009b.c = Integer.valueOf(c.p(context, typedArrayObtainStyledAttributes, i18).getDefaultColor());
            } else {
                int i19 = R$style.TextAppearance_MaterialComponents_Badge;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i19, R$styleable.TextAppearance);
                typedArrayObtainStyledAttributes2.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
                ColorStateList colorStateListP = c.p(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColor);
                c.p(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColorHint);
                c.p(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColorLink);
                typedArrayObtainStyledAttributes2.getInt(R$styleable.TextAppearance_android_textStyle, 0);
                typedArrayObtainStyledAttributes2.getInt(R$styleable.TextAppearance_android_typeface, 1);
                int i20 = R$styleable.TextAppearance_fontFamily;
                i20 = typedArrayObtainStyledAttributes2.hasValue(i20) ? i20 : R$styleable.TextAppearance_android_fontFamily;
                typedArrayObtainStyledAttributes2.getResourceId(i20, 0);
                typedArrayObtainStyledAttributes2.getString(i20);
                typedArrayObtainStyledAttributes2.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
                c.p(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_shadowColor);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
                typedArrayObtainStyledAttributes2.recycle();
                TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(i19, R$styleable.MaterialTextAppearance);
                int i21 = R$styleable.MaterialTextAppearance_android_letterSpacing;
                typedArrayObtainStyledAttributes3.hasValue(i21);
                typedArrayObtainStyledAttributes3.getFloat(i21, 0.0f);
                typedArrayObtainStyledAttributes3.recycle();
                this.f12009b.c = Integer.valueOf(colorStateListP.getDefaultColor());
            }
        }
        BadgeState$State badgeState$State6 = this.f12009b;
        Integer num3 = badgeState$State.f5304p;
        badgeState$State6.f5304p = Integer.valueOf(num3 == null ? typedArrayObtainStyledAttributes.getInt(R$styleable.Badge_badgeGravity, 8388661) : num3.intValue());
        BadgeState$State badgeState$State7 = this.f12009b;
        Integer num4 = badgeState$State.f5306s;
        badgeState$State7.f5306s = Integer.valueOf(num4 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : num4.intValue());
        this.f12009b.f5307t = Integer.valueOf(badgeState$State.f5306s == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : badgeState$State.f5307t.intValue());
        BadgeState$State badgeState$State8 = this.f12009b;
        Integer num5 = badgeState$State.f5308u;
        badgeState$State8.f5308u = Integer.valueOf(num5 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, badgeState$State8.f5306s.intValue()) : num5.intValue());
        BadgeState$State badgeState$State9 = this.f12009b;
        Integer num6 = badgeState$State.f5309v;
        badgeState$State9.f5309v = Integer.valueOf(num6 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, badgeState$State9.f5307t.intValue()) : num6.intValue());
        BadgeState$State badgeState$State10 = this.f12009b;
        Integer num7 = badgeState$State.f5310w;
        badgeState$State10.f5310w = Integer.valueOf(num7 == null ? 0 : num7.intValue());
        BadgeState$State badgeState$State11 = this.f12009b;
        Integer num8 = badgeState$State.x;
        badgeState$State11.x = Integer.valueOf(num8 != null ? num8.intValue() : 0);
        typedArrayObtainStyledAttributes.recycle();
        Locale locale = badgeState$State.f5300g;
        if (locale == null) {
            this.f12009b.f5300g = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f12009b.f5300g = locale;
        }
        this.f12008a = badgeState$State;
    }
}
