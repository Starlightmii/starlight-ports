package org.apache.commons.compress.harmony.unpack200;

import defpackage.a9;
import defpackage.k3;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class SegmentConstantPool {
    public static final int ALL = 0;
    public static final int CP_CLASS = 7;
    public static final int CP_DESCR = 9;
    public static final int CP_DOUBLE = 5;
    public static final int CP_FIELD = 10;
    public static final int CP_FLOAT = 3;
    public static final int CP_IMETHOD = 12;
    public static final int CP_INT = 2;
    public static final int CP_LONG = 4;
    public static final int CP_METHOD = 11;
    public static final int CP_STRING = 6;
    protected static final String INITSTRING = "<init>";
    protected static final String REGEX_MATCH_ALL = ".*";
    protected static final String REGEX_MATCH_INIT = "^<init>.*";
    public static final int SIGNATURE = 8;
    public static final int UTF_8 = 1;
    private final SegmentConstantPoolArrayCache arrayCache = new SegmentConstantPoolArrayCache();
    private final CpBands bands;

    public SegmentConstantPool(CpBands cpBands) {
        this.bands = cpBands;
    }

    public static boolean regexMatches(String str, String str2) {
        if (REGEX_MATCH_ALL.equals(str)) {
            return true;
        }
        if (REGEX_MATCH_INIT.equals(str)) {
            if (str2.length() < 6) {
                return false;
            }
            return INITSTRING.equals(str2.substring(0, 6));
        }
        throw new Error("regex trying to match a pattern I don't know: " + str);
    }

    public ConstantPoolEntry getClassPoolEntry(String str) {
        int iMatchSpecificPoolEntryIndex = matchSpecificPoolEntryIndex(this.bands.getCpClass(), str, 0);
        if (iMatchSpecificPoolEntryIndex == -1) {
            return null;
        }
        try {
            return getConstantPoolEntry(7, iMatchSpecificPoolEntryIndex);
        } catch (Pack200Exception unused) {
            k3.A("Error getting class pool entry");
            return null;
        }
    }

    public ConstantPoolEntry getClassSpecificPoolEntry(int i, long j, String str) {
        String[] cpFieldClass;
        int i2 = (int) j;
        switch (i) {
            case 10:
                cpFieldClass = this.bands.getCpFieldClass();
                break;
            case 11:
                cpFieldClass = this.bands.getCpMethodClass();
                break;
            case 12:
                cpFieldClass = this.bands.getCpIMethodClass();
                break;
            default:
                k3.A(a9.a(i, "Don't know how to handle "));
                return null;
        }
        return getConstantPoolEntry(i, matchSpecificPoolEntryIndex(cpFieldClass, str, i2));
    }

    public ConstantPoolEntry getConstantPoolEntry(int i, long j) throws Pack200Exception {
        int i2 = (int) j;
        if (i2 == -1) {
            return null;
        }
        if (i2 < 0) {
            throw new Pack200Exception("Cannot have a negative range");
        }
        switch (i) {
            case 1:
                return this.bands.cpUTF8Value(i2);
            case 2:
                return this.bands.cpIntegerValue(i2);
            case 3:
                return this.bands.cpFloatValue(i2);
            case 4:
                return this.bands.cpLongValue(i2);
            case 5:
                return this.bands.cpDoubleValue(i2);
            case 6:
                return this.bands.cpStringValue(i2);
            case 7:
                return this.bands.cpClassValue(i2);
            case 8:
                k3.A("I don't know what to do with signatures yet");
                return null;
            case 9:
                k3.A("I don't know what to do with descriptors yet");
                return null;
            case 10:
                return this.bands.cpFieldValue(i2);
            case 11:
                return this.bands.cpMethodValue(i2);
            case 12:
                return this.bands.cpIMethodValue(i2);
            default:
                k3.A("Get value incomplete");
                return null;
        }
    }

    public ConstantPoolEntry getInitMethodPoolEntry(int i, long j, String str) {
        if (i == 11) {
            return getConstantPoolEntry(i, matchSpecificPoolEntryIndex(this.bands.getCpMethodClass(), this.bands.getCpMethodDescriptor(), str, REGEX_MATCH_INIT, (int) j));
        }
        k3.A("Nothing but CP_METHOD can be an <init>");
        return null;
    }

    public ClassFileEntry getValue(int i, long j) throws Pack200Exception {
        int i2 = (int) j;
        if (i2 == -1) {
            return null;
        }
        if (i2 < 0) {
            throw new Pack200Exception("Cannot have a negative range");
        }
        switch (i) {
            case 1:
                return this.bands.cpUTF8Value(i2);
            case 2:
                return this.bands.cpIntegerValue(i2);
            case 3:
                return this.bands.cpFloatValue(i2);
            case 4:
                return this.bands.cpLongValue(i2);
            case 5:
                return this.bands.cpDoubleValue(i2);
            case 6:
                return this.bands.cpStringValue(i2);
            case 7:
                return this.bands.cpClassValue(i2);
            case 8:
                return this.bands.cpSignatureValue(i2);
            case 9:
                return this.bands.cpNameAndTypeValue(i2);
            default:
                k3.A(a9.a(i, "Tried to get a value I don't know about: "));
                return null;
        }
    }

    public int matchSpecificPoolEntryIndex(String[] strArr, String[] strArr2, String str, String str2, int i) {
        List<Integer> listIndexesForArrayKey = this.arrayCache.indexesForArrayKey(strArr, str);
        if (listIndexesForArrayKey.isEmpty()) {
            return -1;
        }
        Iterator<Integer> it = listIndexesForArrayKey.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (regexMatches(str2, strArr2[iIntValue]) && (i2 = i2 + 1) == i) {
                return iIntValue;
            }
        }
        return -1;
    }

    public int matchSpecificPoolEntryIndex(String[] strArr, String str, int i) {
        return matchSpecificPoolEntryIndex(strArr, strArr, str, REGEX_MATCH_ALL, i);
    }
}
