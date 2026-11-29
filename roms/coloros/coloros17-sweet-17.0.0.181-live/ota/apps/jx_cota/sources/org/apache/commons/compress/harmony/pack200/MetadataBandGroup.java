package org.apache.commons.compress.harmony.pack200;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MetadataBandGroup extends BandSet {
    public static final int CONTEXT_CLASS = 0;
    public static final int CONTEXT_FIELD = 1;
    public static final int CONTEXT_METHOD = 2;
    public List<String> T;
    public IntList anno_N;
    public List<CPConstant<?>> caseD_KD;
    public List<CPConstant<?>> caseF_KF;
    public List<CPConstant<?>> caseI_KI;
    public List<CPConstant<?>> caseJ_KJ;
    public IntList casearray_N;
    public List<CPSignature> casec_RS;
    public List<CPUTF8> caseec_RU;
    public List<CPSignature> caseet_RS;
    public List<CPUTF8> cases_RU;
    private final int context;
    private final CpBands cpBands;
    public List<CPUTF8> name_RU;
    public List<CPUTF8> nestname_RU;
    public IntList nestpair_N;
    public List<CPSignature> nesttype_RS;
    private int numBackwardsCalls;
    public IntList pair_N;
    public IntList param_NB;
    private final String type;
    public List<CPSignature> type_RS;

    public MetadataBandGroup(String str, int i7, CpBands cpBands, SegmentHeader segmentHeader, int i10) {
        super(i10, segmentHeader);
        this.param_NB = new IntList();
        this.anno_N = new IntList();
        this.type_RS = new ArrayList();
        this.pair_N = new IntList();
        this.name_RU = new ArrayList();
        this.T = new ArrayList();
        this.caseI_KI = new ArrayList();
        this.caseD_KD = new ArrayList();
        this.caseF_KF = new ArrayList();
        this.caseJ_KJ = new ArrayList();
        this.casec_RS = new ArrayList();
        this.caseet_RS = new ArrayList();
        this.caseec_RU = new ArrayList();
        this.cases_RU = new ArrayList();
        this.casearray_N = new IntList();
        this.nesttype_RS = new ArrayList();
        this.nestpair_N = new IntList();
        this.nestname_RU = new ArrayList();
        this.type = str;
        this.cpBands = cpBands;
        this.context = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$0(String str) {
        this.name_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$1(String str) {
        this.nesttype_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addAnnotation$2(String str) {
        this.nestname_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$3(String str) {
        this.type_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$4(String str) {
        this.name_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$5(String str) {
        this.nesttype_RS.add(this.cpBands.getCPSignature(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParameterAnnotation$6(String str) {
        this.nestname_RU.add(this.cpBands.getCPUtf8(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$tagListToArray$7(String str) {
        return str.charAt(0);
    }

    private String nextString(Iterator<Object> it) {
        return (String) it.next();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void removeOnePair() {
        List<String> list = this.T;
        String strRemove = list.remove(list.size() - 1);
        strRemove.getClass();
        int i7 = 0;
        byte b10 = -1;
        switch (strRemove.hashCode()) {
            case 64:
                if (strRemove.equals("@")) {
                    b10 = 0;
                }
                break;
            case 66:
                if (strRemove.equals("B")) {
                    b10 = 1;
                }
                break;
            case 67:
                if (strRemove.equals("C")) {
                    b10 = 2;
                }
                break;
            case 68:
                if (strRemove.equals("D")) {
                    b10 = 3;
                }
                break;
            case 70:
                if (strRemove.equals("F")) {
                    b10 = 4;
                }
                break;
            case 73:
                if (strRemove.equals("I")) {
                    b10 = 5;
                }
                break;
            case 74:
                if (strRemove.equals("J")) {
                    b10 = 6;
                }
                break;
            case 83:
                if (strRemove.equals("S")) {
                    b10 = 7;
                }
                break;
            case 90:
                if (strRemove.equals("Z")) {
                    b10 = 8;
                }
                break;
            case 91:
                if (strRemove.equals("[")) {
                    b10 = 9;
                }
                break;
            case 101:
                if (strRemove.equals("e")) {
                    b10 = 10;
                }
                break;
            case 115:
                if (strRemove.equals("s")) {
                    b10 = org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry.CP_InterfaceMethodref;
                }
                break;
        }
        switch (b10) {
            case 0:
                List<CPSignature> list2 = this.nesttype_RS;
                list2.remove(list2.size() - 1);
                IntList intList = this.nestpair_N;
                int iRemove = intList.remove(intList.size() - 1);
                this.numBackwardsCalls -= iRemove;
                while (i7 < iRemove) {
                    removeOnePair();
                    i7++;
                }
                break;
            case 1:
            case 2:
            case 5:
            case 7:
            case 8:
                List<CPConstant<?>> list3 = this.caseI_KI;
                list3.remove(list3.size() - 1);
                break;
            case 3:
                List<CPConstant<?>> list4 = this.caseD_KD;
                list4.remove(list4.size() - 1);
                break;
            case 4:
                List<CPConstant<?>> list5 = this.caseF_KF;
                list5.remove(list5.size() - 1);
                break;
            case 6:
                List<CPConstant<?>> list6 = this.caseJ_KJ;
                list6.remove(list6.size() - 1);
                break;
            case 9:
                IntList intList2 = this.casearray_N;
                int iRemove2 = intList2.remove(intList2.size() - 1);
                this.numBackwardsCalls -= iRemove2;
                while (i7 < iRemove2) {
                    removeOnePair();
                    i7++;
                }
                break;
            case 10:
                List<CPSignature> list7 = this.caseet_RS;
                list7.remove(list7.size() - 1);
                this.caseec_RU.remove(this.caseet_RS.size() - 1);
                break;
            case 11:
                List<CPUTF8> list8 = this.cases_RU;
                list8.remove(list8.size() - 1);
                break;
        }
    }

    private int[] tagListToArray(List<String> list) {
        return list.stream().mapToInt(new a(3)).toArray();
    }

    public void addAnnotation(String str, List<String> list, List<String> list2, List<Object> list3, List<Integer> list4, List<String> list5, List<String> list6, List<Integer> list7) {
        int i7 = 2;
        int i10 = 1;
        this.type_RS.add(this.cpBands.getCPSignature(str));
        this.pair_N.add(list.size());
        list.forEach(new l(this, 0));
        Iterator<Object> it = list3.iterator();
        for (String str2 : list2) {
            this.T.add(str2);
            str2.getClass();
            switch (str2) {
                case "B":
                case "C":
                case "I":
                case "S":
                case "Z":
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case "D":
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case "F":
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case "J":
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case "c":
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case "e":
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case "s":
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
        }
        Iterator<Integer> it2 = list4.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            this.casearray_N.add(iIntValue);
            this.numBackwardsCalls += iIntValue;
        }
        list5.forEach(new l(this, i10));
        list6.forEach(new l(this, i7));
        for (Integer num : list7) {
            this.nestpair_N.add(num.intValue());
            this.numBackwardsCalls = num.intValue() + this.numBackwardsCalls;
        }
    }

    public void addParameterAnnotation(int i7, int[] iArr, IntList intList, List<String> list, List<String> list2, List<String> list3, List<Object> list4, List<Integer> list5, List<String> list6, List<String> list7, List<Integer> list8) {
        int i10 = 6;
        int i11 = 5;
        int i12 = 4;
        int i13 = 3;
        this.param_NB.add(i7);
        for (int i14 : iArr) {
            this.anno_N.add(i14);
        }
        this.pair_N.addAll(intList);
        list.forEach(new l(this, i13));
        list2.forEach(new l(this, i12));
        Iterator<Object> it = list4.iterator();
        for (String str : list3) {
            this.T.add(str);
            str.getClass();
            switch (str) {
                case "B":
                case "C":
                case "I":
                case "S":
                case "Z":
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case "D":
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case "F":
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case "J":
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case "c":
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case "e":
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case "s":
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
        }
        Iterator<Integer> it2 = list5.iterator();
        while (it2.hasNext()) {
            int iIntValue = it2.next().intValue();
            this.casearray_N.add(iIntValue);
            this.numBackwardsCalls += iIntValue;
        }
        list6.forEach(new l(this, i11));
        list7.forEach(new l(this, i10));
        for (Integer num : list8) {
            this.nestpair_N.add(num.intValue());
            this.numBackwardsCalls = num.intValue() + this.numBackwardsCalls;
        }
    }

    public boolean hasContent() {
        return this.type_RS.size() > 0;
    }

    public void incrementAnnoN() {
        IntList intList = this.anno_N;
        intList.increment(intList.size() - 1);
    }

    public void newEntryInAnnoN() {
        this.anno_N.add(1);
    }

    public int numBackwardsCalls() {
        return this.numBackwardsCalls;
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) throws IOException {
        String str;
        PackingUtils.log("Writing metadata band group...");
        if (hasContent()) {
            int i7 = this.context;
            if (i7 == 0) {
                str = "Class";
            } else {
                str = i7 == 1 ? "Field" : "Method";
            }
            if (!this.type.equals("AD")) {
                if (this.type.indexOf(80) != -1) {
                    byte[] bArrEncodeBandInt = encodeBandInt(a0.c.q(n.f.b(str, "_"), this.type, " param_NB"), this.param_NB.toArray(), Codec.BYTE1);
                    StringBuilder sbN = okio.a.n(outputStream, bArrEncodeBandInt, "Wrote ");
                    a0.c.z(sbN, bArrEncodeBandInt.length, " bytes from ", str, "_");
                    sbN.append(this.type);
                    sbN.append(" anno_N[");
                    sbN.append(this.param_NB.size());
                    sbN.append("]");
                    PackingUtils.log(sbN.toString());
                }
                String strQ = a0.c.q(n.f.b(str, "_"), this.type, " anno_N");
                int[] array = this.anno_N.toArray();
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                byte[] bArrEncodeBandInt2 = encodeBandInt(strQ, array, bHSDCodec);
                StringBuilder sbN2 = okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote ");
                a0.c.z(sbN2, bArrEncodeBandInt2.length, " bytes from ", str, "_");
                sbN2.append(this.type);
                sbN2.append(" anno_N[");
                sbN2.append(this.anno_N.size());
                sbN2.append("]");
                PackingUtils.log(sbN2.toString());
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_");
                byte[] bArrEncodeBandInt3 = encodeBandInt(a0.c.q(sb, this.type, " type_RS"), cpEntryListToArray(this.type_RS), bHSDCodec);
                outputStream.write(bArrEncodeBandInt3);
                StringBuilder sb2 = new StringBuilder("Wrote ");
                a0.c.z(sb2, bArrEncodeBandInt3.length, " bytes from ", str, "_");
                sb2.append(this.type);
                sb2.append(" type_RS[");
                sb2.append(this.type_RS.size());
                sb2.append("]");
                PackingUtils.log(sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("_");
                byte[] bArrEncodeBandInt4 = encodeBandInt(a0.c.q(sb3, this.type, " pair_N"), this.pair_N.toArray(), bHSDCodec);
                outputStream.write(bArrEncodeBandInt4);
                StringBuilder sb4 = new StringBuilder("Wrote ");
                a0.c.z(sb4, bArrEncodeBandInt4.length, " bytes from ", str, "_");
                sb4.append(this.type);
                sb4.append(" pair_N[");
                sb4.append(this.pair_N.size());
                sb4.append("]");
                PackingUtils.log(sb4.toString());
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str);
                sb5.append("_");
                byte[] bArrEncodeBandInt5 = encodeBandInt(a0.c.q(sb5, this.type, " name_RU"), cpEntryListToArray(this.name_RU), bHSDCodec);
                outputStream.write(bArrEncodeBandInt5);
                StringBuilder sb6 = new StringBuilder("Wrote ");
                a0.c.z(sb6, bArrEncodeBandInt5.length, " bytes from ", str, "_");
                sb6.append(this.type);
                sb6.append(" name_RU[");
                okio.a.s(this.name_RU, sb6, "]");
            }
            byte[] bArrEncodeBandInt6 = encodeBandInt(a0.c.q(n.f.b(str, "_"), this.type, " T"), tagListToArray(this.T), Codec.BYTE1);
            StringBuilder sbN3 = okio.a.n(outputStream, bArrEncodeBandInt6, "Wrote ");
            a0.c.z(sbN3, bArrEncodeBandInt6.length, " bytes from ", str, "_");
            sbN3.append(this.type);
            sbN3.append(" T[");
            sbN3.append(this.T.size());
            sbN3.append("]");
            PackingUtils.log(sbN3.toString());
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append("_");
            String strQ2 = a0.c.q(sb7, this.type, " caseI_KI");
            int[] iArrCpEntryListToArray = cpEntryListToArray(this.caseI_KI);
            BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
            byte[] bArrEncodeBandInt7 = encodeBandInt(strQ2, iArrCpEntryListToArray, bHSDCodec2);
            StringBuilder sbN4 = okio.a.n(outputStream, bArrEncodeBandInt7, "Wrote ");
            a0.c.z(sbN4, bArrEncodeBandInt7.length, " bytes from ", str, "_");
            sbN4.append(this.type);
            sbN4.append(" caseI_KI[");
            sbN4.append(this.caseI_KI.size());
            sbN4.append("]");
            PackingUtils.log(sbN4.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            sb8.append("_");
            byte[] bArrEncodeBandInt8 = encodeBandInt(a0.c.q(sb8, this.type, " caseD_KD"), cpEntryListToArray(this.caseD_KD), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt8);
            StringBuilder sb9 = new StringBuilder("Wrote ");
            a0.c.z(sb9, bArrEncodeBandInt8.length, " bytes from ", str, "_");
            sb9.append(this.type);
            sb9.append(" caseD_KD[");
            sb9.append(this.caseD_KD.size());
            sb9.append("]");
            PackingUtils.log(sb9.toString());
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str);
            sb10.append("_");
            byte[] bArrEncodeBandInt9 = encodeBandInt(a0.c.q(sb10, this.type, " caseF_KF"), cpEntryListToArray(this.caseF_KF), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt9);
            StringBuilder sb11 = new StringBuilder("Wrote ");
            a0.c.z(sb11, bArrEncodeBandInt9.length, " bytes from ", str, "_");
            sb11.append(this.type);
            sb11.append(" caseF_KF[");
            sb11.append(this.caseF_KF.size());
            sb11.append("]");
            PackingUtils.log(sb11.toString());
            StringBuilder sb12 = new StringBuilder();
            sb12.append(str);
            sb12.append("_");
            byte[] bArrEncodeBandInt10 = encodeBandInt(a0.c.q(sb12, this.type, " caseJ_KJ"), cpEntryListToArray(this.caseJ_KJ), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt10);
            StringBuilder sb13 = new StringBuilder("Wrote ");
            a0.c.z(sb13, bArrEncodeBandInt10.length, " bytes from ", str, "_");
            sb13.append(this.type);
            sb13.append(" caseJ_KJ[");
            sb13.append(this.caseJ_KJ.size());
            sb13.append("]");
            PackingUtils.log(sb13.toString());
            StringBuilder sb14 = new StringBuilder();
            sb14.append(str);
            sb14.append("_");
            byte[] bArrEncodeBandInt11 = encodeBandInt(a0.c.q(sb14, this.type, " casec_RS"), cpEntryListToArray(this.casec_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt11);
            StringBuilder sb15 = new StringBuilder("Wrote ");
            a0.c.z(sb15, bArrEncodeBandInt11.length, " bytes from ", str, "_");
            sb15.append(this.type);
            sb15.append(" casec_RS[");
            sb15.append(this.casec_RS.size());
            sb15.append("]");
            PackingUtils.log(sb15.toString());
            StringBuilder sb16 = new StringBuilder();
            sb16.append(str);
            sb16.append("_");
            byte[] bArrEncodeBandInt12 = encodeBandInt(a0.c.q(sb16, this.type, " caseet_RS"), cpEntryListToArray(this.caseet_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt12);
            StringBuilder sb17 = new StringBuilder("Wrote ");
            a0.c.z(sb17, bArrEncodeBandInt12.length, " bytes from ", str, "_");
            sb17.append(this.type);
            sb17.append(" caseet_RS[");
            sb17.append(this.caseet_RS.size());
            sb17.append("]");
            PackingUtils.log(sb17.toString());
            StringBuilder sb18 = new StringBuilder();
            sb18.append(str);
            sb18.append("_");
            byte[] bArrEncodeBandInt13 = encodeBandInt(a0.c.q(sb18, this.type, " caseec_RU"), cpEntryListToArray(this.caseec_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt13);
            StringBuilder sb19 = new StringBuilder("Wrote ");
            a0.c.z(sb19, bArrEncodeBandInt13.length, " bytes from ", str, "_");
            sb19.append(this.type);
            sb19.append(" caseec_RU[");
            sb19.append(this.caseec_RU.size());
            sb19.append("]");
            PackingUtils.log(sb19.toString());
            StringBuilder sb20 = new StringBuilder();
            sb20.append(str);
            sb20.append("_");
            byte[] bArrEncodeBandInt14 = encodeBandInt(a0.c.q(sb20, this.type, " cases_RU"), cpEntryListToArray(this.cases_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt14);
            StringBuilder sb21 = new StringBuilder("Wrote ");
            a0.c.z(sb21, bArrEncodeBandInt14.length, " bytes from ", str, "_");
            sb21.append(this.type);
            sb21.append(" cases_RU[");
            sb21.append(this.cases_RU.size());
            sb21.append("]");
            PackingUtils.log(sb21.toString());
            StringBuilder sb22 = new StringBuilder();
            sb22.append(str);
            sb22.append("_");
            byte[] bArrEncodeBandInt15 = encodeBandInt(a0.c.q(sb22, this.type, " casearray_N"), this.casearray_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt15);
            StringBuilder sb23 = new StringBuilder("Wrote ");
            a0.c.z(sb23, bArrEncodeBandInt15.length, " bytes from ", str, "_");
            sb23.append(this.type);
            sb23.append(" casearray_N[");
            sb23.append(this.casearray_N.size());
            sb23.append("]");
            PackingUtils.log(sb23.toString());
            StringBuilder sb24 = new StringBuilder();
            sb24.append(str);
            sb24.append("_");
            byte[] bArrEncodeBandInt16 = encodeBandInt(a0.c.q(sb24, this.type, " nesttype_RS"), cpEntryListToArray(this.nesttype_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt16);
            StringBuilder sb25 = new StringBuilder("Wrote ");
            a0.c.z(sb25, bArrEncodeBandInt16.length, " bytes from ", str, "_");
            sb25.append(this.type);
            sb25.append(" nesttype_RS[");
            sb25.append(this.nesttype_RS.size());
            sb25.append("]");
            PackingUtils.log(sb25.toString());
            StringBuilder sb26 = new StringBuilder();
            sb26.append(str);
            sb26.append("_");
            byte[] bArrEncodeBandInt17 = encodeBandInt(a0.c.q(sb26, this.type, " nestpair_N"), this.nestpair_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt17);
            StringBuilder sb27 = new StringBuilder("Wrote ");
            a0.c.z(sb27, bArrEncodeBandInt17.length, " bytes from ", str, "_");
            sb27.append(this.type);
            sb27.append(" nestpair_N[");
            sb27.append(this.nestpair_N.size());
            sb27.append("]");
            PackingUtils.log(sb27.toString());
            StringBuilder sb28 = new StringBuilder();
            sb28.append(str);
            sb28.append("_");
            byte[] bArrEncodeBandInt18 = encodeBandInt(a0.c.q(sb28, this.type, " nestname_RU"), cpEntryListToArray(this.nestname_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt18);
            StringBuilder sb29 = new StringBuilder("Wrote ");
            a0.c.z(sb29, bArrEncodeBandInt18.length, " bytes from ", str, "_");
            sb29.append(this.type);
            sb29.append(" nestname_RU[");
            okio.a.s(this.nestname_RU, sb29, "]");
        }
    }

    public void removeLatest() {
        IntList intList = this.anno_N;
        int iRemove = intList.remove(intList.size() - 1);
        for (int i7 = 0; i7 < iRemove; i7++) {
            List<CPSignature> list = this.type_RS;
            list.remove(list.size() - 1);
            IntList intList2 = this.pair_N;
            int iRemove2 = intList2.remove(intList2.size() - 1);
            for (int i10 = 0; i10 < iRemove2; i10++) {
                removeOnePair();
            }
        }
    }
}
