package org.apache.commons.compress.harmony.unpack200;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public class IcBands extends BandSet {
    private final String[] cpClass;
    private final String[] cpUTF8;
    private IcTuple[] icAll;
    private Map<String, List<IcTuple>> outerClassToTuples;
    private Map<String, IcTuple> thisClassToTuple;

    public IcBands(Segment segment) {
        super(segment);
        this.cpClass = segment.getCpBands().getCpClass();
        this.cpUTF8 = segment.getCpBands().getCpUTF8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getRelevantIcTuples$0(IcTuple icTuple, IcTuple icTuple2) {
        return Integer.compare(icTuple.getTupleIndex(), icTuple2.getTupleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$unpack$1(String str) {
        return new ArrayList();
    }

    public IcTuple[] getIcTuples() {
        return this.icAll;
    }

    public IcTuple[] getRelevantIcTuples(String str, ClassConstantPool classConstantPool) {
        IcTuple icTuple;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        List<IcTuple> list = this.outerClassToTuples.get(str);
        if (list != null) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                IcTuple icTuple2 = list.get(i7);
                hashSet.add(icTuple2);
                arrayList.add(icTuple2);
            }
        }
        List<ClassFileEntry> listEntries = classConstantPool.entries();
        for (int i10 = 0; i10 < listEntries.size(); i10++) {
            ConstantPoolEntry constantPoolEntry = (ConstantPoolEntry) listEntries.get(i10);
            if ((constantPoolEntry instanceof CPClass) && (icTuple = this.thisClassToTuple.get(((CPClass) constantPoolEntry).name)) != null && hashSet.add(icTuple)) {
                arrayList.add(icTuple);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = new ArrayList();
        while (arrayList2.size() > 0) {
            arrayList3.clear();
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                IcTuple icTuple3 = (IcTuple) arrayList2.get(i11);
                IcTuple icTuple4 = this.thisClassToTuple.get(icTuple3.outerClassString());
                if (icTuple4 != null && !icTuple3.outerIsAnonymous()) {
                    arrayList3.add(icTuple4);
                }
            }
            arrayList2.clear();
            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                IcTuple icTuple5 = (IcTuple) arrayList3.get(i12);
                if (hashSet.add(icTuple5)) {
                    arrayList.add(icTuple5);
                    arrayList2.add(icTuple5);
                }
            }
        }
        arrayList.sort(new f0.a(2));
        return (IcTuple[]) arrayList.toArray(IcTuple.EMPTY_ARRAY);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) {
        String str;
        int i7;
        int i10;
        String str2;
        int innerClassCount = this.header.getInnerClassCount();
        int[] iArrDecodeBandInt = decodeBandInt("ic_this_class", inputStream, Codec.UDELTA5, innerClassCount);
        String[] references = getReferences(iArrDecodeBandInt, this.cpClass);
        int[] iArrDecodeBandInt2 = decodeBandInt("ic_flags", inputStream, Codec.UNSIGNED5, innerClassCount);
        int iCountBit16 = SegmentUtils.countBit16(iArrDecodeBandInt2);
        int[] iArrDecodeBandInt3 = decodeBandInt("ic_outer_class", inputStream, Codec.DELTA5, iCountBit16);
        String[] strArr = new String[iCountBit16];
        int i11 = 0;
        for (int i12 = 0; i12 < iCountBit16; i12++) {
            int i13 = iArrDecodeBandInt3[i12];
            if (i13 == 0) {
                strArr[i12] = null;
            } else {
                strArr[i12] = this.cpClass[i13 - 1];
            }
        }
        int[] iArrDecodeBandInt4 = decodeBandInt("ic_name", inputStream, Codec.DELTA5, iCountBit16);
        String[] strArr2 = new String[iCountBit16];
        for (int i14 = 0; i14 < iCountBit16; i14++) {
            int i15 = iArrDecodeBandInt4[i14];
            if (i15 == 0) {
                strArr2[i14] = null;
            } else {
                strArr2[i14] = this.cpUTF8[i15 - 1];
            }
        }
        this.icAll = new IcTuple[references.length];
        int i16 = 0;
        while (i11 < references.length) {
            String str3 = references[i11];
            int i17 = iArrDecodeBandInt2[i11];
            int i18 = iArrDecodeBandInt[i11];
            if ((65536 & i17) != 0) {
                String str4 = strArr[i16];
                String str5 = strArr2[i16];
                int i19 = iArrDecodeBandInt3[i16] - 1;
                int i20 = iArrDecodeBandInt4[i16] - 1;
                i16++;
                i10 = i20;
                i7 = i19;
                str2 = str5;
                str = str4;
            } else {
                str = null;
                i7 = -1;
                i10 = -1;
                str2 = null;
            }
            int i21 = i11;
            this.icAll[i21] = new IcTuple(str3, i17, str, str2, i18, i7, i10, i21);
            i11 = i21 + 1;
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
        IcTuple[] icTuples = getIcTuples();
        this.thisClassToTuple = new HashMap(icTuples.length);
        this.outerClassToTuples = new HashMap(icTuples.length);
        for (IcTuple icTuple : icTuples) {
            if (this.thisClassToTuple.put(icTuple.thisClassString(), icTuple) != null) {
                throw new Error("Collision detected in <thisClassString, IcTuple> mapping. There are at least two inner clases with the same name.");
            }
            if ((!icTuple.isAnonymous() && !icTuple.outerIsAnonymous()) || icTuple.nestedExplicitFlagSet()) {
                this.outerClassToTuples.computeIfAbsent(icTuple.outerClassString(), new org.apache.commons.compress.archivers.sevenz.e(3)).add(icTuple);
            }
        }
    }
}
