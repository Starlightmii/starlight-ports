package org.apache.commons.compress.harmony.pack200;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.HttpUrl;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.apache.commons.io.IOUtils;
import org.objectweb.asm.Type;

/* JADX INFO: loaded from: classes.dex */
public class CpBands extends BandSet {
    private final Set<CPClass> cp_Class;
    private final Set<CPNameAndType> cp_Descr;
    private final Set<CPDouble> cp_Double;
    private final Set<CPMethodOrField> cp_Field;
    private final Set<CPFloat> cp_Float;
    private final Set<CPMethodOrField> cp_Imethod;
    private final Set<CPInt> cp_Int;
    private final Set<CPLong> cp_Long;
    private final Set<CPMethodOrField> cp_Method;
    private final Set<CPSignature> cp_Signature;
    private final Set<CPString> cp_String;
    private final Set<CPUTF8> cp_Utf8;
    private final Set<String> defaultAttributeNames;
    private final Map<Object, CPConstant<?>> objectsToCPConstant;
    private final Segment segment;
    private final Map<String, CPClass> stringsToCpClass;
    private final Map<String, CPMethodOrField> stringsToCpField;
    private final Map<String, CPMethodOrField> stringsToCpIMethod;
    private final Map<String, CPMethodOrField> stringsToCpMethod;
    private final Map<String, CPNameAndType> stringsToCpNameAndType;
    private final Map<String, CPSignature> stringsToCpSignature;
    private final Map<String, CPUTF8> stringsToCpUtf8;

    public CpBands(Segment segment, int i7) {
        super(i7, segment.getSegmentHeader());
        HashSet hashSet = new HashSet();
        this.defaultAttributeNames = hashSet;
        this.cp_Utf8 = new TreeSet();
        this.cp_Int = new TreeSet();
        this.cp_Float = new TreeSet();
        this.cp_Long = new TreeSet();
        this.cp_Double = new TreeSet();
        this.cp_String = new TreeSet();
        this.cp_Class = new TreeSet();
        this.cp_Signature = new TreeSet();
        this.cp_Descr = new TreeSet();
        this.cp_Field = new TreeSet();
        this.cp_Method = new TreeSet();
        this.cp_Imethod = new TreeSet();
        this.stringsToCpUtf8 = new HashMap();
        this.stringsToCpNameAndType = new HashMap();
        this.stringsToCpClass = new HashMap();
        this.stringsToCpSignature = new HashMap();
        this.stringsToCpMethod = new HashMap();
        this.stringsToCpField = new HashMap();
        this.stringsToCpIMethod = new HashMap();
        this.objectsToCPConstant = new HashMap();
        this.segment = segment;
        hashSet.add(AttributeLayout.ATTRIBUTE_ANNOTATION_DEFAULT);
        hashSet.add(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS);
        hashSet.add(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS);
        hashSet.add(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS);
        hashSet.add(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS);
        hashSet.add(AttributeLayout.ATTRIBUTE_CODE);
        hashSet.add(AttributeLayout.ATTRIBUTE_LINE_NUMBER_TABLE);
        hashSet.add(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TABLE);
        hashSet.add(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TYPE_TABLE);
        hashSet.add(AttributeLayout.ATTRIBUTE_CONSTANT_VALUE);
        hashSet.add(AttributeLayout.ATTRIBUTE_DEPRECATED);
        hashSet.add(AttributeLayout.ATTRIBUTE_ENCLOSING_METHOD);
        hashSet.add(AttributeLayout.ATTRIBUTE_EXCEPTIONS);
        hashSet.add(AttributeLayout.ATTRIBUTE_INNER_CLASSES);
        hashSet.add(AttributeLayout.ATTRIBUTE_SIGNATURE);
        hashSet.add(AttributeLayout.ATTRIBUTE_SOURCE_FILE);
    }

    private void addCharacters(List<Character> list, char[] cArr) {
        for (char c5 : cArr) {
            list.add(Character.valueOf(c5));
        }
    }

