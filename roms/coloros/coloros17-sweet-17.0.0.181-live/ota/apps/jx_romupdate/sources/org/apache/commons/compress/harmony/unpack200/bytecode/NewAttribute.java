package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class NewAttribute extends BCIRenumberedAttribute {
    private final List<Object> body;
    private final int layoutIndex;
    private final List<Integer> lengths;
    private ClassConstantPool pool;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static abstract class a {
        int actualValue;

        private a() {
        }

        public void setActualValue(int i) {
            this.actualValue = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class b extends a {
        private final int index;

        public b(int i) {
            super();
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class c extends a {
        private final int length;

        public c(int i) {
            super();
            this.length = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class d extends a {
        private int index;
        private final int offset;

        public d(int i) {
            super();
            this.offset = i;
        }

        public void setIndex(int i) {
            this.index = i;
        }
    }

    public NewAttribute(CPUTF8 cputf8, int i) {
        super(cputf8);
        this.lengths = new ArrayList();
        this.body = new ArrayList();
        this.layoutIndex = i;
    }

    public void addBCIndex(int i, int i2) {
        this.lengths.add(Integer.valueOf(i));
        this.body.add(new b(i2));
    }

    public void addBCLength(int i, int i2) {
        this.lengths.add(Integer.valueOf(i));
        this.body.add(new c(i2));
    }

    public void addBCOffset(int i, int i2) {
        this.lengths.add(Integer.valueOf(i));
        this.body.add(new d(i2));
    }

    public void addInteger(int i, long j) {
        this.lengths.add(Integer.valueOf(i));
        this.body.add(Long.valueOf(j));
    }

    public void addToBody(int i, Object obj) {
        this.lengths.add(Integer.valueOf(i));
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
        int i = 1;
        int i2 = 1;
        while (it.hasNext()) {
            if (it.next() instanceof ClassFileEntry) {
                i2++;
            }
        }
        ClassFileEntry[] classFileEntryArr = new ClassFileEntry[i2];
        classFileEntryArr[0] = getAttributeName();
        for (Object obj : this.body) {
            if (obj instanceof ClassFileEntry) {
                classFileEntryArr[i] = (ClassFileEntry) obj;
                i++;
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
            if (obj2 instanceof b) {
                b bVar = (b) obj2;
                bVar.setActualValue(list.get(bVar.index).intValue());
            } else if (obj2 instanceof d) {
                d dVar = (d) obj2;
                if (obj instanceof b) {
                    int i = dVar.offset + ((b) obj).index;
                    dVar.setIndex(i);
                    dVar.setActualValue(list.get(i).intValue());
                } else if (obj instanceof d) {
                    int i2 = dVar.offset + ((d) obj).index;
                    dVar.setIndex(i2);
                    dVar.setActualValue(list.get(i2).intValue());
                } else {
                    dVar.setActualValue(list.get(dVar.offset).intValue());
                }
            } else if (obj2 instanceof c) {
                c cVar = (c) obj2;
                b bVar2 = (b) obj;
                cVar.setActualValue(list.get(cVar.length + bVar2.index).intValue() - bVar2.actualValue);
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
        for (int i = 0; i < this.lengths.size(); i++) {
            int iIntValue = this.lengths.get(i).intValue();
            Object obj = this.body.get(i);
            if (obj instanceof Long) {
                jLongValue = ((Long) obj).longValue();
            } else {
                if (obj instanceof ClassFileEntry) {
                    iIndexOf = this.pool.indexOf((ClassFileEntry) obj);
                } else if (obj instanceof a) {
                    iIndexOf = ((a) obj).actualValue;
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
