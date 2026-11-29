package defpackage;

import com.heytap.msp.push.mode.ErrorCode;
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
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class r7 extends jf {
    public final /* synthetic */ int a;

    public /* synthetic */ r7(int i) {
        this.a = i;
    }

    public static p8 d(v8 v8Var, int i) {
        int iM = a9.m(i);
        if (iM == 5) {
            String strQ = v8Var.Q();
            u8 u8Var = new u8();
            Objects.requireNonNull(strQ);
            u8Var.a = strQ;
            return u8Var;
        }
        if (iM == 6) {
            y8 y8Var = new y8(v8Var.Q());
            u8 u8Var2 = new u8();
            u8Var2.a = y8Var;
            return u8Var2;
        }
        if (iM == 7) {
            Boolean boolValueOf = Boolean.valueOf(v8Var.I());
            u8 u8Var3 = new u8();
            u8Var3.a = boolValueOf;
            return u8Var3;
        }
        if (iM == 8) {
            v8Var.O();
            return r8.a;
        }
        k3.k("Unexpected token: ".concat(a9.n(i)));
        return null;
    }

    public static void e(w8 w8Var, p8 p8Var) {
        if (p8Var == null || (p8Var instanceof r8)) {
            w8Var.F();
            return;
        }
        if (p8Var instanceof u8) {
            u8 u8Var = (u8) p8Var;
            Serializable serializable = u8Var.a;
            if (serializable instanceof Number) {
                w8Var.K(u8Var.a());
                return;
            } else if (serializable instanceof Boolean) {
                w8Var.M(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(u8Var.b()));
                return;
            } else {
                w8Var.L(u8Var.b());
                return;
            }
        }
        boolean z = p8Var instanceof o8;
        if (z) {
            w8Var.y();
            if (!z) {
                k3.B(p8Var, "Not a JSON Array: ");
                return;
            }
            ArrayList arrayList = ((o8) p8Var).a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e(w8Var, (p8) obj);
            }
            w8Var.B();
            return;
        }
        boolean z2 = p8Var instanceof s8;
        if (!z2) {
            k3.j(p8Var.getClass(), "Couldn't write ");
            return;
        }
        w8Var.z();
        if (!z2) {
            k3.B(p8Var, "Not a JSON Object: ");
            return;
        }
        Iterator it = ((d9) ((s8) p8Var).a.entrySet()).iterator();
        while (((c9) it).hasNext()) {
            e9 e9VarB = ((c9) it).b();
            w8Var.D((String) e9VarB.getKey());
            e(w8Var, (p8) e9VarB.getValue());
        }
        w8Var.C();
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        p8 o8Var;
        p8 o8Var2;
        boolean zI;
        switch (this.a) {
            case 0:
                if (v8Var.S() != 9) {
                    return Double.valueOf(v8Var.J());
                }
                v8Var.O();
                return null;
            case 1:
                if (v8Var.S() != 9) {
                    return Float.valueOf((float) v8Var.J());
                }
                v8Var.O();
                return null;
            case 2:
                ArrayList arrayList = new ArrayList();
                v8Var.x();
                while (v8Var.F()) {
                    try {
                        arrayList.add(Integer.valueOf(v8Var.K()));
                    } catch (NumberFormatException e) {
                        throw new q8(e);
                    }
                }
                v8Var.B();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 3:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                try {
                    return Long.valueOf(v8Var.L());
                } catch (NumberFormatException e2) {
                    throw new q8(e2);
                }
            case 4:
                if (v8Var.S() != 9) {
                    return Float.valueOf((float) v8Var.J());
                }
                v8Var.O();
                return null;
            case 5:
                if (v8Var.S() != 9) {
                    return Double.valueOf(v8Var.J());
                }
                v8Var.O();
                return null;
            case 6:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ = v8Var.Q();
                if (strQ.length() == 1) {
                    return Character.valueOf(strQ.charAt(0));
                }
                k3.p("Expecting character, got: ", strQ, "; at ", v8Var.E(true));
                return null;
            case 7:
                int iS = v8Var.S();
                if (iS != 9) {
                    return iS == 8 ? Boolean.toString(v8Var.I()) : v8Var.Q();
                }
                v8Var.O();
                return null;
            case 8:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ2 = v8Var.Q();
                try {
                    return new BigDecimal(strQ2);
                } catch (NumberFormatException e3) {
                    k3.i(strQ2, "' as BigDecimal; at path ", v8Var.E(true), e3);
                    return null;
                }
            case 9:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ3 = v8Var.Q();
                try {
                    return new BigInteger(strQ3);
                } catch (NumberFormatException e4) {
                    k3.i(strQ3, "' as BigInteger; at path ", v8Var.E(true), e4);
                    return null;
                }
            case 10:
                if (v8Var.S() != 9) {
                    return new y8(v8Var.Q());
                }
                v8Var.O();
                return null;
            case 11:
                if (v8Var.S() != 9) {
                    return new StringBuilder(v8Var.Q());
                }
                v8Var.O();
                return null;
            case 12:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case ErrorCode.APP_CALL_LIMITED /* 13 */:
                if (v8Var.S() != 9) {
                    return new StringBuffer(v8Var.Q());
                }
                v8Var.O();
                return null;
            case ErrorCode.INVALID_APP_KEY /* 14 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ4 = v8Var.Q();
                if ("null".equals(strQ4)) {
                    return null;
                }
                return new URL(strQ4);
            case ErrorCode.MISSING_APP_KEY /* 15 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                try {
                    String strQ5 = v8Var.Q();
                    if ("null".equals(strQ5)) {
                        return null;
                    }
                    return new URI(strQ5);
                } catch (URISyntaxException e5) {
                    throw new q8(e5);
                }
            case 16:
                if (v8Var.S() != 9) {
                    return InetAddress.getByName(v8Var.Q());
                }
                v8Var.O();
                return null;
            case ErrorCode.MISSING_SIGNATURE /* 17 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ6 = v8Var.Q();
                try {
                    return UUID.fromString(strQ6);
                } catch (IllegalArgumentException e6) {
                    k3.i(strQ6, "' as UUID; at path ", v8Var.E(true), e6);
                    return null;
                }
            case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                String strQ7 = v8Var.Q();
                try {
                    return Currency.getInstance(strQ7);
                } catch (IllegalArgumentException e7) {
                    k3.i(strQ7, "' as Currency; at path ", v8Var.E(true), e7);
                    return null;
                }
            case ErrorCode.INVALID_TIMESTAMP /* 19 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                v8Var.y();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (v8Var.S() != 4) {
                    String strM = v8Var.M();
                    int iK = v8Var.K();
                    if ("year".equals(strM)) {
                        i2 = iK;
                    } else if ("month".equals(strM)) {
                        i3 = iK;
                    } else if ("dayOfMonth".equals(strM)) {
                        i4 = iK;
                    } else if ("hourOfDay".equals(strM)) {
                        i5 = iK;
                    } else if ("minute".equals(strM)) {
                        i6 = iK;
                    } else if ("second".equals(strM)) {
                        i7 = iK;
                    }
                }
                v8Var.C();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case ErrorCode.INVALID_METHOD /* 20 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(v8Var.Q(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case 21:
                int iS2 = v8Var.S();
                int iM = a9.m(iS2);
                if (iM == 0) {
                    v8Var.x();
                    o8Var = new o8();
                } else if (iM != 2) {
                    o8Var = null;
                } else {
                    v8Var.y();
                    o8Var = new s8();
                }
                if (o8Var == null) {
                    return d(v8Var, iS2);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (v8Var.F()) {
                        String strM2 = o8Var instanceof s8 ? v8Var.M() : null;
                        int iS3 = v8Var.S();
                        int iM2 = a9.m(iS3);
                        if (iM2 == 0) {
                            v8Var.x();
                            o8Var2 = new o8();
                        } else if (iM2 != 2) {
                            o8Var2 = null;
                        } else {
                            v8Var.y();
                            o8Var2 = new s8();
                        }
                        boolean z = o8Var2 != null;
                        if (o8Var2 == null) {
                            o8Var2 = d(v8Var, iS3);
                        }
                        if (o8Var instanceof o8) {
                            ((o8) o8Var).a.add(o8Var2);
                        } else {
                            ((s8) o8Var).a.put(strM2, o8Var2);
                        }
                        if (z) {
                            arrayDeque.addLast(o8Var);
                            o8Var = o8Var2;
                        }
                    } else {
                        if (o8Var instanceof o8) {
                            v8Var.B();
                        } else {
                            v8Var.C();
                        }
                        if (arrayDeque.isEmpty()) {
                            return o8Var;
                        }
                        o8Var = (p8) arrayDeque.removeLast();
                    }
                }
                break;
            case ErrorCode.MISSING_VERSION /* 22 */:
                BitSet bitSet = new BitSet();
                v8Var.x();
                int iS4 = v8Var.S();
                int i8 = 0;
                while (iS4 != 2) {
                    int iM3 = a9.m(iS4);
                    if (iM3 == 5 || iM3 == 6) {
                        int iK2 = v8Var.K();
                        if (iK2 == 0) {
                            zI = false;
                        } else {
                            if (iK2 != 1) {
                                StringBuilder sbH = a9.h("Invalid bitset value ", iK2, ", expected 0 or 1; at path ");
                                sbH.append(v8Var.E(true));
                                throw new q8(sbH.toString());
                            }
                            zI = true;
                        }
                    } else {
                        if (iM3 != 7) {
                            k3.p("Invalid bitset value type: ", a9.n(iS4), "; at path ", v8Var.E(false));
                            return null;
                        }
                        zI = v8Var.I();
                    }
                    if (zI) {
                        bitSet.set(i8);
                    }
                    i8++;
                    iS4 = v8Var.S();
                }
                v8Var.B();
                return bitSet;
            case ErrorCode.INVALID_VERSION /* 23 */:
                int iS5 = v8Var.S();
                if (iS5 != 9) {
                    return iS5 == 6 ? Boolean.valueOf(Boolean.parseBoolean(v8Var.Q())) : Boolean.valueOf(v8Var.I());
                }
                v8Var.O();
                return null;
            case ErrorCode.UNSUPPORTED_VERSION /* 24 */:
                if (v8Var.S() != 9) {
                    return Boolean.valueOf(v8Var.Q());
                }
                v8Var.O();
                return null;
            case ErrorCode.INVALID_ENCODING /* 25 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                try {
                    int iK3 = v8Var.K();
                    if (iK3 <= 255 && iK3 >= -128) {
                        return Byte.valueOf((byte) iK3);
                    }
                    StringBuilder sbH2 = a9.h("Lossy conversion from ", iK3, " to byte; at path ");
                    sbH2.append(v8Var.E(true));
                    throw new q8(sbH2.toString());
                } catch (NumberFormatException e8) {
                    throw new q8(e8);
                }
            case ErrorCode.IP_BLACK_LIST /* 26 */:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                try {
                    int iK4 = v8Var.K();
                    if (iK4 <= 65535 && iK4 >= -32768) {
                        return Short.valueOf((short) iK4);
                    }
                    StringBuilder sbH3 = a9.h("Lossy conversion from ", iK4, " to short; at path ");
                    sbH3.append(v8Var.E(true));
                    throw new q8(sbH3.toString());
                } catch (NumberFormatException e9) {
                    throw new q8(e9);
                }
            case 27:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                try {
                    return Integer.valueOf(v8Var.K());
                } catch (NumberFormatException e10) {
                    throw new q8(e10);
                }
            case 28:
                try {
                    return new AtomicInteger(v8Var.K());
                } catch (NumberFormatException e11) {
                    throw new q8(e11);
                }
            default:
                return new AtomicBoolean(v8Var.I());
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) throws IOException {
        int i = 0;
        switch (this.a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    w8Var.F();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                bc.a(dDoubleValue);
                w8Var.I(dDoubleValue);
                return;
            case 1:
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    w8Var.F();
                    return;
                }
                float fFloatValue = numberValueOf.floatValue();
                bc.a(fFloatValue);
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(fFloatValue);
                }
                w8Var.K(numberValueOf);
                return;
            case 2:
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                w8Var.y();
                int length = atomicIntegerArray.length();
                while (i < length) {
                    w8Var.J(atomicIntegerArray.get(i));
                    i++;
                }
                w8Var.B();
                return;
            case 3:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    w8Var.F();
                    return;
                } else {
                    w8Var.J(number2.longValue());
                    return;
                }
            case 4:
                Number numberValueOf2 = (Number) obj;
                if (numberValueOf2 == null) {
                    w8Var.F();
                    return;
                }
                if (!(numberValueOf2 instanceof Float)) {
                    numberValueOf2 = Float.valueOf(numberValueOf2.floatValue());
                }
                w8Var.K(numberValueOf2);
                return;
            case 5:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    w8Var.F();
                    return;
                } else {
                    w8Var.I(number3.doubleValue());
                    return;
                }
            case 6:
                Character ch = (Character) obj;
                w8Var.L(ch != null ? String.valueOf(ch) : null);
                return;
            case 7:
                w8Var.L((String) obj);
                return;
            case 8:
                w8Var.K((BigDecimal) obj);
                return;
            case 9:
                w8Var.K((BigInteger) obj);
                return;
            case 10:
                w8Var.K((y8) obj);
                return;
            case 11:
                StringBuilder sb = (StringBuilder) obj;
                w8Var.L(sb != null ? sb.toString() : null);
                return;
            case 12:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case ErrorCode.APP_CALL_LIMITED /* 13 */:
                StringBuffer stringBuffer = (StringBuffer) obj;
                w8Var.L(stringBuffer != null ? stringBuffer.toString() : null);
                return;
            case ErrorCode.INVALID_APP_KEY /* 14 */:
                URL url = (URL) obj;
                w8Var.L(url != null ? url.toExternalForm() : null);
                return;
            case ErrorCode.MISSING_APP_KEY /* 15 */:
                URI uri = (URI) obj;
                w8Var.L(uri != null ? uri.toASCIIString() : null);
                return;
            case 16:
                InetAddress inetAddress = (InetAddress) obj;
                w8Var.L(inetAddress != null ? inetAddress.getHostAddress() : null);
                return;
            case ErrorCode.MISSING_SIGNATURE /* 17 */:
                UUID uuid = (UUID) obj;
                w8Var.L(uuid != null ? uuid.toString() : null);
                return;
            case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                w8Var.L(((Currency) obj).getCurrencyCode());
                return;
            case ErrorCode.INVALID_TIMESTAMP /* 19 */:
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    w8Var.F();
                    return;
                }
                w8Var.z();
                w8Var.D("year");
                w8Var.J(calendar.get(1));
                w8Var.D("month");
                w8Var.J(calendar.get(2));
                w8Var.D("dayOfMonth");
                w8Var.J(calendar.get(5));
                w8Var.D("hourOfDay");
                w8Var.J(calendar.get(11));
                w8Var.D("minute");
                w8Var.J(calendar.get(12));
                w8Var.D("second");
                w8Var.J(calendar.get(13));
                w8Var.C();
                return;
            case ErrorCode.INVALID_METHOD /* 20 */:
                Locale locale = (Locale) obj;
                w8Var.L(locale != null ? locale.toString() : null);
                return;
            case 21:
                e(w8Var, (p8) obj);
                return;
            case ErrorCode.MISSING_VERSION /* 22 */:
                BitSet bitSet = (BitSet) obj;
                w8Var.y();
                int length2 = bitSet.length();
                while (i < length2) {
                    w8Var.J(bitSet.get(i) ? 1L : 0L);
                    i++;
                }
                w8Var.B();
                return;
            case ErrorCode.INVALID_VERSION /* 23 */:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    w8Var.F();
                    return;
                }
                w8Var.N();
                w8Var.x();
                w8Var.a.write(bool.booleanValue() ? "true" : "false");
                return;
            case ErrorCode.UNSUPPORTED_VERSION /* 24 */:
                Boolean bool2 = (Boolean) obj;
                w8Var.L(bool2 == null ? "null" : bool2.toString());
                return;
            case ErrorCode.INVALID_ENCODING /* 25 */:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    w8Var.F();
                    return;
                } else {
                    w8Var.J(number4.byteValue());
                    return;
                }
            case ErrorCode.IP_BLACK_LIST /* 26 */:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    w8Var.F();
                    return;
                } else {
                    w8Var.J(number5.shortValue());
                    return;
                }
            case 27:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    w8Var.F();
                    return;
                } else {
                    w8Var.J(number6.intValue());
                    return;
                }
            case 28:
                w8Var.J(((AtomicInteger) obj).get());
                return;
            default:
                w8Var.M(((AtomicBoolean) obj).get());
                return;
        }
    }
}
