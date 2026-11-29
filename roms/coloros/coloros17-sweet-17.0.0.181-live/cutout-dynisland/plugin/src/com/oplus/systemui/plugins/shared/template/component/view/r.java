package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.TextView;
import com.oplus.systemui.plugins.R;
import com.oplus.utrace.lib.ConstValuesKt;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Chronometer {
    public static final /* synthetic */ int u = 0;
    public SmartChronometer$Mode b;
    public CharSequence c;
    public String d;
    public long e;
    public long f;
    public long g;
    public String h;
    public boolean i;
    public CountDownTimer j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public String p;
    public boolean q;
    public com.oplus.systemui.plugins.shared.template.action.c r;
    public final b s;
    public long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = SmartChronometer$Mode.b;
        this.c = "";
        this.d = "%s";
        this.h = "%s";
        this.s = new b(2, this);
        setupAttributes(attributeSet);
        setFormat(this.d);
        long j = this.e;
        if (j > 0) {
            setBaseTime(j);
        }
        f();
    }

    private final void setupAttributes(AttributeSet attributeSet) {
        SmartChronometer$Mode smartChronometer$Mode;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] SmartChronometer = com.oplus.systemui.plugins.shared.a.f;
        Intrinsics.checkNotNullExpressionValue(SmartChronometer, "SmartChronometer");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SmartChronometer, 0, 0);
        setIncludeFontPadding(false);
        int i = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (i == 0) {
            smartChronometer$Mode = SmartChronometer$Mode.b;
        } else if (i != 1) {
            smartChronometer$Mode = i != 2 ? SmartChronometer$Mode.b : SmartChronometer$Mode.d;
        } else {
            smartChronometer$Mode = SmartChronometer$Mode.c;
        }
        this.b = smartChronometer$Mode;
        String string = typedArrayObtainStyledAttributes.getString(6);
        if (string == null) {
            string = "";
        }
        this.c = string;
        String string2 = typedArrayObtainStyledAttributes.getString(5);
        if (string2 == null) {
            string2 = "%s";
        }
        this.d = string2;
        this.e = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(4, 0);
        String string3 = typedArrayObtainStyledAttributes.getString(3);
        this.h = string3 != null ? string3 : "%s";
        this.i = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(CharSequence text, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.c = text;
        boolean z = true;
        int iIntValue = num != null ? num.intValue() : 1;
        boolean z2 = num2 != null && num2.intValue() > 0 && iIntValue == 1;
        this.m = z2;
        if (!z2 && iIntValue != 1) {
            z = false;
        }
        setSingleLine(z);
        setMaxLines(iIntValue);
        if (this.b == SmartChronometer$Mode.b) {
            f();
        }
        invalidate();
    }

    public final void b() {
        r rVar;
        CountDownTimer countDownTimerStart;
        SmartChronometer$Mode smartChronometer$Mode = this.b;
        SmartChronometer$Mode smartChronometer$Mode2 = SmartChronometer$Mode.d;
        if (smartChronometer$Mode != smartChronometer$Mode2) {
            setMode(smartChronometer$Mode2);
        }
        c();
        long jElapsedRealtime = this.g - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            this.f = 0L;
            e(0L);
            c();
            return;
        }
        this.f = jElapsedRealtime;
        if (!this.l) {
            this.j = new q(jElapsedRealtime, this.k ? 100L : 1000L, this, false).start();
            return;
        }
        if (jElapsedRealtime < 3660000) {
            rVar = this;
            countDownTimerStart = new q(jElapsedRealtime, 1000L, rVar, false).start();
        } else {
            rVar = this;
            countDownTimerStart = new q(jElapsedRealtime, 60000L, rVar, true).start();
        }
        rVar.j = countDownTimerStart;
    }

    public final void c() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = null;
    }

    public final void d() {
        int iOrdinal = getCurrentMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                stop();
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                c();
            }
        }
    }

    public final void e(long j) {
        String string;
        if (!this.l) {
            boolean z = this.k && this.b == SmartChronometer$Mode.d && 0 <= j && j < 60000;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long hours = timeUnit.toHours(j);
            long j2 = 60;
            long minutes = timeUnit.toMinutes(j) % j2;
            long seconds = timeUnit.toSeconds(j) % j2;
            if (z) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                string = String.format("%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds), Integer.valueOf((int) (j % 100))}, 3));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else if (hours > 0) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                string = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)}, 3));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                string = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds)}, 2));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            }
        } else if (j > ConstValuesKt.DAY) {
            string = getContext().getString(R.string.smart_chronometer_coarse_days, Long.valueOf(TimeUnit.MILLISECONDS.toDays(j)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (j > ConstValuesKt.HOUR) {
            string = getContext().getString(R.string.smart_chronometer_coarse_hours, Long.valueOf(TimeUnit.MILLISECONDS.toHours(j)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (j >= 60000) {
            string = getContext().getString(R.string.smart_chronometer_coarse_minutes, Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = getContext().getString(R.string.smart_chronometer_coarse_now);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String str = String.format(this.h, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        setText(str);
    }

    public final void f() {
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            setText(this.c);
            if (this.m) {
                setEllipsize(TextUtils.TruncateAt.MARQUEE);
                setMarqueeRepeatLimit(1);
                setSelected(true);
            } else {
                if (getMaxLines() == 1) {
                    setEllipsize(null);
                } else {
                    setEllipsize(TextUtils.TruncateAt.END);
                }
                setSelected(false);
                setMarqueeRepeatLimit(0);
            }
            invalidate();
            return;
        }
        if (iOrdinal == 1) {
            setSelected(false);
            setEllipsize(null);
            setMarqueeRepeatLimit(0);
            this.p = null;
            setFormat(this.d);
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        setSelected(false);
        setEllipsize(null);
        setMarqueeRepeatLimit(0);
        this.p = null;
        e(this.f);
    }

    public final void g() {
        LayerDrawable layerDrawable;
        if (!this.o || getWidth() == 0 || getHeight() == 0 || this.n == 0) {
            return;
        }
        Rect rect = new Rect();
        getPaint().getTextBounds(getText().toString(), 0, getText().toString().length(), rect);
        boolean z = rect.width() > getWidth();
        if ((getForeground() instanceof LayerDrawable) != z) {
            if (z) {
                int i = this.n;
                int width = getWidth();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                gradientDrawable.setColors(new int[]{0, -16777216});
                gradientDrawable.setGradientType(0);
                gradientDrawable.setSize(this.n, getHeight());
                layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
                layerDrawable.setLayerInset(0, width - i, 0, 0, 0);
            } else {
                layerDrawable = null;
            }
            setForeground(layerDrawable);
            invalidate();
        }
    }

    public final boolean getAutoStart() {
        return this.i;
    }

    public final long getBaseTime() {
        return this.e;
    }

    @Override // android.widget.Chronometer, android.view.View
    public CharSequence getContentDescription() {
        return this.b == SmartChronometer$Mode.b ? this.c : super.getContentDescription();
    }

    public final long getCountDownTime() {
        return this.f;
    }

    public final SmartChronometer$Mode getCurrentMode() {
        return this.b;
    }

    public final int getLayoutWidth() {
        CharSequence text;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.width == -1) {
            return -1;
        }
        if (this.b == SmartChronometer$Mode.b || (text = getText()) == null || text.length() == 0) {
            return -2;
        }
        return (int) getPaint().measureText(getText().toString());
    }

    public final CharSequence getPlainText() {
        return this.c;
    }

    public final long getRemainingTime() {
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return 0L;
        }
        if (iOrdinal == 1) {
            return getBase();
        }
        if (iOrdinal == 2) {
            return this.f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i && this.b == SmartChronometer$Mode.d) {
            b();
        }
    }

    @Override // android.widget.Chronometer, android.view.View
    public final void onDetachedFromWindow() {
        this.p = null;
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityAggregated(boolean z) {
        if (this.q != z) {
            this.p = null;
            this.q = z;
        }
        super.onVisibilityAggregated(z);
    }

    public final void setAutoStart(boolean z) {
        this.i = z;
    }

    public final void setBaseTime(long j) {
        this.e = j;
        setBase(j);
    }

    public final void setChipsCountdown(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (this.b == SmartChronometer$Mode.d) {
                f();
            }
        }
    }

    public final void setContentViewClickable(boolean z) {
        setOnClickListener(z ? this.s : null);
        setClickable(z);
    }

    public final void setCountDownFormat(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.h = format;
        if (this.b == SmartChronometer$Mode.d) {
            f();
        }
    }

    public final void setCountDownTime(long j) {
        this.g = j;
        this.f = j > 0 ? j - SystemClock.elapsedRealtime() : 0L;
        if (this.b == SmartChronometer$Mode.d) {
            f();
        }
    }

    public final void setCountUpFormat(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.d = format;
        if (this.b == SmartChronometer$Mode.c) {
            setFormat(format);
        }
    }

    public final void setCustomFadingEdgeEnabled(boolean z) {
        this.o = z;
    }

    @Override // android.view.View
    public void setFadingEdgeLength(int i) {
        if (this.o) {
            this.n = i;
            g();
        } else {
            super.setFadingEdgeLength(i);
        }
        invalidate();
    }

    public final void setMode(SmartChronometer$Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        SmartChronometer$Mode smartChronometer$Mode = this.b;
        if (smartChronometer$Mode != mode) {
            int iOrdinal = smartChronometer$Mode.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    stop();
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c();
                }
            }
            this.b = mode;
            this.p = null;
            f();
        }
    }

    public final void setOnCountDownListener(p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setOnViewClickListener(com.oplus.systemui.plugins.shared.template.action.c cVar) {
        this.r = cVar;
    }

    public final void setShowMs(boolean z) {
        this.k = z;
        if (this.b == SmartChronometer$Mode.d) {
            f();
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ViewGroup.LayoutParams layoutParams;
        SmartChronometer$Mode smartChronometer$Mode = this.b;
        SmartChronometer$Mode smartChronometer$Mode2 = SmartChronometer$Mode.b;
        if (smartChronometer$Mode != smartChronometer$Mode2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.t > 60000) {
                com.oplus.systemui.plugins.common.util.o.d("Template", "SmartChronometer", "text=" + ((Object) charSequence) + " type=" + bufferType + " base=" + getBase(), null, 8);
                this.t = jCurrentTimeMillis;
            }
        }
        super.setText(charSequence, bufferType);
        if (this.b == smartChronometer$Mode2 || (layoutParams = getLayoutParams()) == null || layoutParams.width <= 0) {
            return;
        }
        TextPaint paint = getPaint();
        CharSequence text = getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        if (Math.abs(((int) paint.measureText(string)) - layoutParams.width) > 2) {
            requestLayout();
        }
    }

    public final void startMarquee() {
        if (this.b != SmartChronometer$Mode.b || !this.m) {
            super.startMarquee();
            return;
        }
        CharSequence text = this.c;
        if (text.length() == 0 && (text = getText()) == null) {
            text = "";
        }
        String str = ((Object) text) + "|" + getWidth() + "|" + getMarqueeRepeatLimit();
        if (getWidth() <= 0 || !Intrinsics.areEqual(str, this.p)) {
            super.startMarquee();
            this.p = str;
        }
    }
}