    private void addIndices() {
        Iterator it = Arrays.asList(this.cp_Utf8, this.cp_Int, this.cp_Float, this.cp_Long, this.cp_Double, this.cp_String, this.cp_Class, this.cp_Signature, this.cp_Descr, this.cp_Field, this.cp_Method, this.cp_Imethod).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Set) it.next()).iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                ((ConstantPoolEntry) it2.next()).setIndex(i7);
                i7++;
            }
        }
        HashMap map = new HashMap();
        this.cp_Field.forEach(new org.apache.commons.compress.archivers.d(4, map));
        map.clear();
        this.cp_Method.forEach(new org.apache.commons.compress.archivers.b(2, map, new HashMap()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addIndices$0(Map map, CPMethodOrField cPMethodOrField) {
        CPClass className = cPMethodOrField.getClassName();
        Integer num = (Integer) map.get(className);
        if (num == null) {
            map.put(className, 1);
            cPMethodOrField.setIndexInClass(0);
        } else {
            int iIntValue = num.intValue();
            cPMethodOrField.setIndexInClass(iIntValue);
            map.put(className, Integer.valueOf(iIntValue + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addIndices$1(Map map, Map map2, CPMethodOrField cPMethodOrField) {
        CPClass className = cPMethodOrField.getClassName();
        Integer num = (Integer) map.get(className);
        if (num == null) {
            map.put(className, 1);
            cPMethodOrField.setIndexInClass(0);
        } else {
            int iIntValue = num.intValue();
            cPMethodOrField.setIndexInClass(iIntValue);
            map.put(className, Integer.valueOf(iIntValue + 1));
        }
        if (cPMethodOrField.getDesc().getName().equals("<init>")) {
            Integer num2 = (Integer) map2.get(className);
            if (num2 == null) {
                map2.put(className, 1);
                cPMethodOrField.setIndexInClassForConstructor(0);
            } else {
                int iIntValue2 = num2.intValue();
                cPMethodOrField.setIndexInClassForConstructor(iIntValue2);
                map2.put(className, Integer.valueOf(iIntValue2 + 1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSignaturesFromCpUTF8$2(CPSignature cPSignature) {
        String underlyingString = cPSignature.getUnderlyingString();
        if (underlyingString.equals(cPSignature.getSignatureForm().getUnderlyingString())) {
            return;
        }
        removeCpUtf8(underlyingString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$writeCpSignature$3(List list, int i7) {
        return ((CPClass) list.get(i7)).getIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$writeCpUtf8$4(List list, int i7) {
        return ((Character) list.get(i7)).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$writeCpUtf8$5(List list, int i7) {
        return ((Character) list.remove(0)).charValue();
    }

    private void removeCpUtf8(String str) {
        CPUTF8 cputf8 = this.stringsToCpUtf8.get(str);
        if (cputf8 == null || this.stringsToCpClass.get(str) != null) {
            return;
        }
        this.stringsToCpUtf8.remove(str);
        this.cp_Utf8.remove(cputf8);
    }

    private void removeSignaturesFromCpUTF8() {
        this.cp_Signature.forEach(new org.apache.commons.compress.archivers.d(3, this));
    }

    private void writeCpClass(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Class.size() + " Class entries...");
        int size = this.cp_Class.size();
        int[] iArr = new int[size];
        Iterator<CPClass> it = this.cp_Class.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = it.next().getIndexInCpUtf8();
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cpClass", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpClass[", size, "]");
    }

    private void writeCpDescr(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Descr.size() + " Descriptor entries...");
        int size = this.cp_Descr.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Descr.size();
        int[] iArr2 = new int[size2];
        int i7 = 0;
        for (CPNameAndType cPNameAndType : this.cp_Descr) {
            iArr[i7] = cPNameAndType.getNameIndex();
            iArr2[i7] = cPNameAndType.getTypeIndex();
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Descr_Name", iArr, Codec.DELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Descr_Name[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Descr_Type", iArr2, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Descr_Type[", size2, "]");
    }

    private void writeCpDouble(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Double.size() + " Double entries...");
        int size = this.cp_Double.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Double.size();
        int[] iArr2 = new int[size2];
        Iterator<CPDouble> it = this.cp_Double.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            long jDoubleToLongBits = Double.doubleToLongBits(it.next().getDouble());
            iArr[i7] = (int) (jDoubleToLongBits >> 32);
            iArr2[i7] = (int) jDoubleToLongBits;
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Double_hi", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Double_hi[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Double_lo", iArr2, Codec.DELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Double_lo[", size2, "]");
    }

    private void writeCpFloat(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Float.size() + " Float entries...");
        int size = this.cp_Float.size();
        int[] iArr = new int[size];
        Iterator<CPFloat> it = this.cp_Float.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = Float.floatToIntBits(it.next().getFloat());
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Float", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Float[", size, "]");
    }

    private void writeCpInt(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Int.size() + " Integer entries...");
        int size = this.cp_Int.size();
        int[] iArr = new int[size];
        Iterator<CPInt> it = this.cp_Int.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = it.next().getInt();
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Int", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Int[", size, "]");
    }

    private void writeCpLong(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Long.size() + " Long entries...");
        int size = this.cp_Long.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Long.size();
        int[] iArr2 = new int[size2];
        Iterator<CPLong> it = this.cp_Long.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            long j = it.next().getLong();
            iArr[i7] = (int) (j >> 32);
            iArr2[i7] = (int) j;
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Long_hi", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Long_hi[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Long_lo", iArr2, Codec.DELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Long_lo[", size2, "]");
    }

    private void writeCpMethodOrField(Set<CPMethodOrField> set, OutputStream outputStream, String str) {
        PackingUtils.log("Writing " + set.size() + " Method and Field entries...");
        int size = set.size();
        int[] iArr = new int[size];
        int size2 = set.size();
        int[] iArr2 = new int[size2];
        int i7 = 0;
        for (CPMethodOrField cPMethodOrField : set) {
            iArr[i7] = cPMethodOrField.getClassIndex();
            iArr2[i7] = cPMethodOrField.getDescIndex();
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt(a0.c.n(str, "_class"), iArr, Codec.DELTA5);
        StringBuilder sbN = okio.a.n(outputStream, bArrEncodeBandInt, "Wrote ");
        a0.c.z(sbN, bArrEncodeBandInt.length, " bytes from ", str, "_class[");
        sbN.append(size);
        sbN.append("]");
        PackingUtils.log(sbN.toString());
        byte[] bArrEncodeBandInt2 = encodeBandInt(str + "_desc", iArr2, Codec.UDELTA5);
        StringBuilder sbN2 = okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote ");
        a0.c.z(sbN2, bArrEncodeBandInt2.length, " bytes from ", str, "_desc[");
        okio.a.q(sbN2, size2, "]");
    }

    private void writeCpSignature(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Signature.size() + " Signature entries...");
        int size = this.cp_Signature.size();
        int[] iArr = new int[size];
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (CPSignature cPSignature : this.cp_Signature) {
            arrayList.addAll(cPSignature.getClasses());
            iArr[i7] = cPSignature.getIndexInCpUtf8();
            i7++;
        }
        int size2 = arrayList.size();
        int[] iArr2 = new int[size2];
        Arrays.setAll(iArr2, new k(arrayList, 0));
        byte[] bArrEncodeBandInt = encodeBandInt("cpSignatureForm", iArr, Codec.DELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpSignatureForm[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cpSignatureClasses", iArr2, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cpSignatureClasses[", size2, "]");
    }

    private void writeCpString(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_String.size() + " String entries...");
        int size = this.cp_String.size();
        int[] iArr = new int[size];
        Iterator<CPString> it = this.cp_String.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = it.next().getIndexInCpUtf8();
            i7++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cpString", iArr, Codec.UDELTA5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpString[", size, "]");
    }

    private void writeCpUtf8(OutputStream outputStream) {
        Object[] objArr;
        PackingUtils.log("Writing " + this.cp_Utf8.size() + " UTF8 entries...");
        int i7 = 2;
        int size = this.cp_Utf8.size() - 2;
        int[] iArr = new int[size];
        int size2 = this.cp_Utf8.size() - 1;
        int[] iArr2 = new int[size2];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] array = this.cp_Utf8.toArray();
        String underlyingString = ((CPUTF8) array[1]).getUnderlyingString();
        int i10 = 0;
        iArr2[0] = underlyingString.length();
        addCharacters(arrayList, underlyingString.toCharArray());
        while (i7 < array.length) {
            int i11 = i7 - 1;
            char[] charArray = ((CPUTF8) array[i11]).getUnderlyingString().toCharArray();
            String underlyingString2 = ((CPUTF8) array[i7]).getUnderlyingString();
            char[] charArray2 = underlyingString2.toCharArray();
            int i12 = i7;
            int i13 = i10;
            while (true) {
                if (i10 >= charArray.length) {
                    objArr = array;
                    break;
                }
                objArr = array;
                if (charArray[i10] != charArray2[i10]) {
                    break;
                }
                i13++;
                i10++;
                array = objArr;
            }
            iArr[i12 - 2] = i13;
            char[] charArray3 = underlyingString2.substring(i13).toCharArray();
            if (charArray3.length > 1000) {
                iArr2[i11] = i13;
                arrayList2.add(Integer.valueOf(charArray3.length));
                addCharacters(arrayList3, charArray3);
            } else {
                iArr2[i11] = charArray3.length;
                addCharacters(arrayList, charArray3);
            }
            i7 = i12 + 1;
            i10 = i13;
            array = objArr;
        }
        int i14 = i10;
        int size3 = arrayList.size();
        int[] iArr3 = new int[size3];
        int size4 = arrayList2.size();
        int[] iArr4 = new int[size4];
        int size5 = arrayList2.size();
        int[][] iArr5 = new int[size5][];
        Arrays.setAll(iArr3, new k(arrayList, 1));
        for (int i15 = i14; i15 < size4; i15++) {
            int iIntValue = ((Integer) arrayList2.get(i15)).intValue();
            iArr4[i15] = iIntValue;
            int[] iArr6 = new int[iIntValue];
            iArr5[i15] = iArr6;
            Arrays.setAll(iArr6, new k(arrayList3, 2));
        }
        BHSDCodec bHSDCodec = Codec.DELTA5;
        byte[] bArrEncodeBandInt = encodeBandInt("cpUtf8Prefix", iArr, bHSDCodec);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpUtf8Prefix[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cpUtf8Suffix", iArr2, Codec.UNSIGNED5);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cpUtf8Suffix[", size2, "]");
        byte[] bArrEncodeBandInt3 = encodeBandInt("cpUtf8Chars", iArr3, Codec.CHAR3);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt3, "Wrote "), bArrEncodeBandInt3.length, " bytes from cpUtf8Chars[", size3, "]");
        byte[] bArrEncodeBandInt4 = encodeBandInt("cpUtf8BigSuffix", iArr4, bHSDCodec);
        okio.a.r(okio.a.n(outputStream, bArrEncodeBandInt4, "Wrote "), bArrEncodeBandInt4.length, " bytes from cpUtf8BigSuffix[", size4, "]");
        for (int i16 = i14; i16 < size5; i16++) {
            byte[] bArrEncodeBandInt5 = encodeBandInt(okio.a.f(i16, "cpUtf8BigChars "), iArr5[i16], Codec.DELTA5);
            StringBuilder sbN = okio.a.n(outputStream, bArrEncodeBandInt5, "Wrote ");
            okio.a.t(sbN, bArrEncodeBandInt5.length, " bytes from cpUtf8BigChars", i16, "[");
            sbN.append(iArr5[i16].length);
            sbN.append("]");
            PackingUtils.log(sbN.toString());
        }
    }

    public void addCPClass(String str) {
        getCPClass(str);
    }

    public void addCPUtf8(String str) {
        getCPUtf8(str);
    }

    public boolean existsCpClass(String str) {
        return this.stringsToCpClass.containsKey(str);
    }

    public void finaliseBands() {
        addCPUtf8("");
        removeSignaturesFromCpUTF8();
        addIndices();
        this.segmentHeader.setCp_Utf8_count(this.cp_Utf8.size());
        this.segmentHeader.setCp_Int_count(this.cp_Int.size());
        this.segmentHeader.setCp_Float_count(this.cp_Float.size());
        this.segmentHeader.setCp_Long_count(this.cp_Long.size());
        this.segmentHeader.setCp_Double_count(this.cp_Double.size());
        this.segmentHeader.setCp_String_count(this.cp_String.size());
        this.segmentHeader.setCp_Class_count(this.cp_Class.size());
        this.segmentHeader.setCp_Signature_count(this.cp_Signature.size());
        this.segmentHeader.setCp_Descr_count(this.cp_Descr.size());
        this.segmentHeader.setCp_Field_count(this.cp_Field.size());
        this.segmentHeader.setCp_Method_count(this.cp_Method.size());
        this.segmentHeader.setCp_Imethod_count(this.cp_Imethod.size());
    }

    public CPClass getCPClass(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('.', IOUtils.DIR_SEPARATOR_UNIX);
        CPClass cPClass = this.stringsToCpClass.get(strReplace);
        if (cPClass == null) {
            CPClass cPClass2 = new CPClass(getCPUtf8(strReplace));
            this.cp_Class.add(cPClass2);
            this.stringsToCpClass.put(strReplace, cPClass2);
            cPClass = cPClass2;
        }
        if (cPClass.isInnerClass()) {
            this.segment.getClassBands().currentClassReferencesInnerClass(cPClass);
        }
        return cPClass;
    }

    public CPMethodOrField getCPField(CPClass cPClass, String str, String str2) {
        String str3 = cPClass.toString() + ":" + str + ":" + str2;
        CPMethodOrField cPMethodOrField = this.stringsToCpField.get(str3);
        if (cPMethodOrField != null) {
            return cPMethodOrField;
        }
        CPMethodOrField cPMethodOrField2 = new CPMethodOrField(cPClass, getCPNameAndType(str, str2));
        this.cp_Field.add(cPMethodOrField2);
        this.stringsToCpField.put(str3, cPMethodOrField2);
        return cPMethodOrField2;
    }

    public CPMethodOrField getCPIMethod(CPClass cPClass, String str, String str2) {
        String str3 = cPClass.toString() + ":" + str + ":" + str2;
        CPMethodOrField cPMethodOrField = this.stringsToCpIMethod.get(str3);
        if (cPMethodOrField != null) {
            return cPMethodOrField;
        }
        CPMethodOrField cPMethodOrField2 = new CPMethodOrField(cPClass, getCPNameAndType(str, str2));
        this.cp_Imethod.add(cPMethodOrField2);
        this.stringsToCpIMethod.put(str3, cPMethodOrField2);
        return cPMethodOrField2;
    }

    public CPMethodOrField getCPMethod(CPClass cPClass, String str, String str2) {
        String str3 = cPClass.toString() + ":" + str + ":" + str2;
        CPMethodOrField cPMethodOrField = this.stringsToCpMethod.get(str3);
        if (cPMethodOrField != null) {
            return cPMethodOrField;
        }
        CPMethodOrField cPMethodOrField2 = new CPMethodOrField(cPClass, getCPNameAndType(str, str2));
        this.cp_Method.add(cPMethodOrField2);
        this.stringsToCpMethod.put(str3, cPMethodOrField2);
        return cPMethodOrField2;
    }

    public CPNameAndType getCPNameAndType(String str, String str2) {
        String str3 = str + ":" + str2;
        CPNameAndType cPNameAndType = this.stringsToCpNameAndType.get(str3);
        if (cPNameAndType != null) {
            return cPNameAndType;
        }
        CPNameAndType cPNameAndType2 = new CPNameAndType(getCPUtf8(str), getCPSignature(str2));
        this.stringsToCpNameAndType.put(str3, cPNameAndType2);
        this.cp_Descr.add(cPNameAndType2);
        return cPNameAndType2;
    }

    public CPSignature getCPSignature(String str) {
        CPUTF8 cPUtf8;
        CPClass cPClass;
        if (str == null) {
            return null;
        }
        CPSignature cPSignature = this.stringsToCpSignature.get(str);
        if (cPSignature != null) {
            return cPSignature;
        }
        ArrayList arrayList = new ArrayList();
        if (str.length() <= 1 || str.indexOf(76) == -1) {
            cPUtf8 = getCPUtf8(str);
        } else {
            ArrayList arrayList2 = new ArrayList();
            char[] charArray = str.toCharArray();
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            int i10 = 0;
            while (i10 < charArray.length) {
                sb.append(charArray[i10]);
                if (charArray[i10] == 'L') {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = i10 + 1; i11 < charArray.length; i11++) {
                        char c5 = charArray[i11];
                        if (!Character.isLetter(c5) && !Character.isDigit(c5) && c5 != '/' && c5 != '$' && c5 != '_') {
                            arrayList2.add(sb2.toString());
                            i10 = i11 - 1;
                            break;
                        }
                        sb2.append(c5);
                    }
                }
                i10++;
            }
            removeCpUtf8(str);
            int size = arrayList2.size();
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                String str2 = (String) obj;
                if (str2 != null) {
                    String strReplace = str2.replace('.', IOUtils.DIR_SEPARATOR_UNIX);
                    cPClass = this.stringsToCpClass.get(strReplace);
                    if (cPClass == null) {
                        CPClass cPClass2 = new CPClass(getCPUtf8(strReplace));
                        this.cp_Class.add(cPClass2);
                        this.stringsToCpClass.put(strReplace, cPClass2);
                        cPClass = cPClass2;
                    }
                } else {
                    cPClass = null;
                }
                arrayList.add(cPClass);
            }
            cPUtf8 = getCPUtf8(sb.toString());
        }
        CPSignature cPSignature2 = new CPSignature(str, cPUtf8, arrayList);
        this.cp_Signature.add(cPSignature2);
        this.stringsToCpSignature.put(str, cPSignature2);
        return cPSignature2;
    }

    public CPUTF8 getCPUtf8(String str) {
        if (str == null) {
            return null;
        }
        CPUTF8 cputf8 = this.stringsToCpUtf8.get(str);
        if (cputf8 != null) {
            return cputf8;
        }
        CPUTF8 cputf9 = new CPUTF8(str);
        this.cp_Utf8.add(cputf9);
        this.stringsToCpUtf8.put(str, cputf9);
        return cputf9;
    }

    public CPConstant<?> getConstant(Object obj) {
        CPConstant<?> cPClass = this.objectsToCPConstant.get(obj);
        if (cPClass == null) {
            if (obj instanceof Integer) {
                cPClass = new CPInt(((Integer) obj).intValue());
                this.cp_Int.add((CPInt) cPClass);
            } else if (obj instanceof Long) {
                cPClass = new CPLong(((Long) obj).longValue());
                this.cp_Long.add((CPLong) cPClass);
            } else if (obj instanceof Float) {
                cPClass = new CPFloat(((Float) obj).floatValue());
                this.cp_Float.add((CPFloat) cPClass);
            } else if (obj instanceof Double) {
                cPClass = new CPDouble(((Double) obj).doubleValue());
                this.cp_Double.add((CPDouble) cPClass);
            } else if (obj instanceof String) {
                cPClass = new CPString(getCPUtf8((String) obj));
                this.cp_String.add((CPString) cPClass);
            } else if (obj instanceof Type) {
                String className = ((Type) obj).getClassName();
                if (className.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                    String str = "[L" + className.substring(0, className.length() - 2);
                    while (str.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                        str = "[" + str.substring(0, str.length() - 2);
                    }
                    className = str.concat(";");
                }
                cPClass = getCPClass(className);
            }
            this.objectsToCPConstant.put(obj, cPClass);
        }
        return cPClass;
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) {
        PackingUtils.log("Writing constant pool bands...");
        writeCpUtf8(outputStream);
        writeCpInt(outputStream);
        writeCpFloat(outputStream);
        writeCpLong(outputStream);
        writeCpDouble(outputStream);
        writeCpString(outputStream);
        writeCpClass(outputStream);
        writeCpSignature(outputStream);
        writeCpDescr(outputStream);
        writeCpMethodOrField(this.cp_Field, outputStream, "cp_Field");
        writeCpMethodOrField(this.cp_Method, outputStream, "cp_Method");
        writeCpMethodOrField(this.cp_Imethod, outputStream, "cp_Imethod");
    }

    public CPMethodOrField getCPField(String str, String str2, String str3) {
        return getCPField(getCPClass(str), str2, str3);
    }

    public CPMethodOrField getCPIMethod(String str, String str2, String str3) {
        return getCPIMethod(getCPClass(str), str2, str3);
    }

    public CPMethodOrField getCPMethod(String str, String str2, String str3) {
        return getCPMethod(getCPClass(str), str2, str3);
    }
}
