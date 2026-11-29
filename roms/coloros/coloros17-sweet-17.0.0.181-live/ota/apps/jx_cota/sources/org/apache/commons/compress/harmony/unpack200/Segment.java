package org.apache.commons.compress.harmony.unpack200;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.zip.g;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPField;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPMethod;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFile;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.InnerClassesAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.SourceFileAttribute;
import org.apache.commons.io.input.BoundedInputStream;

/* JADX INFO: loaded from: classes.dex */
public class Segment {
    public static final int LOG_LEVEL_QUIET = 0;
    public static final int LOG_LEVEL_STANDARD = 1;
    public static final int LOG_LEVEL_VERBOSE = 2;
    private AttrDefinitionBands attrDefinitionBands;
    private BcBands bcBands;
    private ClassBands classBands;
    private byte[][] classFilesContents;
    private CpBands cpBands;
    private boolean deflateHint;
    private boolean doPreRead;
    private FileBands fileBands;
    private boolean[] fileDeflate;
    private boolean[] fileIsClass;
    private SegmentHeader header;
    private IcBands icBands;
    private InputStream internalBuffer;
    private int logLevel;
    private PrintWriter logStream;
    private boolean overrideDeflateHint;

    private ClassFile buildClassFile(int i7) {
        int i10;
        ClassFile classFile = new ClassFile();
        int[] classVersionMajor = this.classBands.getClassVersionMajor();
        int[] classVersionMinor = this.classBands.getClassVersionMinor();
        if (classVersionMajor != null) {
            classFile.major = classVersionMajor[i7];
            classFile.minor = classVersionMinor[i7];
        } else {
            classFile.major = this.header.getDefaultClassMajorVersion();
            classFile.minor = this.header.getDefaultClassMinorVersion();
        }
        ClassConstantPool classConstantPool = classFile.pool;
        int i11 = this.classBands.getClassThisInts()[i7];
        String str = this.cpBands.getCpClass()[i11];
        int iLastIndexOf = str.lastIndexOf("/") + 1;
        ArrayList<Attribute> arrayList = this.classBands.getClassAttributes()[i7];
        int size = arrayList.size();
        int i12 = 0;
        SourceFileAttribute sourceFileAttribute = null;
        while (i12 < size) {
            Attribute attribute = arrayList.get(i12);
            i12++;
            Attribute attribute2 = attribute;
            if (attribute2.isSourceFileAttribute()) {
                sourceFileAttribute = (SourceFileAttribute) attribute2;
            }
        }
        if (sourceFileAttribute != null) {
            classFile.attributes = new Attribute[]{(Attribute) classConstantPool.add(sourceFileAttribute)};
        } else if (this.attrDefinitionBands.getAttributeDefinitionMap().getAttributeLayout(AttributeLayout.ATTRIBUTE_SOURCE_FILE, 0).matches(this.classBands.getRawClassFlags()[i7])) {
            int i13 = -1;
            for (int i14 = 0; i14 < str.length(); i14++) {
                if (str.charAt(i14) <= '$') {
                    i13 = i14;
                }
            }
            classFile.attributes = new Attribute[]{(Attribute) classConstantPool.add(new SourceFileAttribute(this.cpBands.cpUTF8Value((i13 <= -1 || iLastIndexOf > i13) ? str.substring(iLastIndexOf) + ".java" : str.substring(iLastIndexOf, i13) + ".java", false)))};
        } else {
            classFile.attributes = new Attribute[0];
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            Attribute attribute3 = arrayList.get(i15);
            if (!attribute3.isSourceFileAttribute()) {
                arrayList2.add(attribute3);
            }
        }
        Attribute[] attributeArr = classFile.attributes;
        Attribute[] attributeArr2 = new Attribute[arrayList2.size() + attributeArr.length];
        classFile.attributes = attributeArr2;
        System.arraycopy(attributeArr, 0, attributeArr2, 0, attributeArr.length);
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            Attribute attribute4 = (Attribute) arrayList2.get(i16);
            classConstantPool.add(attribute4);
            classFile.attributes[attributeArr.length + i16] = attribute4;
        }
        ClassFileEntry classFileEntryAdd = classConstantPool.add(this.cpBands.cpClassValue(i11));
        ClassFileEntry classFileEntryAdd2 = classConstantPool.add(this.cpBands.cpClassValue(this.classBands.getClassSuperInts()[i7]));
        int length = this.classBands.getClassInterfacesInts()[i7].length;
        ClassFileEntry[] classFileEntryArr = new ClassFileEntry[length];
        for (int i17 = 0; i17 < length; i17++) {
            classFileEntryArr[i17] = classConstantPool.add(this.cpBands.cpClassValue(this.classBands.getClassInterfacesInts()[i7][i17]));
        }
        int i18 = this.classBands.getClassFieldCount()[i7];
        ClassFileEntry[] classFileEntryArr2 = new ClassFileEntry[i18];
        for (int i19 = 0; i19 < i18; i19++) {
            int i20 = this.classBands.getFieldDescrInts()[i7][i19];
            classFileEntryArr2[i19] = classConstantPool.add(new CPField(this.cpBands.cpUTF8Value(this.cpBands.getCpDescriptorNameInts()[i20]), this.cpBands.cpSignatureValue(this.cpBands.getCpDescriptorTypeInts()[i20]), this.classBands.getFieldFlags()[i7][i19], this.classBands.getFieldAttributes()[i7][i19]));
        }
        int i21 = this.classBands.getClassMethodCount()[i7];
        ClassFileEntry[] classFileEntryArr3 = new ClassFileEntry[i21];
        for (int i22 = 0; i22 < i21; i22++) {
            int i23 = this.classBands.getMethodDescrInts()[i7][i22];
            classFileEntryArr3[i22] = classConstantPool.add(new CPMethod(this.cpBands.cpUTF8Value(this.cpBands.getCpDescriptorNameInts()[i23]), this.cpBands.cpSignatureValue(this.cpBands.getCpDescriptorTypeInts()[i23]), this.classBands.getMethodFlags()[i7][i22], this.classBands.getMethodAttributes()[i7][i22]));
        }
        classConstantPool.addNestedEntries();
        IcTuple[] icTupleArr = getClassBands().getIcLocal()[i7];
        boolean z10 = icTupleArr != null;
        InnerClassesAttribute innerClassesAttribute = new InnerClassesAttribute(AttributeLayout.ATTRIBUTE_INNER_CLASSES);
        IcTuple[] relevantIcTuples = getIcBands().getRelevantIcTuples(str, classConstantPool);
        Iterator<IcTuple> it = computeIcStored(icTupleArr, relevantIcTuples).iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            IcTuple next = it.next();
            int iThisClassIndex = next.thisClassIndex();
            boolean z12 = z10;
            int iOuterClassIndex = next.outerClassIndex();
            ClassFileEntry[] classFileEntryArr4 = classFileEntryArr;
            int iSimpleClassNameIndex = next.simpleClassNameIndex();
            Iterator<IcTuple> it2 = it;
            String strThisClassString = next.thisClassString();
            ClassFileEntry[] classFileEntryArr5 = classFileEntryArr3;
            String strOuterClassString = next.outerClassString();
            ClassFileEntry[] classFileEntryArr6 = classFileEntryArr2;
            String strSimpleClassName = next.simpleClassName();
            int i24 = length;
            CPClass cPClassCpClassValue = iThisClassIndex != -1 ? this.cpBands.cpClassValue(iThisClassIndex) : this.cpBands.cpClassValue(strThisClassString);
            CPUTF8 cputf8CpUTF8Value = next.isAnonymous() ? null : iSimpleClassNameIndex != -1 ? this.cpBands.cpUTF8Value(iSimpleClassNameIndex) : this.cpBands.cpUTF8Value(strSimpleClassName);
            innerClassesAttribute.addInnerClassesEntry(cPClassCpClassValue, next.isMember() ? iOuterClassIndex != -1 ? this.cpBands.cpClassValue(iOuterClassIndex) : this.cpBands.cpClassValue(strOuterClassString) : null, cputf8CpUTF8Value, next.F);
            z10 = z12;
            classFileEntryArr = classFileEntryArr4;
            it = it2;
            classFileEntryArr3 = classFileEntryArr5;
            classFileEntryArr2 = classFileEntryArr6;
            length = i24;
            z11 = true;
        }
        int i25 = length;
        ClassFileEntry[] classFileEntryArr7 = classFileEntryArr3;
        boolean z13 = z10;
        ClassFileEntry[] classFileEntryArr8 = classFileEntryArr;
        ClassFileEntry[] classFileEntryArr9 = classFileEntryArr2;
        if (z13 && icTupleArr.length == 0) {
            z11 = false;
        }
        if (!z13 && relevantIcTuples.length == 0) {
            z11 = false;
        }
        if (z11) {
            Attribute[] attributeArr3 = classFile.attributes;
            int length2 = attributeArr3.length;
            Attribute[] attributeArr4 = new Attribute[length2 + 1];
            i10 = 0;
            System.arraycopy(attributeArr3, 0, attributeArr4, 0, attributeArr3.length);
            attributeArr4[length2] = innerClassesAttribute;
            classFile.attributes = attributeArr4;
            classConstantPool.addWithNestedEntries(innerClassesAttribute);
        } else {
            i10 = 0;
        }
        classConstantPool.resolve(this);
        classFile.accessFlags = (int) this.classBands.getClassFlags()[i7];
        classFile.thisClass = classConstantPool.indexOf(classFileEntryAdd);
        classFile.superClass = classConstantPool.indexOf(classFileEntryAdd2);
        classFile.interfaces = new int[i25];
        for (int i26 = i10; i26 < i25; i26++) {
            classFile.interfaces[i26] = classConstantPool.indexOf(classFileEntryArr8[i26]);
        }
        classFile.fields = classFileEntryArr9;
        classFile.methods = classFileEntryArr7;
        return classFile;
    }

    private List<IcTuple> computeIcStored(IcTuple[] icTupleArr, IcTuple[] icTupleArr2) {
        ArrayList arrayList = new ArrayList(icTupleArr2.length);
        ArrayList arrayList2 = new ArrayList(icTupleArr2.length);
        HashSet hashSet = new HashSet(icTupleArr2.length);
        if (icTupleArr != null) {
            for (IcTuple icTuple : icTupleArr) {
                if (hashSet.add(icTuple)) {
                    arrayList.add(icTuple);
                }
            }
        }
        for (IcTuple icTuple2 : icTupleArr2) {
            if (hashSet.add(icTuple2)) {
                arrayList.add(icTuple2);
            } else {
                arrayList2.add(icTuple2);
            }
        }
        arrayList2.forEach(new g(arrayList, 3));
        return arrayList;
    }

    private void parseSegment() throws IOException {
        this.header.unpack();
        this.cpBands.unpack();
        this.attrDefinitionBands.unpack();
        this.icBands.unpack();
        this.classBands.unpack();
        this.bcBands.unpack();
        this.fileBands.unpack();
        int numberOfFiles = this.header.getNumberOfFiles();
        String[] fileName = this.fileBands.getFileName();
        int[] fileOptions = this.fileBands.getFileOptions();
        SegmentOptions options = this.header.getOptions();
        this.classFilesContents = new byte[numberOfFiles][];
        this.fileDeflate = new boolean[numberOfFiles];
        this.fileIsClass = new boolean[numberOfFiles];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int i7 = 0;
        for (int i10 = 0; i10 < numberOfFiles; i10++) {
            String str = fileName[i10];
            boolean z10 = true;
            boolean z11 = str == null || str.isEmpty();
            boolean z12 = (fileOptions[i10] & 2) == 2 || z11;
            if (z12 && z11) {
                fileName[i10] = a0.c.q(new StringBuilder(), this.cpBands.getCpClass()[this.classBands.getClassThisInts()[i7]], ".class");
            }
            if (this.overrideDeflateHint) {
                this.fileDeflate[i10] = this.deflateHint;
            } else {
                boolean[] zArr = this.fileDeflate;
                if ((fileOptions[i10] & 1) != 1 && !options.shouldDeflate()) {
                    z10 = false;
                }
                zArr[i10] = z10;
            }
            this.fileIsClass[i10] = z12;
            if (z12) {
                buildClassFile(i7).write(dataOutputStream);
                dataOutputStream.flush();
                this.classFilesContents[i7] = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.reset();
                i7++;
            }
        }
    }

    private void readSegment(InputStream inputStream) throws IOException {
        log(2, "-------");
        CpBands cpBands = new CpBands(this);
        this.cpBands = cpBands;
        cpBands.read(inputStream);
        AttrDefinitionBands attrDefinitionBands = new AttrDefinitionBands(this);
        this.attrDefinitionBands = attrDefinitionBands;
        attrDefinitionBands.read(inputStream);
        IcBands icBands = new IcBands(this);
        this.icBands = icBands;
        icBands.read(inputStream);
        ClassBands classBands = new ClassBands(this);
        this.classBands = classBands;
        classBands.read(inputStream);
        BcBands bcBands = new BcBands(this);
        this.bcBands = bcBands;
        bcBands.read(inputStream);
        FileBands fileBands = new FileBands(this);
        this.fileBands = fileBands;
        fileBands.read(inputStream);
        this.fileBands.processFileBits();
    }

    public AttrDefinitionBands getAttrDefinitionBands() {
        return this.attrDefinitionBands;
    }

    public ClassBands getClassBands() {
        return this.classBands;
    }

    public SegmentConstantPool getConstantPool() {
        return this.cpBands.getConstantPool();
    }

    public CpBands getCpBands() {
        return this.cpBands;
    }

    public IcBands getIcBands() {
        return this.icBands;
    }

    public SegmentHeader getSegmentHeader() {
        return this.header;
    }

    public void log(int i7, String str) {
        if (this.logLevel >= i7) {
            this.logStream.println(str);
        }
    }

    public void overrideDeflateHint(boolean z10) {
        this.overrideDeflateHint = true;
        this.deflateHint = z10;
    }

    public void setLogLevel(int i7) {
        this.logLevel = i7;
    }

    public void setLogStream(OutputStream outputStream) {
        this.logStream = new PrintWriter((Writer) new OutputStreamWriter(outputStream, Charset.defaultCharset()), false);
    }

    public void setPreRead(boolean z10) {
        this.doPreRead = z10;
    }

    public void unpack(InputStream inputStream, JarOutputStream jarOutputStream) throws IOException {
        unpackRead(inputStream);
        unpackProcess();
        unpackWrite(jarOutputStream);
    }

    public void unpackProcess() throws IOException {
        InputStream inputStream = this.internalBuffer;
        if (inputStream != null) {
            readSegment(inputStream);
        }
        parseSegment();
    }

    public void unpackRead(InputStream inputStream) throws IOException {
        BoundedInputStream boundedInputStreamNewBoundedInputStream = Pack200UnpackerAdapter.newBoundedInputStream(inputStream);
        SegmentHeader segmentHeader = new SegmentHeader(this);
        this.header = segmentHeader;
        segmentHeader.read(boundedInputStreamNewBoundedInputStream);
        int archiveSize = ((int) this.header.getArchiveSize()) - this.header.getArchiveSizeOffset();
        if (!this.doPreRead || this.header.getArchiveSize() == 0) {
            readSegment(boundedInputStreamNewBoundedInputStream);
            return;
        }
        byte[] bArr = new byte[archiveSize];
        boundedInputStreamNewBoundedInputStream.read(bArr);
        this.internalBuffer = new BufferedInputStream(new ByteArrayInputStream(bArr));
    }

    public void unpackWrite(JarOutputStream jarOutputStream) throws IOException {
        writeJar(jarOutputStream);
        PrintWriter printWriter = this.logStream;
        if (printWriter != null) {
            printWriter.close();
        }
    }

    public void writeJar(JarOutputStream jarOutputStream) throws IOException {
        String[] fileName = this.fileBands.getFileName();
        int[] fileModtime = this.fileBands.getFileModtime();
        long[] fileSize = this.fileBands.getFileSize();
        byte[][] fileBits = this.fileBands.getFileBits();
        int numberOfFiles = this.header.getNumberOfFiles();
        long archiveModtime = this.header.getArchiveModtime();
        int i7 = 0;
        int i10 = 0;
        while (i7 < numberOfFiles) {
            String str = fileName[i7];
            long j = (((long) fileModtime[i7]) + archiveModtime) * 1000;
            boolean z10 = this.fileDeflate[i7];
            JarEntry jarEntry = new JarEntry(str);
            if (z10) {
                jarEntry.setMethod(8);
                fileName = fileName;
                fileModtime = fileModtime;
            } else {
                jarEntry.setMethod(0);
                CRC32 crc32 = new CRC32();
                if (this.fileIsClass[i7]) {
                    crc32.update(this.classFilesContents[i10]);
                    jarEntry.setSize(this.classFilesContents[i10].length);
                } else {
                    crc32.update(fileBits[i7]);
                    jarEntry.setSize(fileSize[i7]);
                }
                jarEntry.setCrc(crc32.getValue());
            }
            jarEntry.setTime(j - ((long) TimeZone.getDefault().getRawOffset()));
            jarOutputStream.putNextEntry(jarEntry);
            if (this.fileIsClass[i7]) {
                jarEntry.setSize(this.classFilesContents[i10].length);
                jarOutputStream.write(this.classFilesContents[i10]);
                i10++;
            } else {
                jarEntry.setSize(fileSize[i7]);
                jarOutputStream.write(fileBits[i7]);
            }
            i7++;
            fileName = fileName;
            fileModtime = fileModtime;
        }
    }
}
