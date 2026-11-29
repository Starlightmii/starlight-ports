package org.apache.commons.compress.harmony.unpack200;

import defpackage.g4;
import defpackage.k3;
import defpackage.w4;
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

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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
            for (int i = 0; i < list.size(); i++) {
                IcTuple icTuple2 = list.get(i);
                hashSet.add(icTuple2);
                arrayList.add(icTuple2);
            }
        }
        List<ClassFileEntry> listEntries = classConstantPool.entries();
        for (int i2 = 0; i2 < listEntries.size(); i2++) {
            ConstantPoolEntry constantPoolEntry = (ConstantPoolEntry) listEntries.get(i2);
            if ((constantPoolEntry instanceof CPClass) && (icTuple = this.thisClassToTuple.get(((CPClass) constantPoolEntry).name)) != null && hashSet.add(icTuple)) {
                arrayList.add(icTuple);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = new ArrayList();
        while (arrayList2.size() > 0) {
            arrayList3.clear();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                IcTuple icTuple3 = (IcTuple) arrayList2.get(i3);
                IcTuple icTuple4 = this.thisClassToTuple.get(icTuple3.outerClassString());
                if (icTuple4 != null && !icTuple3.outerIsAnonymous()) {
                    arrayList3.add(icTuple4);
                }
            }
            arrayList2.clear();
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                IcTuple icTuple5 = (IcTuple) arrayList3.get(i4);
                if (hashSet.add(icTuple5)) {
                    arrayList.add(icTuple5);
                    arrayList2.add(icTuple5);
                }
            }
        }
        arrayList.sort(new w4(3));
        return (IcTuple[]) arrayList.toArray(IcTuple.EMPTY_ARRAY);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) {
        String str;
        int i;
        int i2;
        String str2;
        int innerClassCount = this.header.getInnerClassCount();
        int[] iArrDecodeBandInt = decodeBandInt("ic_this_class", inputStream, Codec.UDELTA5, innerClassCount);
        String[] references = getReferences(iArrDecodeBandInt, this.cpClass);
        int[] iArrDecodeBandInt2 = decodeBandInt("ic_flags", inputStream, Codec.UNSIGNED5, innerClassCount);
        int iCountBit16 = SegmentUtils.countBit16(iArrDecodeBandInt2);
        int[] iArrDecodeBandInt3 = decodeBandInt("ic_outer_class", inputStream, Codec.DELTA5, iCountBit16);
        String[] strArr = new String[iCountBit16];
        int i3 = 0;
        for (int i4 = 0; i4 < iCountBit16; i4++) {
            int i5 = iArrDecodeBandInt3[i4];
            if (i5 == 0) {
                strArr[i4] = null;
            } else {
                strArr[i4] = this.cpClass[i5 - 1];
            }
        }
        int[] iArrDecodeBandInt4 = decodeBandInt("ic_name", inputStream, Codec.DELTA5, iCountBit16);
        String[] strArr2 = new String[iCountBit16];
        for (int i6 = 0; i6 < iCountBit16; i6++) {
            int i7 = iArrDecodeBandInt4[i6];
            if (i7 == 0) {
                strArr2[i6] = null;
            } else {
                strArr2[i6] = this.cpUTF8[i7 - 1];
            }
        }
        this.icAll = new IcTuple[references.length];
        int i8 = 0;
        while (i3 < references.length) {
            String str3 = references[i3];
            int i9 = iArrDecodeBandInt2[i3];
            int i10 = iArrDecodeBandInt[i3];
            if ((65536 & i9) != 0) {
                String str4 = strArr[i8];
                String str5 = strArr2[i8];
                int i11 = iArrDecodeBandInt3[i8] - 1;
                int i12 = iArrDecodeBandInt4[i8] - 1;
                i8++;
                i2 = i12;
                i = i11;
                str2 = str5;
                str = str4;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                str2 = null;
            }
            int i13 = i3;
            this.icAll[i13] = new IcTuple(str3, i9, str, str2, i10, i, i2, i13);
            i3 = i13 + 1;
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
        IcTuple[] icTuples = getIcTuples();
        this.thisClassToTuple = new HashMap(icTuples.length);
        this.outerClassToTuples = new HashMap(icTuples.length);
        for (IcTuple icTuple : icTuples) {
            if (this.thisClassToTuple.put(icTuple.thisClassString(), icTuple) != null) {
                k3.A("Collision detected in <thisClassString, IcTuple> mapping. There are at least two inner clases with the same name.");
                return;
            }
            if ((!icTuple.isAnonymous() && !icTuple.outerIsAnonymous()) || icTuple.nestedExplicitFlagSet()) {
                this.outerClassToTuples.computeIfAbsent(icTuple.outerClassString(), new g4(8)).add(icTuple);
            }
        }
    }
}
