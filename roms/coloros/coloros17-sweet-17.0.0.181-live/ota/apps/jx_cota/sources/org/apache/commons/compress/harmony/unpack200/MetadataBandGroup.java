package org.apache.commons.compress.harmony.unpack200;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import org.apache.commons.compress.harmony.unpack200.bytecode.AnnotationDefaultAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.AnnotationsAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPDouble;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPFloat;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPInteger;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPLong;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.harmony.unpack200.bytecode.RuntimeVisibleorInvisibleAnnotationsAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.RuntimeVisibleorInvisibleParameterAnnotationsAttribute;

/* JADX INFO: loaded from: classes.dex */
public class MetadataBandGroup {
    private static CPUTF8 riaUTF8;
    private static CPUTF8 ripaUTF8;
    private static CPUTF8 rvaUTF8;
    private static CPUTF8 rvpaUTF8;
    public int[] T;
    private int T_index;
    public int[] anno_N;
    private int anno_N_Index;
    private List<Attribute> attributes;
    public CPDouble[] caseD_KD;
    private int caseD_KD_Index;
    public CPFloat[] caseF_KF;
    private int caseF_KF_Index;
    public CPInteger[] caseI_KI;
    private int caseI_KI_Index;
    public CPLong[] caseJ_KJ;
    private int caseJ_KJ_Index;
    public int[] casearray_N;
    private int casearray_N_Index;
    public CPUTF8[] casec_RS;
    private int casec_RS_Index;
    public String[] caseec_RU;
    private int caseec_RU_Index;
    public String[] caseet_RS;
    private int caseet_RS_Index;
    public CPUTF8[] cases_RU;
    private int cases_RU_Index;
    private final CpBands cpBands;
    public CPUTF8[] name_RU;
    public CPUTF8[] nestname_RU;
    private Iterator<CPUTF8> nestname_RU_Iterator;
    public int[] nestpair_N;
    private int nestpair_N_Index;
    public CPUTF8[] nesttype_RS;
    private int nesttype_RS_Index;
    public int[][] pair_N;
    private int pair_N_Index;
    public int[] param_NB;
    private final String type;
    public CPUTF8[][] type_RS;

    public MetadataBandGroup(String str, CpBands cpBands) {
        this.type = str;
        this.cpBands = cpBands;
    }

    private AnnotationsAttribute.Annotation getAnnotation(CPUTF8 cputf8, int i7, Iterator<CPUTF8> it) {
        CPUTF8[] cputf8Arr = new CPUTF8[i7];
        AnnotationsAttribute.ElementValue[] elementValueArr = new AnnotationsAttribute.ElementValue[i7];
        for (int i10 = 0; i10 < i7; i10++) {
            cputf8Arr[i10] = it.next();
            int[] iArr = this.T;
            int i11 = this.T_index;
            this.T_index = i11 + 1;
            int i12 = iArr[i11];
            elementValueArr[i10] = new AnnotationsAttribute.ElementValue(i12, getNextValue(i12));
        }
        return new AnnotationsAttribute.Annotation(i7, cputf8, cputf8Arr, elementValueArr);
    }

    private Attribute getAttribute(int i7, final CPUTF8[] cputf8Arr, final int[] iArr, final Iterator<CPUTF8> it) {
        AnnotationsAttribute.Annotation[] annotationArr = new AnnotationsAttribute.Annotation[i7];
        Arrays.setAll(annotationArr, new IntFunction() { // from class: org.apache.commons.compress.harmony.unpack200.f
            @Override // java.util.function.IntFunction
            public final Object apply(int i10) {
                return this.f7695a.lambda$getAttribute$0(cputf8Arr, iArr, it, i10);
            }
        });
        return new RuntimeVisibleorInvisibleAnnotationsAttribute(this.type.equals("RVA") ? rvaUTF8 : riaUTF8, annotationArr);
    }

