package d6;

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
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import z7.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BadgeState$State f5502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BadgeState$State f5503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5504c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5505e;

    public b(Context context, BadgeState$State badgeState$State) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        int i7 = a.f5490o;
        int i10 = a.f5489n;
        this.f5503b = new BadgeState$State();
        badgeState$State = badgeState$State == null ? new BadgeState$State() : badgeState$State;
        int i11 = badgeState$State.f4213a;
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
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
                notFoundException.initCause(e10);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSetAsAttributeSet, R$styleable.Badge, i7, styleAttribute == 0 ? i10 : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f5504c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius));
        this.f5505e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius));
        BadgeState$State badgeState$State2 = this.f5503b;
        int i12 = badgeState$State.d;
        badgeState$State2.d = i12 == -2 ? 255 : i12;
        CharSequence charSequence = badgeState$State.f4219h;
        badgeState$State2.f4219h = charSequence == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : charSequence;
        BadgeState$State badgeState$State3 = this.f5503b;
        int i13 = badgeState$State.f4220i;
        badgeState$State3.f4220i = i13 == 0 ? R$plurals.mtrl_badge_content_description : i13;
        int i14 = badgeState$State.j;
        badgeState$State3.j = i14 == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : i14;
        Boolean bool = badgeState$State.f4222l;
        badgeState$State3.f4222l = Boolean.valueOf(bool == null || bool.booleanValue());
        BadgeState$State badgeState$State4 = this.f5503b;
        int i15 = badgeState$State.f4217f;
        badgeState$State4.f4217f = i15 == -2 ? typedArrayObtainStyledAttributes.getInt(R$styleable.Badge_maxCharacterCount, 4) : i15;
        int i16 = badgeState$State.f4216e;
        if (i16 != -2) {
            this.f5503b.f4216e = i16;
        } else {
            int i17 = R$styleable.Badge_number;
            if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                this.f5503b.f4216e = typedArrayObtainStyledAttributes.getInt(i17, 0);
            } else {
                this.f5503b.f4216e = -1;
            }
        }
        BadgeState$State badgeState$State5 = this.f5503b;
        Integer num = badgeState$State.f4214b;
        badgeState$State5.f4214b = Integer.valueOf(num == null ? d.e(context, typedArrayObtainStyledAttributes, R$styleable.Badge_backgroundColor).getDefaultColor() : num.intValue());
        Integer num2 = badgeState$State.f4215c;
        if (num2 != null) {
            this.f5503b.f4215c = num2;
        } else {
            int i18 = R$styleable.Badge_badgeTextColor;
            if (typedArrayObtainStyledAttributes.hasValue(i18)) {
                this.f5503b.f4215c = Integer.valueOf(d.e(context, typedArrayObtainStyledAttributes, i18).getDefaultColor());
            } else {
                int i19 = R$style.TextAppearance_MaterialComponents_Badge;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i19, R$styleable.TextAppearance);
                typedArrayObtainStyledAttributes2.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
                ColorStateList colorStateListE = d.e(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColor);
                d.e(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColorHint);
                d.e(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_textColorLink);
                typedArrayObtainStyledAttributes2.getInt(R$styleable.TextAppearance_android_textStyle, 0);
                typedArrayObtainStyledAttributes2.getInt(R$styleable.TextAppearance_android_typeface, 1);
                int i20 = R$styleable.TextAppearance_fontFamily;
                i20 = typedArrayObtainStyledAttributes2.hasValue(i20) ? i20 : R$styleable.TextAppearance_android_fontFamily;
                typedArrayObtainStyledAttributes2.getResourceId(i20, 0);
                typedArrayObtainStyledAttributes2.getString(i20);
                typedArrayObtainStyledAttributes2.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
                d.e(context, typedArrayObtainStyledAttributes2, R$styleable.TextAppearance_android_shadowColor);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
                typedArrayObtainStyledAttributes2.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
                typedArrayObtainStyledAttributes2.recycle();
                TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(i19, R$styleable.MaterialTextAppearance);
                int i21 = R$styleable.MaterialTextAppearance_android_letterSpacing;
                typedArrayObtainStyledAttributes3.hasValue(i21);
                typedArrayObtainStyledAttributes3.getFloat(i21, 0.0f);
                typedArrayObtainStyledAttributes3.recycle();
                this.f5503b.f4215c = Integer.valueOf(colorStateListE.getDefaultColor());
            }
        }
        BadgeState$State badgeState$State6 = this.f5503b;
        Integer num3 = badgeState$State.f4221k;
        badgeState$State6.f4221k = Integer.valueOf(num3 == null ? typedArrayObtainStyledAttributes.getInt(R$styleable.Badge_badgeGravity, 8388661) : num3.intValue());
        BadgeState$State badgeState$State7 = this.f5503b;
        Integer num4 = badgeState$State.f4223m;
        badgeState$State7.f4223m = Integer.valueOf(num4 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : num4.intValue());
        this.f5503b.f4224n = Integer.valueOf(badgeState$State.f4223m == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : badgeState$State.f4224n.intValue());
        BadgeState$State badgeState$State8 = this.f5503b;
        Integer num5 = badgeState$State.f4225o;
        badgeState$State8.f4225o = Integer.valueOf(num5 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, badgeState$State8.f4223m.intValue()) : num5.intValue());
        BadgeState$State badgeState$State9 = this.f5503b;
        Integer num6 = badgeState$State.f4226p;
        badgeState$State9.f4226p = Integer.valueOf(num6 == null ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, badgeState$State9.f4224n.intValue()) : num6.intValue());
        BadgeState$State badgeState$State10 = this.f5503b;
        Integer num7 = badgeState$State.f4227q;
        badgeState$State10.f4227q = Integer.valueOf(num7 == null ? 0 : num7.intValue());
        BadgeState$State badgeState$State11 = this.f5503b;
        Integer num8 = badgeState$State.f4228r;
        badgeState$State11.f4228r = Integer.valueOf(num8 != null ? num8.intValue() : 0);
        typedArrayObtainStyledAttributes.recycle();
        Locale locale = badgeState$State.f4218g;
        if (locale == null) {
            this.f5503b.f4218g = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f5503b.f4218g = locale;
        }
        this.f5502a = badgeState$State;
    }
}
