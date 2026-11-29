package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0425oa extends AbstractC0705yb {
    public final /* synthetic */ int a;

    public /* synthetic */ C0425oa(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0705yb
    public final BigDecimal a(ArrayList arguments) {
        String str;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.cos(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("cos requires one argument", "message");
                throw new ExpressionException("cos requires one argument");
            case 1:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.cosh(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("cosh requires one argument", "message");
                throw new ExpressionException("cosh requires one argument");
            case 2:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.exp(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("exp requires one argument", "message");
                throw new ExpressionException("exp requires one argument");
            case 3:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.expm1(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("expm1 requires one argument", "message");
                throw new ExpressionException("expm1 requires one argument");
            case 4:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("floor requires one argument", "message");
                    throw new ExpressionException("floor requires one argument");
                }
                BigDecimal scale = ((BigDecimal) L6.b0(arguments)).setScale(0, RoundingMode.FLOOR);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            case 5:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("ln requires one argument", "message");
                throw new ExpressionException("ln requires one argument");
            case 6:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log10(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("log10 requires one argument", "message");
                throw new ExpressionException("log10 requires one argument");
            case 7:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log(((BigDecimal) L6.b0(arguments)).doubleValue()) / Math.log(2.0d));
                }
                Intrinsics.checkNotNullParameter("log2 requires one argument", "message");
                throw new ExpressionException("log2 requires one argument");
            case 8:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log1p(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("log1p requires one argument", "message");
                throw new ExpressionException("log1p requires one argument");
            case 9:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("not requires one argument", "message");
                    throw new ExpressionException("not requires one argument");
                }
                Object objB0 = L6.b0(arguments);
                BigDecimal bigDecimal = BigDecimal.ZERO;
                if (Intrinsics.areEqual(objB0, bigDecimal)) {
                    bigDecimal = BigDecimal.ONE;
                    str = "ONE";
                } else {
                    str = "ZERO";
                }
                Intrinsics.checkNotNullExpressionValue(bigDecimal, str);
                return bigDecimal;
            case 10:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("abs requires one argument", "message");
                    throw new ExpressionException("abs requires one argument");
                }
                BigDecimal bigDecimalAbs = ((BigDecimal) L6.b0(arguments)).abs();
                Intrinsics.checkNotNullExpressionValue(bigDecimalAbs, "abs(...)");
                return bigDecimalAbs;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (!H6.S(1, 2).contains(Integer.valueOf(arguments.size()))) {
                    Intrinsics.checkNotNullParameter("round requires either one or two arguments", "message");
                    throw new ExpressionException("round requires either one or two arguments");
                }
                BigDecimal scale2 = ((BigDecimal) L6.b0(arguments)).setScale(arguments.size() == 2 ? ((BigDecimal) L6.h0(arguments)).intValue() : 0, RoundingMode.HALF_UP);
                Intrinsics.checkNotNullExpressionValue(scale2, "setScale(...)");
                return scale2;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("sign requires one argument", "message");
                    throw new ExpressionException("sign requires one argument");
                }
                BigDecimal bigDecimal2 = (BigDecimal) L6.b0(arguments);
                BigDecimal ZERO = BigDecimal.ZERO;
                if (bigDecimal2.compareTo(ZERO) > 0) {
                    BigDecimal ONE = BigDecimal.ONE;
                    Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
                    return ONE;
                }
                if (((BigDecimal) L6.b0(arguments)).compareTo(ZERO) < 0) {
                    return new BigDecimal(-1);
                }
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                return ZERO;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.sin(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("sin requires one argument", "message");
                throw new ExpressionException("sin requires one argument");
            case 14:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.sinh(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("sinh requires one argument", "message");
                throw new ExpressionException("sinh requires one argument");
            case 15:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.sqrt(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("sqrt requires one argument", "message");
                throw new ExpressionException("sqrt requires one argument");
            case 16:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.tan(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("tan requires one argument", "message");
                throw new ExpressionException("tan requires one argument");
            case 17:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.tanh(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("tanh requires one argument", "message");
                throw new ExpressionException("tanh requires one argument");
            case 18:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("trunc requires one argument", "message");
                    throw new ExpressionException("trunc requires one argument");
                }
                BigDecimal scale3 = ((BigDecimal) L6.b0(arguments)).setScale(0, RoundingMode.DOWN);
                Intrinsics.checkNotNullExpressionValue(scale3, "setScale(...)");
                return scale3;
            case 19:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.isEmpty()) {
                    Intrinsics.checkNotNullParameter("sum requires at least one argument", "message");
                    throw new ExpressionException("sum requires at least one argument");
                }
                Iterator it = arguments.iterator();
                if (!it.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it.next();
                while (it.hasNext()) {
                    next = ((BigDecimal) next).add((BigDecimal) it.next());
                    Intrinsics.checkNotNullExpressionValue(next, "add(...)");
                }
                return (BigDecimal) next;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.isEmpty()) {
                    Intrinsics.checkNotNullParameter("min requires at least one argument", "message");
                    throw new ExpressionException("min requires at least one argument");
                }
                Comparable comparableK0 = L6.k0(arguments);
                Intrinsics.checkNotNull(comparableK0);
                return (BigDecimal) comparableK0;
            case 21:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.acos(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("acos requires one argument", "message");
                throw new ExpressionException("acos requires one argument");
            case 22:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.isEmpty()) {
                    Intrinsics.checkNotNullParameter("max requires at least one argument", "message");
                    throw new ExpressionException("max requires at least one argument");
                }
                Comparable comparableJ0 = L6.j0(arguments);
                Intrinsics.checkNotNull(comparableJ0);
                return (BigDecimal) comparableJ0;
            case 23:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                return !Intrinsics.areEqual((BigDecimal) arguments.get(0), BigDecimal.ZERO) ? (BigDecimal) arguments.get(1) : (BigDecimal) arguments.get(2);
            case 24:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) L6.b0(arguments)).doubleValue(), 2) - ((double) 1)) + ((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("acosh requires one argument", "message");
                throw new ExpressionException("acosh requires one argument");
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.asin(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("asin requires one argument", "message");
                throw new ExpressionException("asin requires one argument");
            case 26:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.log(Math.sqrt(Math.pow(((BigDecimal) L6.b0(arguments)).doubleValue(), 2) + ((double) 1)) + ((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("asinh requires one argument", "message");
                throw new ExpressionException("asinh requires one argument");
            case 27:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.atan(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("atan requires one argument", "message");
                throw new ExpressionException("atan requires one argument");
            default:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    double d = 1;
                    return new BigDecimal(Math.log((((BigDecimal) L6.b0(arguments)).doubleValue() + d) / (d - ((BigDecimal) L6.b0(arguments)).doubleValue())) * 0.5d);
                }
                Intrinsics.checkNotNullParameter("atanh requires one argument", "message");
                throw new ExpressionException("atanh requires one argument");
        }
    }
}