    private Object getNextValue(int i7) {
        if (i7 == 64) {
            CPUTF8[] cputf8Arr = this.nesttype_RS;
            int i10 = this.nesttype_RS_Index;
            this.nesttype_RS_Index = i10 + 1;
            CPUTF8 cputf8 = cputf8Arr[i10];
            int[] iArr = this.nestpair_N;
            int i11 = this.nestpair_N_Index;
            this.nestpair_N_Index = i11 + 1;
            return getAnnotation(cputf8, iArr[i11], this.nestname_RU_Iterator);
        }
        if (i7 == 70) {
            CPFloat[] cPFloatArr = this.caseF_KF;
            int i12 = this.caseF_KF_Index;
            this.caseF_KF_Index = i12 + 1;
            return cPFloatArr[i12];
        }
        if (i7 != 83) {
            if (i7 == 99) {
                CPUTF8[] cputf8Arr2 = this.casec_RS;
                int i13 = this.casec_RS_Index;
                this.casec_RS_Index = i13 + 1;
                return cputf8Arr2[i13];
            }
            if (i7 == 101) {
                StringBuilder sb = new StringBuilder();
                String[] strArr = this.caseet_RS;
                int i14 = this.caseet_RS_Index;
                this.caseet_RS_Index = i14 + 1;
                sb.append(strArr[i14]);
                sb.append(":");
                String[] strArr2 = this.caseec_RU;
                int i15 = this.caseec_RU_Index;
                this.caseec_RU_Index = i15 + 1;
                sb.append(strArr2[i15]);
                return this.cpBands.cpNameAndTypeValue(sb.toString());
            }
            if (i7 == 115) {
                CPUTF8[] cputf8Arr3 = this.cases_RU;
                int i16 = this.cases_RU_Index;
                this.cases_RU_Index = i16 + 1;
                return cputf8Arr3[i16];
            }
            if (i7 != 73) {
                if (i7 == 74) {
                    CPLong[] cPLongArr = this.caseJ_KJ;
                    int i17 = this.caseJ_KJ_Index;
                    this.caseJ_KJ_Index = i17 + 1;
                    return cPLongArr[i17];
                }
                if (i7 != 90) {
                    if (i7 == 91) {
                        int[] iArr2 = this.casearray_N;
                        int i18 = this.casearray_N_Index;
                        this.casearray_N_Index = i18 + 1;
                        int i19 = iArr2[i18];
                        AnnotationsAttribute.ElementValue[] elementValueArr = new AnnotationsAttribute.ElementValue[i19];
                        for (int i20 = 0; i20 < i19; i20++) {
                            int[] iArr3 = this.T;
                            int i21 = this.T_index;
                            this.T_index = i21 + 1;
                            int i22 = iArr3[i21];
                            elementValueArr[i20] = new AnnotationsAttribute.ElementValue(i22, getNextValue(i22));
                        }
                        return elementValueArr;
                    }
                    switch (i7) {
                        case 66:
                        case 67:
                            break;
                        case 68:
                            CPDouble[] cPDoubleArr = this.caseD_KD;
                            int i23 = this.caseD_KD_Index;
                            this.caseD_KD_Index = i23 + 1;
                            return cPDoubleArr[i23];
                        default:
                            return null;
                    }
                }
            }
        }
        CPInteger[] cPIntegerArr = this.caseI_KI;
        int i24 = this.caseI_KI_Index;
        this.caseI_KI_Index = i24 + 1;
        return cPIntegerArr[i24];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Attribute getParameterAttribute(int i7, Iterator<CPUTF8> it) {
        RuntimeVisibleorInvisibleParameterAnnotationsAttribute.ParameterAnnotation[] parameterAnnotationArr = new RuntimeVisibleorInvisibleParameterAnnotationsAttribute.ParameterAnnotation[i7];
        for (int i10 = 0; i10 < i7; i10++) {
            int[] iArr = this.anno_N;
            int i11 = this.anno_N_Index;
            this.anno_N_Index = i11 + 1;
            int i12 = iArr[i11];
            int[][] iArr2 = this.pair_N;
            int i13 = this.pair_N_Index;
            this.pair_N_Index = i13 + 1;
            AnnotationsAttribute.Annotation[] annotationArr = new AnnotationsAttribute.Annotation[i12];
            Arrays.setAll(annotationArr, new e(this, iArr2[i13], it, 0));
            parameterAnnotationArr[i10] = new RuntimeVisibleorInvisibleParameterAnnotationsAttribute.ParameterAnnotation(annotationArr);
        }
        return new RuntimeVisibleorInvisibleParameterAnnotationsAttribute(this.type.equals("RVPA") ? rvpaUTF8 : ripaUTF8, parameterAnnotationArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AnnotationsAttribute.Annotation lambda$getAttribute$0(CPUTF8[] cputf8Arr, int[] iArr, Iterator it, int i7) {
        return getAnnotation(cputf8Arr[i7], iArr[i7], it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AnnotationsAttribute.Annotation lambda$getParameterAttribute$1(int[] iArr, Iterator it, int i7) {
        return getAnnotation(this.type_RS[this.anno_N_Index - 1][i7], iArr[i7], it);
    }

    public static void setRiaAttributeName(CPUTF8 cputf8) {
        riaUTF8 = cputf8;
    }

    public static void setRipaAttributeName(CPUTF8 cputf8) {
        ripaUTF8 = cputf8;
    }

    public static void setRvaAttributeName(CPUTF8 cputf8) {
        rvaUTF8 = cputf8;
    }

    public static void setRvpaAttributeName(CPUTF8 cputf8) {
        rvpaUTF8 = cputf8;
    }

    public List<Attribute> getAttributes() {
        if (this.attributes == null) {
            this.attributes = new ArrayList();
            CPUTF8[] cputf8Arr = this.name_RU;
            int i7 = 0;
            if (cputf8Arr != null) {
                Iterator<CPUTF8> it = Arrays.asList(cputf8Arr).iterator();
                if (!this.type.equals("AD")) {
                    this.T_index = 0;
                }
                this.caseI_KI_Index = 0;
                this.caseD_KD_Index = 0;
                this.caseF_KF_Index = 0;
                this.caseJ_KJ_Index = 0;
                this.casec_RS_Index = 0;
                this.caseet_RS_Index = 0;
                this.caseec_RU_Index = 0;
                this.cases_RU_Index = 0;
                this.casearray_N_Index = 0;
                this.nesttype_RS_Index = 0;
                this.nestpair_N_Index = 0;
                this.nestname_RU_Iterator = Arrays.asList(this.nestname_RU).iterator();
                if (this.type.equals("RVA") || this.type.equals("RIA")) {
                    while (true) {
                        int[] iArr = this.anno_N;
                        if (i7 >= iArr.length) {
                            break;
                        }
                        this.attributes.add(getAttribute(iArr[i7], this.type_RS[i7], this.pair_N[i7], it));
                        i7++;
                    }
                } else if (this.type.equals("RVPA") || this.type.equals("RIPA")) {
                    this.anno_N_Index = 0;
                    this.pair_N_Index = 0;
                    int[] iArr2 = this.param_NB;
                    int length = iArr2.length;
                    while (i7 < length) {
                        this.attributes.add(getParameterAttribute(iArr2[i7], it));
                        i7++;
                    }
                }
            } else if (this.type.equals("AD")) {
                int[] iArr3 = this.T;
                int length2 = iArr3.length;
                while (i7 < length2) {
                    int i10 = iArr3[i7];
                    this.attributes.add(new AnnotationDefaultAttribute(new AnnotationsAttribute.ElementValue(i10, getNextValue(i10))));
                    i7++;
                }
            }
        }
        return this.attributes;
    }
}
