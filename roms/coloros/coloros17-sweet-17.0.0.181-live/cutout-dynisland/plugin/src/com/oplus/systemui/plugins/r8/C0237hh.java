package com.oplus.systemui.plugins.r8;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0237hh extends AbstractC0746zo {
    public static final C0209gh b = new C0209gh(new C0237hh(0), 0);
    public final /* synthetic */ int a;

    public /* synthetic */ C0237hh(int i) {
        this.a = i;
    }

    public static AbstractC0344ld c(C0456pd c0456pd, JsonToken jsonToken) throws IOException {
        int iOrdinal = jsonToken.ordinal();
        if (iOrdinal == 5) {
            return new C0428od(c0456pd.R());
        }
        if (iOrdinal == 6) {
            return new C0428od(new LazilyParsedNumber(c0456pd.R()));
        }
        if (iOrdinal == 7) {
            return new C0428od(Boolean.valueOf(c0456pd.J()));
        }
        if (iOrdinal == 8) {
            c0456pd.P();
            return C0372md.b;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    public static void d(AbstractC0344ld abstractC0344ld, C0595ud c0595ud) {
        if (abstractC0344ld == null || (abstractC0344ld instanceof C0372md)) {
            c0595ud.E();
            return;
        }
        boolean z = abstractC0344ld instanceof C0428od;
        if (z) {
            if (!z) {
                throw new IllegalStateException("Not a JSON Primitive: " + abstractC0344ld);
            }
            C0428od c0428od = (C0428od) abstractC0344ld;
            Serializable serializable = c0428od.b;
            if (serializable instanceof Number) {
                c0595ud.J(c0428od.b());
                return;
            } else if (serializable instanceof Boolean) {
                c0595ud.L(c0428od.a());
                return;
            } else {
                c0595ud.K(c0428od.c());
                return;
            }
        }
        boolean z2 = abstractC0344ld instanceof C0316kd;
        if (z2) {
            c0595ud.b();
            if (!z2) {
                throw new IllegalStateException("Not a JSON Array: " + abstractC0344ld);
            }
            ArrayList arrayList = ((C0316kd) abstractC0344ld).b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d((AbstractC0344ld) obj, c0595ud);
            }
            c0595ud.A();
            return;
        }
        boolean z3 = abstractC0344ld instanceof C0400nd;
        if (!z3) {
            throw new IllegalArgumentException("Couldn't write " + abstractC0344ld.getClass());
        }
        c0595ud.m();
        if (!z3) {
            throw new IllegalStateException("Not a JSON Object: " + abstractC0344ld);
        }
        Iterator it = ((com.google.gson.internal.b) ((C0400nd) abstractC0344ld).b.entrySet()).iterator();
        while (((com.google.gson.internal.d) it).hasNext()) {
            C0736ze c0736zeA = ((C0708ye) it).a();
            c0595ud.C((String) c0736zeA.getKey());
            d((AbstractC0344ld) c0736zeA.getValue(), c0595ud);
        }
        c0595ud.B();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        AbstractC0344ld c0316kd;
        AbstractC0344ld c0316kd2;
        boolean zJ;
        switch (this.a) {
            case 0:
                JsonToken jsonTokenT = c0456pd.T();
                int iOrdinal = jsonTokenT.ordinal();
                if (iOrdinal == 5 || iOrdinal == 6) {
                    return ToNumberPolicy.c.a(c0456pd);
                }
                if (iOrdinal == 8) {
                    c0456pd.P();
                    return null;
                }
                throw new JsonSyntaxException("Expecting number, got: " + jsonTokenT + "; at path " + c0456pd.D());
            case 1:
                if (c0456pd.T() != JsonToken.j) {
                    return Double.valueOf(c0456pd.K());
                }
                c0456pd.P();
                return null;
            case 2:
                if (c0456pd.T() != JsonToken.j) {
                    return Float.valueOf((float) c0456pd.K());
                }
                c0456pd.P();
                return null;
            case 3:
                ArrayList arrayList = new ArrayList();
                c0456pd.a();
                while (c0456pd.G()) {
                    try {
                        arrayList.add(Integer.valueOf(c0456pd.L()));
                    } catch (NumberFormatException e) {
                        throw new JsonSyntaxException(e);
                    }
                }
                c0456pd.A();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 4:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                try {
                    return Long.valueOf(c0456pd.M());
                } catch (NumberFormatException e2) {
                    throw new JsonSyntaxException(e2);
                }
            case 5:
                if (c0456pd.T() != JsonToken.j) {
                    return Float.valueOf((float) c0456pd.K());
                }
                c0456pd.P();
                return null;
            case 6:
                if (c0456pd.T() != JsonToken.j) {
                    return Double.valueOf(c0456pd.K());
                }
                c0456pd.P();
                return null;
            case 7:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR = c0456pd.R();
                if (strR.length() == 1) {
                    return Character.valueOf(strR.charAt(0));
                }
                StringBuilder sbO = com.heytap.log.a.o("Expecting character, got: ", strR, "; at ");
                sbO.append(c0456pd.F());
                throw new JsonSyntaxException(sbO.toString());
            case 8:
                JsonToken jsonTokenT2 = c0456pd.T();
                if (jsonTokenT2 != JsonToken.j) {
                    return jsonTokenT2 == JsonToken.i ? Boolean.toString(c0456pd.J()) : c0456pd.R();
                }
                c0456pd.P();
                return null;
            case 9:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR2 = c0456pd.R();
                try {
                    return new BigDecimal(strR2);
                } catch (NumberFormatException e3) {
                    StringBuilder sbO2 = com.heytap.log.a.o("Failed parsing '", strR2, "' as BigDecimal; at path ");
                    sbO2.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO2.toString(), e3);
                }
            case 10:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR3 = c0456pd.R();
                try {
                    return new BigInteger(strR3);
                } catch (NumberFormatException e4) {
                    StringBuilder sbO3 = com.heytap.log.a.o("Failed parsing '", strR3, "' as BigInteger; at path ");
                    sbO3.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO3.toString(), e4);
                }
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                if (c0456pd.T() != JsonToken.j) {
                    return new LazilyParsedNumber(c0456pd.R());
                }
                c0456pd.P();
                return null;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                if (c0456pd.T() != JsonToken.j) {
                    return new StringBuilder(c0456pd.R());
                }
                c0456pd.P();
                return null;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 14:
                if (c0456pd.T() != JsonToken.j) {
                    return new StringBuffer(c0456pd.R());
                }
                c0456pd.P();
                return null;
            case 15:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR4 = c0456pd.R();
                if ("null".equals(strR4)) {
                    return null;
                }
                return new URL(strR4);
            case 16:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                try {
                    String strR5 = c0456pd.R();
                    if ("null".equals(strR5)) {
                        return null;
                    }
                    return new URI(strR5);
                } catch (URISyntaxException e5) {
                    throw new JsonIOException(e5);
                }
            case 17:
                if (c0456pd.T() != JsonToken.j) {
                    return InetAddress.getByName(c0456pd.R());
                }
                c0456pd.P();
                return null;
            case 18:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                String strR6 = c0456pd.R();
                try {
                    return UUID.fromString(strR6);
                } catch (IllegalArgumentException e6) {
                    StringBuilder sbO4 = com.heytap.log.a.o("Failed parsing '", strR6, "' as UUID; at path ");
                    sbO4.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO4.toString(), e6);
                }
            case 19:
                String strR7 = c0456pd.R();
                try {
                    return Currency.getInstance(strR7);
                } catch (IllegalArgumentException e7) {
                    StringBuilder sbO5 = com.heytap.log.a.o("Failed parsing '", strR7, "' as Currency; at path ");
                    sbO5.append(c0456pd.F());
                    throw new JsonSyntaxException(sbO5.toString(), e7);
                }
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                c0456pd.b();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (c0456pd.T() != JsonToken.e) {
                    String strN = c0456pd.N();
                    int iL = c0456pd.L();
                    if ("year".equals(strN)) {
                        i2 = iL;
                    } else if ("month".equals(strN)) {
                        i3 = iL;
                    } else if ("dayOfMonth".equals(strN)) {
                        i4 = iL;
                    } else if ("hourOfDay".equals(strN)) {
                        i5 = iL;
                    } else if ("minute".equals(strN)) {
                        i6 = iL;
                    } else if ("second".equals(strN)) {
                        i7 = iL;
                    }
                }
                c0456pd.B();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case 21:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c0456pd.R(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case 22:
                if (c0456pd instanceof C0511rd) {
                    C0511rd c0511rd = (C0511rd) c0456pd;
                    JsonToken jsonTokenT3 = c0511rd.T();
                    if (jsonTokenT3 != JsonToken.f && jsonTokenT3 != JsonToken.c && jsonTokenT3 != JsonToken.e && jsonTokenT3 != JsonToken.k) {
                        AbstractC0344ld abstractC0344ld = (AbstractC0344ld) c0511rd.f0();
                        c0511rd.Z();
                        return abstractC0344ld;
                    }
                    throw new IllegalStateException("Unexpected " + jsonTokenT3 + " when reading a JsonElement.");
                }
                JsonToken jsonTokenT4 = c0456pd.T();
                int iOrdinal2 = jsonTokenT4.ordinal();
                if (iOrdinal2 == 0) {
                    c0456pd.a();
                    c0316kd = new C0316kd();
                } else if (iOrdinal2 != 2) {
                    c0316kd = null;
                } else {
                    c0456pd.b();
                    c0316kd = new C0400nd();
                }
                if (c0316kd == null) {
                    return c(c0456pd, jsonTokenT4);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (c0456pd.G()) {
                        String strN2 = c0316kd instanceof C0400nd ? c0456pd.N() : null;
                        JsonToken jsonTokenT5 = c0456pd.T();
                        int iOrdinal3 = jsonTokenT5.ordinal();
                        if (iOrdinal3 == 0) {
                            c0456pd.a();
                            c0316kd2 = new C0316kd();
                        } else if (iOrdinal3 != 2) {
                            c0316kd2 = null;
                        } else {
                            c0456pd.b();
                            c0316kd2 = new C0400nd();
                        }
                        boolean z = c0316kd2 != null;
                        if (c0316kd2 == null) {
                            c0316kd2 = c(c0456pd, jsonTokenT5);
                        }
                        if (c0316kd instanceof C0316kd) {
                            ((C0316kd) c0316kd).b.add(c0316kd2);
                        } else {
                            ((C0400nd) c0316kd).b.put(strN2, c0316kd2);
                        }
                        if (z) {
                            arrayDeque.addLast(c0316kd);
                            c0316kd = c0316kd2;
                        }
                    } else {
                        if (c0316kd instanceof C0316kd) {
                            c0456pd.A();
                        } else {
                            c0456pd.B();
                        }
                        if (arrayDeque.isEmpty()) {
                            return c0316kd;
                        }
                        c0316kd = (AbstractC0344ld) arrayDeque.removeLast();
                    }
                }
                break;
            case 23:
                BitSet bitSet = new BitSet();
                c0456pd.a();
                JsonToken jsonTokenT6 = c0456pd.T();
                int i8 = 0;
                while (jsonTokenT6 != JsonToken.c) {
                    int iOrdinal4 = jsonTokenT6.ordinal();
                    if (iOrdinal4 == 5 || iOrdinal4 == 6) {
                        int iL2 = c0456pd.L();
                        if (iL2 == 0) {
                            zJ = false;
                        } else {
                            if (iL2 != 1) {
                                StringBuilder sbL = AbstractC0517rj.l(iL2, "Invalid bitset value ", ", expected 0 or 1; at path ");
                                sbL.append(c0456pd.F());
                                throw new JsonSyntaxException(sbL.toString());
                            }
                            zJ = true;
                        }
                    } else {
                        if (iOrdinal4 != 7) {
                            throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenT6 + "; at path " + c0456pd.D());
                        }
                        zJ = c0456pd.J();
                    }
                    if (zJ) {
                        bitSet.set(i8);
                    }
                    i8++;
                    jsonTokenT6 = c0456pd.T();
                }
                c0456pd.A();
                return bitSet;
            case 24:
                JsonToken jsonTokenT7 = c0456pd.T();
                if (jsonTokenT7 != JsonToken.j) {
                    return jsonTokenT7 == JsonToken.g ? Boolean.valueOf(Boolean.parseBoolean(c0456pd.R())) : Boolean.valueOf(c0456pd.J());
                }
                c0456pd.P();
                return null;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                if (c0456pd.T() != JsonToken.j) {
                    return Boolean.valueOf(c0456pd.R());
                }
                c0456pd.P();
                return null;
            case 26:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                try {
                    int iL3 = c0456pd.L();
                    if (iL3 <= 255 && iL3 >= -128) {
                        return Byte.valueOf((byte) iL3);
                    }
                    StringBuilder sbL2 = AbstractC0517rj.l(iL3, "Lossy conversion from ", " to byte; at path ");
                    sbL2.append(c0456pd.F());
                    throw new JsonSyntaxException(sbL2.toString());
                } catch (NumberFormatException e8) {
                    throw new JsonSyntaxException(e8);
                }
            case 27:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                try {
                    int iL4 = c0456pd.L();
                    if (iL4 <= 65535 && iL4 >= -32768) {
                        return Short.valueOf((short) iL4);
                    }
                    StringBuilder sbL3 = AbstractC0517rj.l(iL4, "Lossy conversion from ", " to short; at path ");
                    sbL3.append(c0456pd.F());
                    throw new JsonSyntaxException(sbL3.toString());
                } catch (NumberFormatException e9) {
                    throw new JsonSyntaxException(e9);
                }
            default:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                try {
                    return Integer.valueOf(c0456pd.L());
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException(e10);
                }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                c0595ud.J((Number) obj);
                return;
            case 1:
                Number number = (Number) obj;
                if (number == null) {
                    c0595ud.E();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                Tb.a(dDoubleValue);
                c0595ud.H(dDoubleValue);
                return;
            case 2:
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    c0595ud.E();
                    return;
                }
                float fFloatValue = numberValueOf.floatValue();
                Tb.a(fFloatValue);
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(fFloatValue);
                }
                c0595ud.J(numberValueOf);
                return;
            case 3:
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                c0595ud.b();
                int length = atomicIntegerArray.length();
                for (int i = 0; i < length; i++) {
                    c0595ud.I(atomicIntegerArray.get(i));
                }
                c0595ud.A();
                return;
            case 4:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    c0595ud.E();
                    return;
                } else {
                    c0595ud.I(number2.longValue());
                    return;
                }
            case 5:
                Number numberValueOf2 = (Number) obj;
                if (numberValueOf2 == null) {
                    c0595ud.E();
                    return;
                }
                if (!(numberValueOf2 instanceof Float)) {
                    numberValueOf2 = Float.valueOf(numberValueOf2.floatValue());
                }
                c0595ud.J(numberValueOf2);
                return;
            case 6:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    c0595ud.E();
                    return;
                } else {
                    c0595ud.H(number3.doubleValue());
                    return;
                }
            case 7:
                Character ch = (Character) obj;
                c0595ud.K(ch == null ? null : String.valueOf(ch));
                return;
            case 8:
                c0595ud.K((String) obj);
                return;
            case 9:
                c0595ud.J((BigDecimal) obj);
                return;
            case 10:
                c0595ud.J((BigInteger) obj);
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                c0595ud.J((LazilyParsedNumber) obj);
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                StringBuilder sb = (StringBuilder) obj;
                c0595ud.K(sb == null ? null : sb.toString());
                return;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 14:
                StringBuffer stringBuffer = (StringBuffer) obj;
                c0595ud.K(stringBuffer == null ? null : stringBuffer.toString());
                return;
            case 15:
                URL url = (URL) obj;
                c0595ud.K(url == null ? null : url.toExternalForm());
                return;
            case 16:
                URI uri = (URI) obj;
                c0595ud.K(uri == null ? null : uri.toASCIIString());
                return;
            case 17:
                InetAddress inetAddress = (InetAddress) obj;
                c0595ud.K(inetAddress == null ? null : inetAddress.getHostAddress());
                return;
            case 18:
                UUID uuid = (UUID) obj;
                c0595ud.K(uuid == null ? null : uuid.toString());
                return;
            case 19:
                c0595ud.K(((Currency) obj).getCurrencyCode());
                return;
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    c0595ud.E();
                    return;
                }
                c0595ud.m();
                c0595ud.C("year");
                c0595ud.I(calendar.get(1));
                c0595ud.C("month");
                c0595ud.I(calendar.get(2));
                c0595ud.C("dayOfMonth");
                c0595ud.I(calendar.get(5));
                c0595ud.C("hourOfDay");
                c0595ud.I(calendar.get(11));
                c0595ud.C("minute");
                c0595ud.I(calendar.get(12));
                c0595ud.C("second");
                c0595ud.I(calendar.get(13));
                c0595ud.B();
                return;
            case 21:
                Locale locale = (Locale) obj;
                c0595ud.K(locale == null ? null : locale.toString());
                return;
            case 22:
                d((AbstractC0344ld) obj, c0595ud);
                return;
            case 23:
                BitSet bitSet = (BitSet) obj;
                c0595ud.b();
                int length2 = bitSet.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    c0595ud.I(bitSet.get(i2) ? 1L : 0L);
                }
                c0595ud.A();
                return;
            case 24:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    c0595ud.E();
                    return;
                }
                c0595ud.M();
                c0595ud.a();
                c0595ud.b.write(bool.booleanValue() ? "true" : "false");
                return;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                Boolean bool2 = (Boolean) obj;
                c0595ud.K(bool2 == null ? "null" : bool2.toString());
                return;
            case 26:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    c0595ud.E();
                    return;
                } else {
                    c0595ud.I(number4.byteValue());
                    return;
                }
            case 27:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    c0595ud.E();
                    return;
                } else {
                    c0595ud.I(number5.shortValue());
                    return;
                }
            default:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    c0595ud.E();
                    return;
                } else {
                    c0595ud.I(number6.intValue());
                    return;
                }
        }
    }
}
