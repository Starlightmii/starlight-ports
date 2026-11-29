package org.apache.commons.compress.harmony.pack200;

import defpackage.a9;
import defpackage.l3;
import defpackage.va;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    public MetadataBandGroup(String str, int i, CpBands cpBands, SegmentHeader segmentHeader, int i2) {
        super(i2, segmentHeader);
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
        this.context = i;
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
        int i = 0;
        byte b = -1;
        switch (strRemove.hashCode()) {
            case 64:
                if (strRemove.equals("@")) {
                    b = 0;
                }
                break;
            case 66:
                if (strRemove.equals("B")) {
                    b = 1;
                }
                break;
            case 67:
                if (strRemove.equals("C")) {
                    b = 2;
                }
                break;
            case 68:
                if (strRemove.equals("D")) {
                    b = 3;
                }
                break;
            case 70:
                if (strRemove.equals("F")) {
                    b = 4;
                }
                break;
            case 73:
                if (strRemove.equals("I")) {
                    b = 5;
                }
                break;
            case 74:
                if (strRemove.equals("J")) {
                    b = 6;
                }
                break;
            case 83:
                if (strRemove.equals("S")) {
                    b = 7;
                }
                break;
            case 90:
                if (strRemove.equals("Z")) {
                    b = 8;
                }
                break;
            case 91:
                if (strRemove.equals("[")) {
                    b = 9;
                }
                break;
            case 101:
                if (strRemove.equals("e")) {
                    b = 10;
                }
                break;
            case 115:
                if (strRemove.equals("s")) {
                    b = org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry.CP_InterfaceMethodref;
                }
                break;
        }
        switch (b) {
            case 0:
                List<CPSignature> list2 = this.nesttype_RS;
                list2.remove(list2.size() - 1);
                IntList intList = this.nestpair_N;
                int iRemove = intList.remove(intList.size() - 1);
                this.numBackwardsCalls -= iRemove;
                while (i < iRemove) {
                    removeOnePair();
                    i++;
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
                while (i < iRemove2) {
                    removeOnePair();
                    i++;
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
        return list.stream().mapToInt(new l3(4)).toArray();
    }

    public void addAnnotation(String str, List<String> list, List<String> list2, List<Object> list3, List<Integer> list4, List<String> list5, List<String> list6, List<Integer> list7) {
        this.type_RS.add(this.cpBands.getCPSignature(str));
        this.pair_N.add(list.size());
        va vaVar = new va(0);
        vaVar.b = this;
        VarHandle.storeStoreFence();
        list.forEach(vaVar);
        Iterator<Object> it = list3.iterator();
        Iterator<String> it2 = list2.iterator();
        while (true) {
            int i = 2;
            int i2 = 1;
            if (!it2.hasNext()) {
                Iterator<Integer> it3 = list4.iterator();
                while (it3.hasNext()) {
                    int iIntValue = it3.next().intValue();
                    this.casearray_N.add(iIntValue);
                    this.numBackwardsCalls += iIntValue;
                }
                va vaVar2 = new va(i2);
                vaVar2.b = this;
                VarHandle.storeStoreFence();
                list5.forEach(vaVar2);
                va vaVar3 = new va(i);
                vaVar3.b = this;
                VarHandle.storeStoreFence();
                list6.forEach(vaVar3);
                for (Integer num : list7) {
                    this.nestpair_N.add(num.intValue());
                    this.numBackwardsCalls = num.intValue() + this.numBackwardsCalls;
                }
                return;
            }
            String next = it2.next();
            this.T.add(next);
            next.getClass();
            switch (next.hashCode()) {
                case 66:
                    i = next.equals("B") ? 0 : -1;
                    break;
                case 67:
                    i = next.equals("C") ? 1 : -1;
                    break;
                case 68:
                    if (!next.equals("D")) {
                        i = -1;
                    }
                    break;
                case 70:
                    i = next.equals("F") ? 3 : -1;
                    break;
                case 73:
                    i = next.equals("I") ? 4 : -1;
                    break;
                case 74:
                    i = next.equals("J") ? 5 : -1;
                    break;
                case 83:
                    i = next.equals("S") ? 6 : -1;
                    break;
                case 90:
                    i = next.equals("Z") ? 7 : -1;
                    break;
                case 99:
                    i = next.equals("c") ? 8 : -1;
                    break;
                case 101:
                    i = next.equals("e") ? 9 : -1;
                    break;
                case 115:
                    i = next.equals("s") ? 10 : -1;
                    break;
                default:
                    i = -1;
                    break;
            }
            switch (i) {
                case 0:
                case 1:
                case 4:
                case 6:
                case 7:
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case 2:
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case 3:
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case 5:
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case 8:
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case 9:
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case 10:
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
        }
    }

    public void addParameterAnnotation(int i, int[] iArr, IntList intList, List<String> list, List<String> list2, List<String> list3, List<Object> list4, List<Integer> list5, List<String> list6, List<String> list7, List<Integer> list8) {
        this.param_NB.add(i);
        for (int i2 : iArr) {
            this.anno_N.add(i2);
        }
        this.pair_N.addAll(intList);
        va vaVar = new va(3);
        vaVar.b = this;
        VarHandle.storeStoreFence();
        list.forEach(vaVar);
        va vaVar2 = new va(4);
        vaVar2.b = this;
        VarHandle.storeStoreFence();
        list2.forEach(vaVar2);
        Iterator<Object> it = list4.iterator();
        Iterator<String> it2 = list3.iterator();
        while (true) {
            int i3 = 6;
            int i4 = 5;
            if (!it2.hasNext()) {
                Iterator<Integer> it3 = list5.iterator();
                while (it3.hasNext()) {
                    int iIntValue = it3.next().intValue();
                    this.casearray_N.add(iIntValue);
                    this.numBackwardsCalls += iIntValue;
                }
                va vaVar3 = new va(i4);
                vaVar3.b = this;
                VarHandle.storeStoreFence();
                list6.forEach(vaVar3);
                va vaVar4 = new va(i3);
                vaVar4.b = this;
                VarHandle.storeStoreFence();
                list7.forEach(vaVar4);
                for (Integer num : list8) {
                    this.nestpair_N.add(num.intValue());
                    this.numBackwardsCalls = num.intValue() + this.numBackwardsCalls;
                }
                return;
            }
            String next = it2.next();
            this.T.add(next);
            next.getClass();
            switch (next.hashCode()) {
                case 66:
                    i3 = next.equals("B") ? 0 : -1;
                    break;
                case 67:
                    i3 = next.equals("C") ? 1 : -1;
                    break;
                case 68:
                    i3 = next.equals("D") ? 2 : -1;
                    break;
                case 70:
                    i3 = next.equals("F") ? 3 : -1;
                    break;
                case 73:
                    i3 = next.equals("I") ? 4 : -1;
                    break;
                case 74:
                    i3 = next.equals("J") ? 5 : -1;
                    break;
                case 83:
                    if (!next.equals("S")) {
                        i3 = -1;
                    }
                    break;
                case 90:
                    i3 = next.equals("Z") ? 7 : -1;
                    break;
                case 99:
                    i3 = next.equals("c") ? 8 : -1;
                    break;
                case 101:
                    i3 = next.equals("e") ? 9 : -1;
                    break;
                case 115:
                    i3 = next.equals("s") ? 10 : -1;
                    break;
                default:
                    i3 = -1;
                    break;
            }
            switch (i3) {
                case 0:
                case 1:
                case 4:
                case 6:
                case 7:
                    this.caseI_KI.add(this.cpBands.getConstant(it.next()));
                    break;
                case 2:
                    this.caseD_KD.add(this.cpBands.getConstant(it.next()));
                    break;
                case 3:
                    this.caseF_KF.add(this.cpBands.getConstant(it.next()));
                    break;
                case 5:
                    this.caseJ_KJ.add(this.cpBands.getConstant(it.next()));
                    break;
                case 8:
                    this.casec_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    break;
                case 9:
                    this.caseet_RS.add(this.cpBands.getCPSignature(nextString(it)));
                    this.caseec_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
                case 10:
                    this.cases_RU.add(this.cpBands.getCPUtf8(nextString(it)));
                    break;
            }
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
            int i = this.context;
            if (i == 0) {
                str = "Class";
            } else {
                str = i == 1 ? "Field" : "Method";
            }
            if (!this.type.equals("AD")) {
                if (this.type.indexOf(80) != -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("_");
                    byte[] bArrEncodeBandInt = encodeBandInt(a9.f(sb, this.type, " param_NB"), this.param_NB.toArray(), Codec.BYTE1);
                    StringBuilder sbG = a9.g(outputStream, bArrEncodeBandInt, "Wrote ");
                    a9.k(sbG, bArrEncodeBandInt.length, " bytes from ", str, "_");
                    sbG.append(this.type);
                    sbG.append(" anno_N[");
                    sbG.append(this.param_NB.size());
                    sbG.append("]");
                    PackingUtils.log(sbG.toString());
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("_");
                String strF = a9.f(sb2, this.type, " anno_N");
                int[] array = this.anno_N.toArray();
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                byte[] bArrEncodeBandInt2 = encodeBandInt(strF, array, bHSDCodec);
                StringBuilder sbG2 = a9.g(outputStream, bArrEncodeBandInt2, "Wrote ");
                a9.k(sbG2, bArrEncodeBandInt2.length, " bytes from ", str, "_");
                sbG2.append(this.type);
                sbG2.append(" anno_N[");
                sbG2.append(this.anno_N.size());
                sbG2.append("]");
                PackingUtils.log(sbG2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("_");
                byte[] bArrEncodeBandInt3 = encodeBandInt(a9.f(sb3, this.type, " type_RS"), cpEntryListToArray(this.type_RS), bHSDCodec);
                outputStream.write(bArrEncodeBandInt3);
                StringBuilder sb4 = new StringBuilder("Wrote ");
                a9.k(sb4, bArrEncodeBandInt3.length, " bytes from ", str, "_");
                sb4.append(this.type);
                sb4.append(" type_RS[");
                sb4.append(this.type_RS.size());
                sb4.append("]");
                PackingUtils.log(sb4.toString());
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str);
                sb5.append("_");
                byte[] bArrEncodeBandInt4 = encodeBandInt(a9.f(sb5, this.type, " pair_N"), this.pair_N.toArray(), bHSDCodec);
                outputStream.write(bArrEncodeBandInt4);
                StringBuilder sb6 = new StringBuilder("Wrote ");
                a9.k(sb6, bArrEncodeBandInt4.length, " bytes from ", str, "_");
                sb6.append(this.type);
                sb6.append(" pair_N[");
                sb6.append(this.pair_N.size());
                sb6.append("]");
                PackingUtils.log(sb6.toString());
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str);
                sb7.append("_");
                byte[] bArrEncodeBandInt5 = encodeBandInt(a9.f(sb7, this.type, " name_RU"), cpEntryListToArray(this.name_RU), bHSDCodec);
                outputStream.write(bArrEncodeBandInt5);
                StringBuilder sb8 = new StringBuilder("Wrote ");
                a9.k(sb8, bArrEncodeBandInt5.length, " bytes from ", str, "_");
                sb8.append(this.type);
                sb8.append(" name_RU[");
                a9.l(this.name_RU, sb8, "]");
            }
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            sb9.append("_");
            byte[] bArrEncodeBandInt6 = encodeBandInt(a9.f(sb9, this.type, " T"), tagListToArray(this.T), Codec.BYTE1);
            StringBuilder sbG3 = a9.g(outputStream, bArrEncodeBandInt6, "Wrote ");
            a9.k(sbG3, bArrEncodeBandInt6.length, " bytes from ", str, "_");
            sbG3.append(this.type);
            sbG3.append(" T[");
            sbG3.append(this.T.size());
            sbG3.append("]");
            PackingUtils.log(sbG3.toString());
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str);
            sb10.append("_");
            String strF2 = a9.f(sb10, this.type, " caseI_KI");
            int[] iArrCpEntryListToArray = cpEntryListToArray(this.caseI_KI);
            BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
            byte[] bArrEncodeBandInt7 = encodeBandInt(strF2, iArrCpEntryListToArray, bHSDCodec2);
            StringBuilder sbG4 = a9.g(outputStream, bArrEncodeBandInt7, "Wrote ");
            a9.k(sbG4, bArrEncodeBandInt7.length, " bytes from ", str, "_");
            sbG4.append(this.type);
            sbG4.append(" caseI_KI[");
            sbG4.append(this.caseI_KI.size());
            sbG4.append("]");
            PackingUtils.log(sbG4.toString());
            StringBuilder sb11 = new StringBuilder();
            sb11.append(str);
            sb11.append("_");
            byte[] bArrEncodeBandInt8 = encodeBandInt(a9.f(sb11, this.type, " caseD_KD"), cpEntryListToArray(this.caseD_KD), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt8);
            StringBuilder sb12 = new StringBuilder("Wrote ");
            a9.k(sb12, bArrEncodeBandInt8.length, " bytes from ", str, "_");
            sb12.append(this.type);
            sb12.append(" caseD_KD[");
            sb12.append(this.caseD_KD.size());
            sb12.append("]");
            PackingUtils.log(sb12.toString());
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str);
            sb13.append("_");
            byte[] bArrEncodeBandInt9 = encodeBandInt(a9.f(sb13, this.type, " caseF_KF"), cpEntryListToArray(this.caseF_KF), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt9);
            StringBuilder sb14 = new StringBuilder("Wrote ");
            a9.k(sb14, bArrEncodeBandInt9.length, " bytes from ", str, "_");
            sb14.append(this.type);
            sb14.append(" caseF_KF[");
            sb14.append(this.caseF_KF.size());
            sb14.append("]");
            PackingUtils.log(sb14.toString());
            StringBuilder sb15 = new StringBuilder();
            sb15.append(str);
            sb15.append("_");
            byte[] bArrEncodeBandInt10 = encodeBandInt(a9.f(sb15, this.type, " caseJ_KJ"), cpEntryListToArray(this.caseJ_KJ), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt10);
            StringBuilder sb16 = new StringBuilder("Wrote ");
            a9.k(sb16, bArrEncodeBandInt10.length, " bytes from ", str, "_");
            sb16.append(this.type);
            sb16.append(" caseJ_KJ[");
            sb16.append(this.caseJ_KJ.size());
            sb16.append("]");
            PackingUtils.log(sb16.toString());
            StringBuilder sb17 = new StringBuilder();
            sb17.append(str);
            sb17.append("_");
            byte[] bArrEncodeBandInt11 = encodeBandInt(a9.f(sb17, this.type, " casec_RS"), cpEntryListToArray(this.casec_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt11);
            StringBuilder sb18 = new StringBuilder("Wrote ");
            a9.k(sb18, bArrEncodeBandInt11.length, " bytes from ", str, "_");
            sb18.append(this.type);
            sb18.append(" casec_RS[");
            sb18.append(this.casec_RS.size());
            sb18.append("]");
            PackingUtils.log(sb18.toString());
            StringBuilder sb19 = new StringBuilder();
            sb19.append(str);
            sb19.append("_");
            byte[] bArrEncodeBandInt12 = encodeBandInt(a9.f(sb19, this.type, " caseet_RS"), cpEntryListToArray(this.caseet_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt12);
            StringBuilder sb20 = new StringBuilder("Wrote ");
            a9.k(sb20, bArrEncodeBandInt12.length, " bytes from ", str, "_");
            sb20.append(this.type);
            sb20.append(" caseet_RS[");
            sb20.append(this.caseet_RS.size());
            sb20.append("]");
            PackingUtils.log(sb20.toString());
            StringBuilder sb21 = new StringBuilder();
            sb21.append(str);
            sb21.append("_");
            byte[] bArrEncodeBandInt13 = encodeBandInt(a9.f(sb21, this.type, " caseec_RU"), cpEntryListToArray(this.caseec_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt13);
            StringBuilder sb22 = new StringBuilder("Wrote ");
            a9.k(sb22, bArrEncodeBandInt13.length, " bytes from ", str, "_");
            sb22.append(this.type);
            sb22.append(" caseec_RU[");
            sb22.append(this.caseec_RU.size());
            sb22.append("]");
            PackingUtils.log(sb22.toString());
            StringBuilder sb23 = new StringBuilder();
            sb23.append(str);
            sb23.append("_");
            byte[] bArrEncodeBandInt14 = encodeBandInt(a9.f(sb23, this.type, " cases_RU"), cpEntryListToArray(this.cases_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt14);
            StringBuilder sb24 = new StringBuilder("Wrote ");
            a9.k(sb24, bArrEncodeBandInt14.length, " bytes from ", str, "_");
            sb24.append(this.type);
            sb24.append(" cases_RU[");
            sb24.append(this.cases_RU.size());
            sb24.append("]");
            PackingUtils.log(sb24.toString());
            StringBuilder sb25 = new StringBuilder();
            sb25.append(str);
            sb25.append("_");
            byte[] bArrEncodeBandInt15 = encodeBandInt(a9.f(sb25, this.type, " casearray_N"), this.casearray_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt15);
            StringBuilder sb26 = new StringBuilder("Wrote ");
            a9.k(sb26, bArrEncodeBandInt15.length, " bytes from ", str, "_");
            sb26.append(this.type);
            sb26.append(" casearray_N[");
            sb26.append(this.casearray_N.size());
            sb26.append("]");
            PackingUtils.log(sb26.toString());
            StringBuilder sb27 = new StringBuilder();
            sb27.append(str);
            sb27.append("_");
            byte[] bArrEncodeBandInt16 = encodeBandInt(a9.f(sb27, this.type, " nesttype_RS"), cpEntryListToArray(this.nesttype_RS), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt16);
            StringBuilder sb28 = new StringBuilder("Wrote ");
            a9.k(sb28, bArrEncodeBandInt16.length, " bytes from ", str, "_");
            sb28.append(this.type);
            sb28.append(" nesttype_RS[");
            sb28.append(this.nesttype_RS.size());
            sb28.append("]");
            PackingUtils.log(sb28.toString());
            StringBuilder sb29 = new StringBuilder();
            sb29.append(str);
            sb29.append("_");
            byte[] bArrEncodeBandInt17 = encodeBandInt(a9.f(sb29, this.type, " nestpair_N"), this.nestpair_N.toArray(), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt17);
            StringBuilder sb30 = new StringBuilder("Wrote ");
            a9.k(sb30, bArrEncodeBandInt17.length, " bytes from ", str, "_");
            sb30.append(this.type);
            sb30.append(" nestpair_N[");
            sb30.append(this.nestpair_N.size());
            sb30.append("]");
            PackingUtils.log(sb30.toString());
            StringBuilder sb31 = new StringBuilder();
            sb31.append(str);
            sb31.append("_");
            byte[] bArrEncodeBandInt18 = encodeBandInt(a9.f(sb31, this.type, " nestname_RU"), cpEntryListToArray(this.nestname_RU), bHSDCodec2);
            outputStream.write(bArrEncodeBandInt18);
            StringBuilder sb32 = new StringBuilder("Wrote ");
            a9.k(sb32, bArrEncodeBandInt18.length, " bytes from ", str, "_");
            sb32.append(this.type);
            sb32.append(" nestname_RU[");
            a9.l(this.nestname_RU, sb32, "]");
        }
    }

    public void removeLatest() {
        IntList intList = this.anno_N;
        int iRemove = intList.remove(intList.size() - 1);
        for (int i = 0; i < iRemove; i++) {
            List<CPSignature> list = this.type_RS;
            list.remove(list.size() - 1);
            IntList intList2 = this.pair_N;
            int iRemove2 = intList2.remove(intList2.size() - 1);
            for (int i2 = 0; i2 < iRemove2; i2++) {
                removeOnePair();
            }
        }
    }
}
