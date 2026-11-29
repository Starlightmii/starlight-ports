package org.apache.commons.compress.harmony.pack200;

import org.objectweb.asm.ClassReader;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Pack200ClassReader extends ClassReader {
    private boolean anySyntheticAttributes;
    private String fileName;
    private boolean lastConstantHadWideIndex;
    private int lastUnsignedShort;

    public Pack200ClassReader(byte[] bArr) {
        super(bArr);
    }

    public String getFileName() {
        return this.fileName;
    }

    public boolean hasSyntheticAttributes() {
        return this.anySyntheticAttributes;
    }

    public boolean lastConstantHadWideIndex() {
        return this.lastConstantHadWideIndex;
    }

    public Object readConst(int i, char[] cArr) {
        this.lastConstantHadWideIndex = i == this.lastUnsignedShort;
        return super.readConst(i, cArr);
    }

    public String readUTF8(int i, char[] cArr) {
        String utf8 = super.readUTF8(i, cArr);
        if (!this.anySyntheticAttributes && "Synthetic".equals(utf8)) {
            this.anySyntheticAttributes = true;
        }
        return utf8;
    }

    public int readUnsignedShort(int i) {
        int unsignedShort = super.readUnsignedShort(i);
        if (i <= 0 || this.b[i - 1] != 19) {
            this.lastUnsignedShort = -32768;
            return unsignedShort;
        }
        this.lastUnsignedShort = unsignedShort;
        return unsignedShort;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }
}
