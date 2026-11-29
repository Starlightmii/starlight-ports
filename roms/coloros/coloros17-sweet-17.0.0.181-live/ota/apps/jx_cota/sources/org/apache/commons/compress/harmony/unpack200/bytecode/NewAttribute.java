package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NewAttribute extends BCIRenumberedAttribute {
    private final List<Object> body;
    private final int layoutIndex;
    private final List<Integer> lengths;
    private ClassConstantPool pool;

    public static abstract class AbstractBcValue {
        int actualValue;

        private AbstractBcValue() {
        }

        public void setActualValue(int i7) {
            this.actualValue = i7;
        }
    }

    public static final class BCIndex extends AbstractBcValue {
        private final int index;

        public BCIndex(int i7) {
            super();
            this.index = i7;
        }
    }

    public static final class BCLength extends AbstractBcValue {
        private final int length;

        public BCLength(int i7) {
            super();
            this.length = i7;
        }
    }

    public static final class BCOffset extends AbstractBcValue {
        private int index;
        private final int offset;

        public BCOffset(int i7) {
            super();
            this.offset = i7;
        }

        public void setIndex(int i7) {
            this.index = i7;
        }
    }

    public NewAttribute(CPUTF8 cputf8, int i7) {
        super(cputf8);
        this.lengths = new ArrayList();
        this.body = new ArrayList();
        this.layoutIndex = i7;
    }

    public void addBCIndex(int i7, int i10) {
        this.lengths.add(Integer.valueOf(i7));
        this.body.add(new BCIndex(i10));
    }

    public void addBCLength(int i7, int i10) {
        this.lengths.add(Integer.valueOf(i7));
        this.body.add(new BCLength(i10));
    }

    public void addBCOffset(int i7, int i10) {
        this.lengths.add(Integer.valueOf(i7));
        this.body.add(new BCOffset(i10));
    }

    public void addInteger(int i7, long j) {
        this.lengths.add(Integer.valueOf(i7));
        this.body.add(Long.valueOf(j));
    }

    public void addToBody(int i7, Object obj) {
        this.lengths.add(Integer.valueOf(i7));
        this.body.add(obj);
    }

    public int getLayoutIndex() {
        return this.layoutIndex;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public int getLength() {
        Iterator<Integer> it = this.lengths.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public ClassFileEntry[] getNestedClassFileEntries() {
        Iterator<Object> it = this.body.iterator();
        int i7 = 1;
        int i10 = 1;
        while (it.hasNext()) {
            if (it.next() instanceof ClassFileEntry) {
                i10++;
            }
        }
        ClassFileEntry[] classFileEntryArr = new ClassFileEntry[i10];
        classFileEntryArr[0] = getAttributeName();
        for (Object obj : this.body) {
            if (obj instanceof ClassFileEntry) {
                classFileEntryArr[i7] = (ClassFileEntry) obj;
                i7++;
            }
        }
        return classFileEntryArr;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute
    public int[] getStartPCs() {
        return null;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute
    public void renumber(List<Integer> list) {
        if (this.renumbered) {
            return;
        }
        Object obj = null;
        for (Object obj2 : this.body) {
            if (obj2 instanceof BCIndex) {
                BCIndex bCIndex = (BCIndex) obj2;
                bCIndex.setActualValue(list.get(bCIndex.index).intValue());
            } else if (obj2 instanceof BCOffset) {
                BCOffset bCOffset = (BCOffset) obj2;
                if (obj instanceof BCIndex) {
                    int i7 = ((BCIndex) obj).index + bCOffset.offset;
                    bCOffset.setIndex(i7);
                    bCOffset.setActualValue(list.get(i7).intValue());
                } else if (obj instanceof BCOffset) {
                    int i10 = ((BCOffset) obj).index + bCOffset.offset;
                    bCOffset.setIndex(i10);
                    bCOffset.setActualValue(list.get(i10).intValue());
                } else {
                    bCOffset.setActualValue(list.get(bCOffset.offset).intValue());
                }
            } else if (obj2 instanceof BCLength) {
                BCLength bCLength = (BCLength) obj2;
                BCIndex bCIndex2 = (BCIndex) obj;
                bCLength.setActualValue(list.get(bCIndex2.index + bCLength.length).intValue() - bCIndex2.actualValue);
            }
            obj = obj2;
        }
        this.renumbered = true;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.Attribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public void resolve(ClassConstantPool classConstantPool) {
        super.resolve(classConstantPool);
        for (Object obj : this.body) {
            if (obj instanceof ClassFileEntry) {
                ((ClassFileEntry) obj).resolve(classConstantPool);
            }
        }
        this.pool = classConstantPool;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry
    public String toString() {
        return this.attributeName.underlyingString();
    }

    @Override // org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute, org.apache.commons.compress.harmony.unpack200.bytecode.Attribute
    public void writeBody(DataOutputStream dataOutputStream) throws IOException {
        long jLongValue;
        int iIndexOf;
        for (int i7 = 0; i7 < this.lengths.size(); i7++) {
            int iIntValue = this.lengths.get(i7).intValue();
            Object obj = this.body.get(i7);
            if (obj instanceof Long) {
                jLongValue = ((Long) obj).longValue();
            } else {
                if (obj instanceof ClassFileEntry) {
                    iIndexOf = this.pool.indexOf((ClassFileEntry) obj);
                } else if (obj instanceof AbstractBcValue) {
                    iIndexOf = ((AbstractBcValue) obj).actualValue;
                } else {
                    jLongValue = 0;
                }
                jLongValue = iIndexOf;
            }
            if (iIntValue == 1) {
                dataOutputStream.writeByte((int) jLongValue);
            } else if (iIntValue == 2) {
                dataOutputStream.writeShort((int) jLongValue);
            } else if (iIntValue == 4) {
                dataOutputStream.writeInt((int) jLongValue);
            } else if (iIntValue == 8) {
                dataOutputStream.writeLong(jLongValue);
            }
        }
    }
}
