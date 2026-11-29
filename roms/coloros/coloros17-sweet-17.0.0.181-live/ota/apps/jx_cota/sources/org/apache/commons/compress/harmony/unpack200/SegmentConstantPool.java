package org.apache.commons.compress.harmony.unpack200;

import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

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
        if (!REGEX_MATCH_INIT.equals(str)) {
            throw new Error(okio.a.k("regex trying to match a pattern I don't know: ", str));
        }
        if (str2.length() < 6) {
            return false;
        }
        return INITSTRING.equals(str2.substring(0, 6));
    }

    public ConstantPoolEntry getClassPoolEntry(String str) {
        int iMatchSpecificPoolEntryIndex = matchSpecificPoolEntryIndex(this.bands.getCpClass(), str, 0);
        if (iMatchSpecificPoolEntryIndex == -1) {
            return null;
        }
        try {
            return getConstantPoolEntry(7, iMatchSpecificPoolEntryIndex);
        } catch (Pack200Exception unused) {
            throw new Error("Error getting class pool entry");
        }
    }

    public ConstantPoolEntry getClassSpecificPoolEntry(int i7, long j, String str) {
        String[] cpFieldClass;
        int i10 = (int) j;
        switch (i7) {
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
                throw new Error(okio.a.f(i7, "Don't know how to handle "));
        }
        return getConstantPoolEntry(i7, matchSpecificPoolEntryIndex(cpFieldClass, str, i10));
    }

    public ConstantPoolEntry getConstantPoolEntry(int i7, long j) throws Pack200Exception {
        int i10 = (int) j;
        if (i10 == -1) {
            return null;
        }
        if (i10 < 0) {
            throw new Pack200Exception("Cannot have a negative range");
        }
        switch (i7) {
            case 1:
                return this.bands.cpUTF8Value(i10);
            case 2:
                return this.bands.cpIntegerValue(i10);
            case 3:
                return this.bands.cpFloatValue(i10);
            case 4:
                return this.bands.cpLongValue(i10);
            case 5:
                return this.bands.cpDoubleValue(i10);
            case 6:
                return this.bands.cpStringValue(i10);
            case 7:
                return this.bands.cpClassValue(i10);
            case 8:
                throw new Error("I don't know what to do with signatures yet");
            case 9:
                throw new Error("I don't know what to do with descriptors yet");
            case 10:
                return this.bands.cpFieldValue(i10);
            case 11:
                return this.bands.cpMethodValue(i10);
            case 12:
                return this.bands.cpIMethodValue(i10);
            default:
                throw new Error("Get value incomplete");
        }
    }

    public ConstantPoolEntry getInitMethodPoolEntry(int i7, long j, String str) {
        if (i7 == 11) {
            return getConstantPoolEntry(i7, matchSpecificPoolEntryIndex(this.bands.getCpMethodClass(), this.bands.getCpMethodDescriptor(), str, REGEX_MATCH_INIT, (int) j));
        }
        throw new Error("Nothing but CP_METHOD can be an <init>");
    }

    public ClassFileEntry getValue(int i7, long j) throws Pack200Exception {
        int i10 = (int) j;
        if (i10 == -1) {
            return null;
        }
        if (i10 < 0) {
            throw new Pack200Exception("Cannot have a negative range");
        }
        switch (i7) {
            case 1:
                return this.bands.cpUTF8Value(i10);
            case 2:
                return this.bands.cpIntegerValue(i10);
            case 3:
                return this.bands.cpFloatValue(i10);
            case 4:
                return this.bands.cpLongValue(i10);
            case 5:
                return this.bands.cpDoubleValue(i10);
            case 6:
                return this.bands.cpStringValue(i10);
            case 7:
                return this.bands.cpClassValue(i10);
            case 8:
                return this.bands.cpSignatureValue(i10);
            case 9:
                return this.bands.cpNameAndTypeValue(i10);
            default:
                throw new Error(okio.a.f(i7, "Tried to get a value I don't know about: "));
        }
    }

    public int matchSpecificPoolEntryIndex(String[] strArr, String str, int i7) {
        return matchSpecificPoolEntryIndex(strArr, strArr, str, REGEX_MATCH_ALL, i7);
    }

    public int matchSpecificPoolEntryIndex(String[] strArr, String[] strArr2, String str, String str2, int i7) {
        List<Integer> listIndexesForArrayKey = this.arrayCache.indexesForArrayKey(strArr, str);
        if (listIndexesForArrayKey.isEmpty()) {
            return -1;
        }
        Iterator<Integer> it = listIndexesForArrayKey.iterator();
        int i10 = -1;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (regexMatches(str2, strArr2[iIntValue]) && (i10 = i10 + 1) == i7) {
                return iIntValue;
            }
        }
        return -1;
    }
}
