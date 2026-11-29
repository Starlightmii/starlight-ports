package org.apache.commons.compress.harmony.pack200;

import defpackage.a9;
import defpackage.j4;
import defpackage.n3;
import defpackage.t5;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.objectweb.asm.Type;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    public CpBands(Segment segment, int i) {
        super(i, segment.getSegmentHeader());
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
        for (char c : cArr) {
            list.add(Character.valueOf(c));
        }
    }

    private void addIndices() {
        Iterator it = Arrays.asList(this.cp_Utf8, this.cp_Int, this.cp_Float, this.cp_Long, this.cp_Double, this.cp_String, this.cp_Class, this.cp_Signature, this.cp_Descr, this.cp_Field, this.cp_Method, this.cp_Imethod).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Set) it.next()).iterator();
            int i = 0;
            while (it2.hasNext()) {
                ((ConstantPoolEntry) it2.next()).setIndex(i);
                i++;
            }
        }
        HashMap map = new HashMap();
        Set<CPMethodOrField> set = this.cp_Field;
        j4 j4Var = new j4(3);
        j4Var.b = map;
        VarHandle.storeStoreFence();
        set.forEach(j4Var);
        map.clear();
        HashMap map2 = new HashMap();
        Set<CPMethodOrField> set2 = this.cp_Method;
        n3 n3Var = new n3(2);
        n3Var.b = map;
        n3Var.c = map2;
        VarHandle.storeStoreFence();
        set2.forEach(n3Var);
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
    public static /* synthetic */ int lambda$writeCpSignature$3(List list, int i) {
        return ((CPClass) list.get(i)).getIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$writeCpUtf8$4(List list, int i) {
        return ((Character) list.get(i)).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$writeCpUtf8$5(List list, int i) {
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
        Set<CPSignature> set = this.cp_Signature;
        j4 j4Var = new j4(2);
        j4Var.b = this;
        VarHandle.storeStoreFence();
        set.forEach(j4Var);
    }

    private void writeCpClass(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Class.size() + " Class entries...");
        int size = this.cp_Class.size();
        int[] iArr = new int[size];
        Iterator<CPClass> it = this.cp_Class.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().getIndexInCpUtf8();
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cpClass", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpClass[", size, "]");
    }

    private void writeCpDescr(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Descr.size() + " Descriptor entries...");
        int size = this.cp_Descr.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Descr.size();
        int[] iArr2 = new int[size2];
        int i = 0;
        for (CPNameAndType cPNameAndType : this.cp_Descr) {
            iArr[i] = cPNameAndType.getNameIndex();
            iArr2[i] = cPNameAndType.getTypeIndex();
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Descr_Name", iArr, Codec.DELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Descr_Name[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Descr_Type", iArr2, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Descr_Type[", size2, "]");
    }

    private void writeCpDouble(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Double.size() + " Double entries...");
        int size = this.cp_Double.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Double.size();
        int[] iArr2 = new int[size2];
        Iterator<CPDouble> it = this.cp_Double.iterator();
        int i = 0;
        while (it.hasNext()) {
            long jDoubleToLongBits = Double.doubleToLongBits(it.next().getDouble());
            iArr[i] = (int) (jDoubleToLongBits >> 32);
            iArr2[i] = (int) jDoubleToLongBits;
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Double_hi", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Double_hi[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Double_lo", iArr2, Codec.DELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Double_lo[", size2, "]");
    }

    private void writeCpFloat(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Float.size() + " Float entries...");
        int size = this.cp_Float.size();
        int[] iArr = new int[size];
        Iterator<CPFloat> it = this.cp_Float.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = Float.floatToIntBits(it.next().getFloat());
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Float", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Float[", size, "]");
    }

    private void writeCpInt(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Int.size() + " Integer entries...");
        int size = this.cp_Int.size();
        int[] iArr = new int[size];
        Iterator<CPInt> it = this.cp_Int.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().getInt();
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Int", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Int[", size, "]");
    }

    private void writeCpLong(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Long.size() + " Long entries...");
        int size = this.cp_Long.size();
        int[] iArr = new int[size];
        int size2 = this.cp_Long.size();
        int[] iArr2 = new int[size2];
        Iterator<CPLong> it = this.cp_Long.iterator();
        int i = 0;
        while (it.hasNext()) {
            long j = it.next().getLong();
            iArr[i] = (int) (j >> 32);
            iArr2[i] = (int) j;
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cp_Long_hi", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cp_Long_hi[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cp_Long_lo", iArr2, Codec.DELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cp_Long_lo[", size2, "]");
    }

    private void writeCpMethodOrField(Set<CPMethodOrField> set, OutputStream outputStream, String str) {
        PackingUtils.log("Writing " + set.size() + " Method and Field entries...");
        int size = set.size();
        int[] iArr = new int[size];
        int size2 = set.size();
        int[] iArr2 = new int[size2];
        int i = 0;
        for (CPMethodOrField cPMethodOrField : set) {
            iArr[i] = cPMethodOrField.getClassIndex();
            iArr2[i] = cPMethodOrField.getDescIndex();
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt(str + "_class", iArr, Codec.DELTA5);
        StringBuilder sbG = a9.g(outputStream, bArrEncodeBandInt, "Wrote ");
        a9.k(sbG, bArrEncodeBandInt.length, " bytes from ", str, "_class[");
        sbG.append(size);
        sbG.append("]");
        PackingUtils.log(sbG.toString());
        byte[] bArrEncodeBandInt2 = encodeBandInt(str + "_desc", iArr2, Codec.UDELTA5);
        StringBuilder sbG2 = a9.g(outputStream, bArrEncodeBandInt2, "Wrote ");
        a9.k(sbG2, bArrEncodeBandInt2.length, " bytes from ", str, "_desc[");
        a9.i(sbG2, size2, "]");
    }

    private void writeCpSignature(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Signature.size() + " Signature entries...");
        int size = this.cp_Signature.size();
        int[] iArr = new int[size];
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (CPSignature cPSignature : this.cp_Signature) {
            arrayList.addAll(cPSignature.getClasses());
            iArr[i2] = cPSignature.getIndexInCpUtf8();
            i2++;
        }
        int size2 = arrayList.size();
        int[] iArr2 = new int[size2];
        t5 t5Var = new t5(i);
        t5Var.b = arrayList;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr2, t5Var);
        byte[] bArrEncodeBandInt = encodeBandInt("cpSignatureForm", iArr, Codec.DELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpSignatureForm[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cpSignatureClasses", iArr2, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cpSignatureClasses[", size2, "]");
    }

    private void writeCpString(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_String.size() + " String entries...");
        int size = this.cp_String.size();
        int[] iArr = new int[size];
        Iterator<CPString> it = this.cp_String.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().getIndexInCpUtf8();
            i++;
        }
        byte[] bArrEncodeBandInt = encodeBandInt("cpString", iArr, Codec.UDELTA5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpString[", size, "]");
    }

    private void writeCpUtf8(OutputStream outputStream) {
        PackingUtils.log("Writing " + this.cp_Utf8.size() + " UTF8 entries...");
        int size = this.cp_Utf8.size() - 2;
        int[] iArr = new int[size];
        int size2 = this.cp_Utf8.size() - 1;
        int[] iArr2 = new int[size2];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] array = this.cp_Utf8.toArray();
        String underlyingString = ((CPUTF8) array[1]).getUnderlyingString();
        int i = 0;
        iArr2[0] = underlyingString.length();
        addCharacters(arrayList, underlyingString.toCharArray());
        int i2 = 2;
        while (i2 < array.length) {
            int i3 = i2 - 1;
            char[] charArray = ((CPUTF8) array[i3]).getUnderlyingString().toCharArray();
            int i4 = i;
            String underlyingString2 = ((CPUTF8) array[i2]).getUnderlyingString();
            char[] charArray2 = underlyingString2.toCharArray();
            Object[] objArr = array;
            int i5 = i4;
            int i6 = i5;
            while (i5 < charArray.length) {
                int i7 = i5;
                if (charArray[i5] != charArray2[i7]) {
                    break;
                }
                i6++;
                i5 = i7 + 1;
            }
            iArr[i2 - 2] = i6;
            char[] charArray3 = underlyingString2.substring(i6).toCharArray();
            if (charArray3.length > 1000) {
                iArr2[i3] = i4;
                arrayList2.add(Integer.valueOf(charArray3.length));
                addCharacters(arrayList3, charArray3);
            } else {
                iArr2[i3] = charArray3.length;
                addCharacters(arrayList, charArray3);
            }
            i2++;
            i = i4;
            array = objArr;
        }
        int i8 = i;
        int size3 = arrayList.size();
        int[] iArr3 = new int[size3];
        int size4 = arrayList2.size();
        int[] iArr4 = new int[size4];
        int size5 = arrayList2.size();
        int[][] iArr5 = new int[size5][];
        t5 t5Var = new t5(1);
        t5Var.b = arrayList;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr3, t5Var);
        for (int i9 = i8; i9 < size4; i9++) {
            int iIntValue = ((Integer) arrayList2.get(i9)).intValue();
            iArr4[i9] = iIntValue;
            int[] iArr6 = new int[iIntValue];
            iArr5[i9] = iArr6;
            t5 t5Var2 = new t5(2);
            t5Var2.b = arrayList3;
            VarHandle.storeStoreFence();
            Arrays.setAll(iArr6, t5Var2);
        }
        BHSDCodec bHSDCodec = Codec.DELTA5;
        byte[] bArrEncodeBandInt = encodeBandInt("cpUtf8Prefix", iArr, bHSDCodec);
        a9.j(a9.g(outputStream, bArrEncodeBandInt, "Wrote "), bArrEncodeBandInt.length, " bytes from cpUtf8Prefix[", size, "]");
        byte[] bArrEncodeBandInt2 = encodeBandInt("cpUtf8Suffix", iArr2, Codec.UNSIGNED5);
        a9.j(a9.g(outputStream, bArrEncodeBandInt2, "Wrote "), bArrEncodeBandInt2.length, " bytes from cpUtf8Suffix[", size2, "]");
        byte[] bArrEncodeBandInt3 = encodeBandInt("cpUtf8Chars", iArr3, Codec.CHAR3);
        a9.j(a9.g(outputStream, bArrEncodeBandInt3, "Wrote "), bArrEncodeBandInt3.length, " bytes from cpUtf8Chars[", size3, "]");
        byte[] bArrEncodeBandInt4 = encodeBandInt("cpUtf8BigSuffix", iArr4, bHSDCodec);
        a9.j(a9.g(outputStream, bArrEncodeBandInt4, "Wrote "), bArrEncodeBandInt4.length, " bytes from cpUtf8BigSuffix[", size4, "]");
        for (int i10 = i8; i10 < size5; i10++) {
            byte[] bArrEncodeBandInt5 = encodeBandInt(a9.a(i10, "cpUtf8BigChars "), iArr5[i10], Codec.DELTA5);
            StringBuilder sbG = a9.g(outputStream, bArrEncodeBandInt5, "Wrote ");
            sbG.append(bArrEncodeBandInt5.length);
            sbG.append(" bytes from cpUtf8BigChars");
            sbG.append(i10);
            sbG.append("[");
            sbG.append(iArr5[i10].length);
            sbG.append("]");
            PackingUtils.log(sbG.toString());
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
        String strReplace = str.replace('.', '/');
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
            int i = 0;
            int i2 = 0;
            while (i2 < charArray.length) {
                sb.append(charArray[i2]);
                if (charArray[i2] == 'L') {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i3 = i2 + 1; i3 < charArray.length; i3++) {
                        char c = charArray[i3];
                        if (!Character.isLetter(c) && !Character.isDigit(c) && c != '/' && c != '$' && c != '_') {
                            arrayList2.add(sb2.toString());
                            i2 = i3 - 1;
                            break;
                        }
                        sb2.append(c);
                    }
                }
                i2++;
            }
            removeCpUtf8(str);
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                String str2 = (String) obj;
                if (str2 != null) {
                    String strReplace = str2.replace('.', '/');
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
                if (className.endsWith("[]")) {
                    String strConcat = "[L".concat(className.substring(0, className.length() - 2));
                    while (strConcat.endsWith("[]")) {
                        strConcat = "[".concat(strConcat.substring(0, strConcat.length() - 2));
                    }
                    className = strConcat.concat(";");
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
