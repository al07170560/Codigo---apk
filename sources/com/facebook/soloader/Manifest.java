package com.facebook.soloader;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UShort;

/* JADX INFO: loaded from: classes.dex */
public class Manifest {
    public final String arch;
    public final List<String> libs;

    Manifest(String arch, List<String> libs) {
        this.arch = arch;
        this.libs = Collections.unmodifiableList(libs);
    }

    public static Manifest read(InputStream input) throws IOException {
        return read(new DataInputStream(input));
    }

    public static Manifest read(DataInputStream data) throws IOException {
        String arch = readArch(data);
        int numOfLibs = data.readShort() & UShort.MAX_VALUE;
        ArrayList<String> libs = new ArrayList<>();
        for (int i = 0; i < numOfLibs; i++) {
            libs.add(readLib(data));
        }
        return new Manifest(arch, libs);
    }

    private static String readArch(DataInputStream data) throws IOException {
        int arch = data.readByte();
        switch (arch) {
            case 1:
                return MinElf.ISA.AARCH64;
            case 2:
                return MinElf.ISA.ARM;
            case 3:
                return MinElf.ISA.X86_64;
            case 4:
                return MinElf.ISA.X86;
            default:
                throw new RuntimeException("Unrecognized arch id: " + arch);
        }
    }

    private static String readLib(DataInputStream data) throws IOException {
        int nameLength = data.readShort() & UShort.MAX_VALUE;
        byte[] name = new byte[nameLength];
        data.readFully(name);
        return new String(name, StandardCharsets.UTF_8);
    }
}
