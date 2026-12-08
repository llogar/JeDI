/*
 * JeDI - open source Slovenian eOI javacard implementation
 * Copyright (C) 2026 Luka Logar
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package si.llogar.jedi;

final class P15DataPinless {
    private P15DataPinless() {}
    static byte[] ODF;
    static byte[] TOKEN_INFO;
    static byte[] TRUSTED_CDF;
    static byte[] CERT_SIGN_AUTH;
    static byte[] CERT_SIGN;
    static byte[] CERT_CA1;
    static byte[] DATA_0;
    static byte[] DATA_1;
    static void initialize() {
        P15DataPinlessODF.initialize();
        ODF = P15DataPinlessODF.DATA;
        P15DataPinlessTOKEN_INFO.initialize();
        TOKEN_INFO = P15DataPinlessTOKEN_INFO.DATA;
        P15DataPinlessTRUSTED_CDF.initialize();
        TRUSTED_CDF = P15DataPinlessTRUSTED_CDF.DATA;
        P15DataPinlessCERT_SIGN_AUTH.initialize();
        CERT_SIGN_AUTH = P15DataPinlessCERT_SIGN_AUTH.DATA;
        P15DataPinlessCERT_SIGN.initialize();
        CERT_SIGN = P15DataPinlessCERT_SIGN.DATA;
        P15DataPinlessCERT_CA1.initialize();
        CERT_CA1 = P15DataPinlessCERT_CA1.DATA;
        P15DataPinlessDATA_0.initialize();
        DATA_0 = P15DataPinlessDATA_0.DATA;
        P15DataPinlessDATA_1.initialize();
        DATA_1 = P15DataPinlessDATA_1.DATA;
    }
}

final class P15DataPinlessODF {
    private P15DataPinlessODF() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0xA806, (short)0x3004, (short)0x0402, (short)0x7001, (short)0xA006, (short)0x3004, (short)0x0402, (short)0x7002, (short)0xA106, (short)0x3004, (short)0x0402, (short)0x7004,
        (short)0xA306, (short)0x3004, (short)0x0402, (short)0x7003, (short)0xA406, (short)0x3004, (short)0x0402, (short)0x7005, (short)0xA706, (short)0x3004, (short)0x0402, (short)0x7006
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[148];
        write0(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(0 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessTOKEN_INFO {
    private P15DataPinlessTOKEN_INFO() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x303E, (short)0x0201, (short)0x0104, (short)0x0A93, (short)0x9230, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x300C, (short)0x034E, (short)0x5850, (short)0x8012,
        (short)0x5072, (short)0x696A, (short)0x6176, (short)0x6120, (short)0x6272, (short)0x657A, (short)0x2050, (short)0x494E, (short)0x2D61, (short)0x0302, (short)0x04A0, (short)0xA510,
        (short)0x180E, (short)0x3230, (short)0x3232, (short)0x3034, (short)0x3031, (short)0x3930, (short)0x3734, (short)0x3035
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[164];
        write0(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)64) b[(short)(0 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessTRUSTED_CDF {
    private P15DataPinlessTRUSTED_CDF() {}
    static byte[] DATA;
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[0];
        DATA = b;
    }
}

final class P15DataPinlessCERT_SIGN_AUTH {
    private P15DataPinlessCERT_SIGN_AUTH() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x04F1, (short)0x3082, (short)0x0476, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x1446, (short)0x8C9E, (short)0xE761, (short)0xD939, (short)0xFD35,
        (short)0xB38F, (short)0x0D7C, (short)0x5A67, (short)0x9C6E, (short)0x6042, (short)0x3830, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6731, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x2130,
        (short)0x1F06, (short)0x0355, (short)0x0403, (short)0x0C18, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x204E, (short)0x697A,
        (short)0x6B61, (short)0x2072, (short)0x6176, (short)0x656E, (short)0x301E, (short)0x170D, (short)0x3232, (short)0x3034, (short)0x3035, (short)0x3039, (short)0x3235, (short)0x3434,
        (short)0x5A17, (short)0x0D33, (short)0x3230, (short)0x3332, (short)0x3932, (short)0x3335, (short)0x3935, (short)0x395A, (short)0x3081, (short)0xC931, (short)0x0B30, (short)0x0906,
        (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x3112, (short)0x3010, (short)0x0603, (short)0x5504, (short)0x080C, (short)0x0953, (short)0x6C6F, (short)0x7665,
        (short)0x6E69, (short)0x6A61, (short)0x311B, (short)0x3019, (short)0x0603, (short)0x5504, (short)0x0B0C, (short)0x1245, (short)0x2D6F, (short)0x7365, (short)0x626E, (short)0x6120,
        (short)0x697A, (short)0x6B61, (short)0x7A6E, (short)0x6963, (short)0x6131, (short)0x2230, (short)0x2006, (short)0x0355, (short)0x040B, (short)0x0C19, (short)0x4E69, (short)0x7A6B,
        (short)0x6120, (short)0x7261, (short)0x7665, (short)0x6E20, (short)0x7A61, (short)0x6E65, (short)0x736C, (short)0x6A69, (short)0x766F, (short)0x7374, (short)0x6931, (short)0x0E30,
        (short)0x0C06, (short)0x0355, (short)0x0404, (short)0x0C05, (short)0x4E6F, (short)0x7661, (short)0x6B31, (short)0x0D30, (short)0x0B06, (short)0x0355, (short)0x042A, (short)0x0C04,
        (short)0x4672, (short)0x616E, (short)0x3116, (short)0x3014, (short)0x0603, (short)0x5504, (short)0x0513, (short)0x0D34, (short)0x3030, (short)0x3036, (short)0x3434, (short)0x3034,
        (short)0x3330, (short)0x3331, (short)0x312E, (short)0x302C, (short)0x0603, (short)0x5504, (short)0x030C, (short)0x2546, (short)0x7261, (short)0x6E20, (short)0x4E6F, (short)0x7661,
        (short)0x6B20, (short)0x2865, (short)0x4F49, (short)0x202D, (short)0x2070, (short)0x7269, (short)0x6A61, (short)0x7661, (short)0x2062, (short)0x7265, (short)0x7A20, (short)0x5049,
        (short)0x4E2D, (short)0x6129, (short)0x3076, (short)0x3010, (short)0x0607, (short)0x2A86, (short)0x48CE, (short)0x3D02, (short)0x0106, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x04D3, (short)0xC08F, (short)0x65FE, (short)0x8165, (short)0x4E35, (short)0x6447, (short)0xC18B, (short)0x63F2, (short)0x99DB, (short)0xFD38, (short)0x9851, (short)0x6127,
        (short)0x811F, (short)0x8939, (short)0x9A9B, (short)0xC885, (short)0xC29E, (short)0xAB03, (short)0x2679, (short)0x0C0E, (short)0x296A, (short)0x8F58, (short)0xC3A7, (short)0x59F6,
        (short)0xD017, (short)0x5D7B, (short)0x7809, (short)0x9E64, (short)0xE9E5, (short)0x7582, (short)0xA71D, (short)0xA4E5, (short)0xBA6B, (short)0x9563, (short)0xB878, (short)0xACD0,
        (short)0xF459, (short)0x86F3, (short)0x5BB4, (short)0x80FC, (short)0x6C69, (short)0xA499, (short)0x8065, (short)0x7A11, (short)0x16B6, (short)0xB929, (short)0xFCBD, (short)0x707E,
        (short)0x1DA3, (short)0x8202, (short)0x7E30, (short)0x8202, (short)0x7A30, (short)0x0C06, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0230
    };
    private static final short[] RUN3 = new short[] {
        (short)0x301F, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x1830, (short)0x1680, (short)0x14AC, (short)0x0D59, (short)0x8EA5, (short)0xF234, (short)0x6204, (short)0xD668,
        (short)0x802E, (short)0xDB6F, (short)0xD8DE, (short)0x6DF1, (short)0x9030, (short)0x8185, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0101, (short)0x0479,
        (short)0x3077, (short)0x3048, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3002, (short)0x863C, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73,
        (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6461, (short)0x7461, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6372, (short)0x742F,
        (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D65, (short)0x6964, (short)0x2D6E, (short)0x697A, (short)0x6B61, (short)0x2D72, (short)0x6176, (short)0x656E,
        (short)0x2E63, (short)0x6572, (short)0x302B, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3001, (short)0x861F, (short)0x6874, (short)0x7470, (short)0x3A2F,
        (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6F63, (short)0x7370, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6569,
        (short)0x6430, (short)0x4706, (short)0x0355, (short)0x1D20, (short)0x0440, (short)0x303E, (short)0x303C, (short)0x060A, (short)0x2B06, (short)0x0104, (short)0x01AF, (short)0x590C,
        (short)0x0101, (short)0x302E, (short)0x302C, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0201, (short)0x1620, (short)0x6874, (short)0x7470, (short)0x733A,
        (short)0x2F2F, (short)0x7777, (short)0x772E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370,
        (short)0x732F, (short)0x3013, (short)0x0603, (short)0x551D, (short)0x2504, (short)0x0C30, (short)0x0A06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0703, (short)0x0230,
        (short)0x4D06, (short)0x0355, (short)0x1D1F, (short)0x0446, (short)0x3044, (short)0x3042, (short)0xA040, (short)0xA03E, (short)0x863C, (short)0x6874, (short)0x7470, (short)0x3A2F,
        (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6461, (short)0x7461, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6372,
        (short)0x6C2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D65, (short)0x6964, (short)0x2D6E, (short)0x697A, (short)0x6B61, (short)0x2D72, (short)0x6176,
        (short)0x656E, (short)0x2E63, (short)0x726C, (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x143B, (short)0x1DB1, (short)0x149F, (short)0x3713,
        (short)0xFF05, (short)0xA1D7, (short)0x2528, (short)0xE559, (short)0xF6EB, (short)0x8B58, (short)0xFE30, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101, (short)0xFF04,
        (short)0x0403, (short)0x0207, (short)0x8030, (short)0x6506, (short)0x0D2B, (short)0x0601, (short)0x0401, (short)0x83C9, (short)0x2801, (short)0x0101, (short)0x0201, (short)0x0454,
        (short)0x1652, (short)0x6874, (short)0x7470, (short)0x7325, (short)0x3341, (short)0x2532, (short)0x4625, (short)0x3246, (short)0x7773, (short)0x2E73, (short)0x692D, (short)0x7472,
        (short)0x7573, (short)0x742E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2532, (short)0x4665, (short)0x7365, (short)0x692D, (short)0x6765, (short)0x7425, (short)0x3346,
        (short)0x736E, (short)0x2533, (short)0x4434, (short)0x3030, (short)0x3036, (short)0x3434, (short)0x3034, (short)0x3330, (short)0x3332, (short)0x2532, (short)0x3663, (short)0x6125,
        (short)0x3344, (short)0x6569, (short)0x642D, (short)0x6361, (short)0x2D6C, (short)0x6F77, (short)0x307E, (short)0x060D, (short)0x2B06, (short)0x0104, (short)0x0183, (short)0xC928,
        (short)0x0101, (short)0x0103, (short)0x0104, (short)0x6D16, (short)0x6B68, (short)0x7474, (short)0x7073, (short)0x2533, (short)0x4125, (short)0x3246, (short)0x2532, (short)0x4677,
        (short)0x732E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x6925, (short)0x3246, (short)0x6573, (short)0x6569,
        (short)0x2D76, (short)0x616C, (short)0x6964, (short)0x6174, (short)0x6525, (short)0x3346, (short)0x736E, (short)0x2533, (short)0x4434, (short)0x3030, (short)0x3036, (short)0x3434,
        (short)0x3034, (short)0x3330, (short)0x3332, (short)0x2532, (short)0x3663, (short)0x6125, (short)0x3344, (short)0x6569, (short)0x642D, (short)0x6361, (short)0x2D6C, (short)0x6F77,
        (short)0x2532, (short)0x3665, (short)0x7365, (short)0x6925, (short)0x3344, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x3030, (short)0x300A, (short)0x0608,
        (short)0x2A86, (short)0x48CE, (short)0x3D04, (short)0x0303, (short)0x0369
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3066, (short)0x0231
    };
    private static final short[] RUN5 = new short[] {
        (short)0xAF18, (short)0x15AB, (short)0x4664, (short)0x1CDC, (short)0xBFCB, (short)0x24AF, (short)0x13EB, (short)0x8B1E, (short)0x8CDF, (short)0x6F0D, (short)0xB174, (short)0xB19B,
        (short)0xFB02, (short)0x5DDF, (short)0xA8DD, (short)0x9863, (short)0x77F6, (short)0x8A5E, (short)0xF40A, (short)0x16BC, (short)0x8DB7, (short)0xF8F5, (short)0x9078, (short)0xA7D5,
        (short)0x0231
    };
    private static final short[] RUN6 = new short[] {
        (short)0xC814, (short)0xA73D, (short)0x283A, (short)0x69E8, (short)0x0E4A, (short)0xBFE4, (short)0x264B, (short)0x47CF, (short)0x807D, (short)0x8B3E, (short)0x0B62, (short)0xF2FC,
        (short)0x4F3A, (short)0xA047, (short)0x110B, (short)0xD529, (short)0xE547, (short)0x0F96, (short)0x1B1E, (short)0x1B3C, (short)0x6689, (short)0x8879, (short)0x18EC, (short)0x3502
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[1269];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)406) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(407 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(407 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(411 + p++)] = (byte)(w >> 8);
            if (p < (short)118) b[(short)(411 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(530 + p++)] = (byte)(w >> 8);
            if (p < (short)634) b[(short)(530 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(1165 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(1165 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(1170 + p++)] = (byte)(w >> 8);
            if (p < (short)50) b[(short)(1170 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(1221 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(1221 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessCERT_SIGN {
    private P15DataPinlessCERT_SIGN() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x037A, (short)0x3082, (short)0x0301, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x1476, (short)0x0514, (short)0x5C85, (short)0xCCD2, (short)0xCCF9,
        (short)0x01CD, (short)0xAA55, (short)0xDC11, (short)0xAD18, (short)0x3032, (short)0x7230, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30,
        (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F,
        (short)0x7430, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3331, (short)0x3831, (short)0x3132, (short)0x3633, (short)0x315A, (short)0x170D, (short)0x3432, (short)0x3036,
        (short)0x3135, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x6731, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349,
        (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F,
        (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31,
        (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x2130, (short)0x1F06, (short)0x0355, (short)0x0403, (short)0x0C18, (short)0x5349, (short)0x2D54, (short)0x5255,
        (short)0x5354, (short)0x2065, (short)0x4944, (short)0x204E, (short)0x697A, (short)0x6B61, (short)0x2072, (short)0x6176, (short)0x656E, (short)0x3076, (short)0x3010, (short)0x0607,
        (short)0x2A86, (short)0x48CE, (short)0x3D02, (short)0x0106, (short)0x052B, (short)0x8104
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x04E5, (short)0x7867, (short)0x5D55, (short)0x4786, (short)0xC8C7, (short)0xC98D, (short)0x7C0F, (short)0x5B68, (short)0x7890, (short)0x9E51, (short)0xFF93, (short)0xE072,
        (short)0x8537, (short)0xB501, (short)0x231D, (short)0x453B, (short)0x3FF5, (short)0x1F68, (short)0x7651, (short)0x1B84, (short)0xFE0C, (short)0x908F, (short)0xE022, (short)0x71FC,
        (short)0x5075, (short)0xC831, (short)0xA7DE, (short)0x7336, (short)0x6D57, (short)0x1A1A, (short)0x5DC1, (short)0xE332, (short)0x186A, (short)0xB1E9, (short)0x0E19, (short)0x20FF,
        (short)0x3715, (short)0xFB3E, (short)0x40C1, (short)0xE4D0, (short)0xA96A, (short)0x3CD7, (short)0x8BA8, (short)0x8801, (short)0x62EA, (short)0x6750, (short)0x7BC8, (short)0x4FE2,
        (short)0xBEA3, (short)0x8201, (short)0x7330, (short)0x8201, (short)0x6F30, (short)0x1206, (short)0x0355, (short)0x1D13, (short)0x0101, (short)0xFF04, (short)0x0830, (short)0x0601,
        (short)0x01FF, (short)0x0201
    };
    private static final short[] RUN3 = new short[] {
        (short)0x301F, (short)0x0603, (short)0x551D, (short)0x2304, (short)0x1830, (short)0x1680, (short)0x145B, (short)0xB2C2, (short)0x4B5D, (short)0x222C, (short)0xB95B, (short)0x68B8,
        (short)0x2342, (short)0x2FAD, (short)0x2139, (short)0xB7D8, (short)0xA230, (short)0x7E06, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0701, (short)0x0104, (short)0x7230,
        (short)0x7030, (short)0x4106, (short)0x082B, (short)0x0601, (short)0x0505, (short)0x0730, (short)0x0286, (short)0x3568, (short)0x7474, (short)0x703A, (short)0x2F2F, (short)0x7369,
        (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D64, (short)0x6174, (short)0x612E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63, (short)0x7274, (short)0x2F73,
        (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6569, (short)0x642D, (short)0x726F, (short)0x6F74, (short)0x2E63, (short)0x6572, (short)0x302B, (short)0x0608,
        (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x3001, (short)0x861F, (short)0x6874, (short)0x7470, (short)0x3A2F, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573,
        (short)0x742D, (short)0x6F63, (short)0x7370, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6569, (short)0x6430, (short)0x4106, (short)0x0355, (short)0x1D20,
        (short)0x043A, (short)0x3038, (short)0x3036, (short)0x0604, (short)0x551D, (short)0x2000
    };
    private static final short[] RUN4 = new short[] {
        (short)0x302E, (short)0x302C, (short)0x0608, (short)0x2B06, (short)0x0105, (short)0x0507, (short)0x0201, (short)0x1620, (short)0x6874, (short)0x7470, (short)0x733A, (short)0x2F2F,
        (short)0x7777, (short)0x772E, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2E67, (short)0x6F76, (short)0x2E73, (short)0x692F, (short)0x6370, (short)0x732F,
        (short)0x3046, (short)0x0603, (short)0x551D, (short)0x1F04, (short)0x3F30, (short)0x3D30, (short)0x3BA0, (short)0x39A0, (short)0x3786, (short)0x3568, (short)0x7474, (short)0x703A,
        (short)0x2F2F, (short)0x7369, (short)0x2D74, (short)0x7275, (short)0x7374, (short)0x2D64, (short)0x6174, (short)0x612E, (short)0x676F, (short)0x762E, (short)0x7369, (short)0x2F63,
        (short)0x726C, (short)0x2F73, (short)0x692D, (short)0x7472, (short)0x7573, (short)0x742D, (short)0x6569, (short)0x642D, (short)0x726F, (short)0x6F74, (short)0x2E63, (short)0x726C,
        (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x14AC, (short)0x0D59, (short)0x8EA5, (short)0xF234, (short)0x6204, (short)0xD668, (short)0x802E,
        (short)0xDB6F, (short)0xD8DE, (short)0x6DF1, (short)0x9030, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101, (short)0xFF04, (short)0x0403, (short)0x0201, (short)0x0630,
        (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0303, (short)0x6700
    };
    private static final short[] RUN5 = new short[] {
        (short)0x3064, (short)0x0230, (short)0x7813, (short)0xA2F4, (short)0xBE0B, (short)0xF460, (short)0xA3D5, (short)0xEFEA, (short)0x979F, (short)0xAF77, (short)0xB191, (short)0x9F88,
        (short)0x3171, (short)0x9A47, (short)0x39D6, (short)0x6CD9, (short)0x37C1, (short)0xB1AB, (short)0x082B, (short)0x50AF, (short)0x1102
    };
    private static final short[] RUN6 = new short[] {
        (short)0x8643, (short)0x0E1F, (short)0xD586, (short)0x2E32, (short)0xB102, (short)0x3042, (short)0xAE89, (short)0xABD4, (short)0x6F0C, (short)0x264C, (short)0xDF2A, (short)0x3D57,
        (short)0x4150, (short)0x2648, (short)0x6127, (short)0xF4E4, (short)0xBA58, (short)0xD08F, (short)0x19EC, (short)0x9CD8, (short)0x6D5D, (short)0x2A3C, (short)0xEC43, (short)0xD06D,
        (short)0x2AF7, (short)0x4D1C, (short)0x19AA, (short)0xC87C, (short)0x8264, (short)0x0800
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[894];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)300) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(301 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(301 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(305 + p++)] = (byte)(w >> 8);
            if (p < (short)124) b[(short)(305 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(430 + p++)] = (byte)(w >> 8);
            if (p < (short)179) b[(short)(430 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(610 + p++)] = (byte)(w >> 8);
            if (p < (short)181) b[(short)(610 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(792 + p++)] = (byte)(w >> 8);
            if (p < (short)42) b[(short)(792 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(835 + p++)] = (byte)(w >> 8);
            if (p < (short)59) b[(short)(835 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessCERT_CA1 {
    private P15DataPinlessCERT_CA1() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3082, (short)0x0262, (short)0x3082, (short)0x01E8, (short)0xA003, (short)0x0201, (short)0x0202, (short)0x145E, (short)0x851C, (short)0xBCFD, (short)0x5CDA, (short)0x6D08,
        (short)0xFDE1, (short)0x7FBB, (short)0x84EE, (short)0x0F96, (short)0x6E62, (short)0xF130, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0330,
        (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349, (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C,
        (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F, (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015,
        (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31, (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30,
        (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255, (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F,
        (short)0x7430, (short)0x1E17, (short)0x0D32, (short)0x3230, (short)0x3331, (short)0x3531, (short)0x3034, (short)0x3335, (short)0x325A, (short)0x170D, (short)0x3437, (short)0x3036,
        (short)0x3135, (short)0x3233, (short)0x3539, (short)0x3539, (short)0x5A30, (short)0x6031, (short)0x0B30, (short)0x0906, (short)0x0355, (short)0x0406, (short)0x1302, (short)0x5349,
        (short)0x311C, (short)0x301A, (short)0x0603, (short)0x5504, (short)0x0A0C, (short)0x1352, (short)0x6570, (short)0x7562, (short)0x6C69, (short)0x6B61, (short)0x2053, (short)0x6C6F,
        (short)0x7665, (short)0x6E69, (short)0x6A61, (short)0x3117, (short)0x3015, (short)0x0603, (short)0x5504, (short)0x610C, (short)0x0E56, (short)0x4154, (short)0x5349, (short)0x2D31,
        (short)0x3736, (short)0x3539, (short)0x3935, (short)0x3731, (short)0x1A30, (short)0x1806, (short)0x0355, (short)0x0403, (short)0x0C11, (short)0x5349, (short)0x2D54, (short)0x5255,
        (short)0x5354, (short)0x2065, (short)0x4944, (short)0x2052, (short)0x6F6F, (short)0x7430, (short)0x7630, (short)0x1006, (short)0x072A, (short)0x8648, (short)0xCE3D, (short)0x0201,
        (short)0x0605, (short)0x2B81, (short)0x0400
    };
    private static final short[] RUN1 = new short[] {
        (short)0x2203, (short)0x6200
    };
    private static final short[] RUN2 = new short[] {
        (short)0x04B4, (short)0x60FE, (short)0x3C46, (short)0x1837, (short)0x4577, (short)0x0360, (short)0x5455, (short)0x16E1, (short)0x6CCD, (short)0x6654, (short)0x5C77, (short)0x496D,
        (short)0xE9C3, (short)0x1C15, (short)0x24CB, (short)0x4E94, (short)0x96AA, (short)0x530A, (short)0x776D, (short)0x0DB9, (short)0xC462, (short)0xE404, (short)0x7A46, (short)0x81A5
    };
    private static final short[] RUN3 = new short[] {
        (short)0x9B9F, (short)0x69B4, (short)0x87D2, (short)0x78D0, (short)0xF690, (short)0xA7B8, (short)0xE4D0, (short)0xFC25, (short)0x161D, (short)0x2B79, (short)0x74FD, (short)0x1617,
        (short)0xC4A4, (short)0xBC08, (short)0xB7E4, (short)0xA6F2, (short)0x5B0A, (short)0xA8CA, (short)0xE061, (short)0x0C88, (short)0x4B8F, (short)0x0D4E, (short)0x945E, (short)0x7A9F,
        (short)0xA363, (short)0x3061, (short)0x300F, (short)0x0603, (short)0x551D, (short)0x1301, (short)0x01FF, (short)0x0405, (short)0x3003, (short)0x0101, (short)0xFF30, (short)0x1F06,
        (short)0x0355, (short)0x1D23, (short)0x0418, (short)0x3016, (short)0x8014, (short)0x5BB2, (short)0xC24B, (short)0x5D22, (short)0x2CB9, (short)0x5B68, (short)0xB823, (short)0x422F,
        (short)0xAD21, (short)0x39B7, (short)0xD8A2, (short)0x301D, (short)0x0603, (short)0x551D, (short)0x0E04, (short)0x1604, (short)0x145B, (short)0xB2C2, (short)0x4B5D, (short)0x222C,
        (short)0xB95B, (short)0x68B8, (short)0x2342, (short)0x2FAD, (short)0x2139, (short)0xB7D8, (short)0xA230, (short)0x0E06, (short)0x0355, (short)0x1D0F, (short)0x0101, (short)0xFF04,
        (short)0x0403, (short)0x0201, (short)0x0630, (short)0x0A06, (short)0x082A, (short)0x8648, (short)0xCE3D, (short)0x0403, (short)0x0303, (short)0x6800
    };
    private static final short[] RUN4 = new short[] {
        (short)0x3065, (short)0x0231
    };
    private static final short[] RUN5 = new short[] {
        (short)0xCD6F, (short)0x7389, (short)0x9563, (short)0xD8FF, (short)0xE749, (short)0x501C, (short)0x4B69, (short)0x92D1, (short)0xD8D8, (short)0x162D, (short)0x7526, (short)0x9963,
        (short)0x2B11, (short)0xB429, (short)0xA882, (short)0x738F, (short)0x0663, (short)0x441A, (short)0x10B4, (short)0x4241, (short)0x5BB0, (short)0xD275, (short)0x192D, (short)0x0690,
        (short)0x0230, (short)0x0821, (short)0x84A2, (short)0x7009, (short)0x1637, (short)0xCF25, (short)0xA4AC, (short)0x67D1, (short)0x420D, (short)0xB7C2, (short)0x9586, (short)0x0388,
        (short)0x1399, (short)0xBAF1, (short)0x175A, (short)0xE5E3, (short)0x5AC0, (short)0x7EFA, (short)0x7506, (short)0xCA7F, (short)0x3E37, (short)0x28A8, (short)0xBA79, (short)0x4084,
        (short)0x3D97
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[614];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)293) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(294 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(294 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(298 + p++)] = (byte)(w >> 8);
            if (p < (short)48) b[(short)(298 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(347 + p++)] = (byte)(w >> 8);
            if (p < (short)163) b[(short)(347 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(511 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(511 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(516 + p++)] = (byte)(w >> 8);
            if (p < (short)98) b[(short)(516 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessDATA_0 {
    private P15DataPinlessDATA_0() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x3078, (short)0x8001
    };
    private static final short[] RUN1 = new short[] {
        (short)0x8101
    };
    private static final short[] RUN2 = new short[] {
        (short)0x8202
    };
    private static final short[] RUN3 = new short[] {
        (short)0xA43E, (short)0x0201, (short)0x0102, (short)0x0106, (short)0x0201
    };
    private static final short[] RUN4 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN5 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN6 = new short[] {
        (short)0x0204
    };
    private static final short[] RUN7 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN8 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN9 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0602, (short)0x0106, (short)0x0201, (short)0x0602, (short)0x0100
    };
    private static final short[] RUN10 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN11 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN12 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN13 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN14 = new short[] {
        (short)0x0201, (short)0x0C02, (short)0x010C, (short)0x0201
    };
    private static final short[] RUN15 = new short[] {
        (short)0xA52C, (short)0x0201, (short)0x0102, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN16 = new short[] {
        (short)0x3021, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201, (short)0x0A02, (short)0x010A, (short)0x0201
    };
    private static final short[] RUN17 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN18 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN19 = new short[] {
        (short)0x0201
    };
    private static final short[] RUN20 = new short[] {
        (short)0x0201, (short)0x1002, (short)0x0110, (short)0x0201
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[336];
        write0(b);
        write1(b);
        write2(b);
        write3(b);
        write4(b);
        write5(b);
        write6(b);
        write7(b);
        write8(b);
        write9(b);
        write10(b);
        write11(b);
        write12(b);
        write13(b);
        write14(b);
        write15(b);
        write16(b);
        write17(b);
        write18(b);
        write19(b);
        write20(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)4) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(5 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(5 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(8 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(8 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(12 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(12 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(23 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(23 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(26 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(26 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(29 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(29 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(35 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(35 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(38 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(38 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(41 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(41 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(55 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(55 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(58 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(58 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(61 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(61 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(64 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(64 + p++)] = (byte)w;
        }
    }
    private static void write14(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN14.length; i++) {
            short w = RUN14[i];
            b[(short)(67 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(67 + p++)] = (byte)w;
        }
    }
    private static void write15(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN15.length; i++) {
            short w = RUN15[i];
            b[(short)(76 + p++)] = (byte)(w >> 8);
            if (p < (short)10) b[(short)(76 + p++)] = (byte)w;
        }
    }
    private static void write16(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN16.length; i++) {
            short w = RUN16[i];
            b[(short)(87 + p++)] = (byte)(w >> 8);
            if (p < (short)16) b[(short)(87 + p++)] = (byte)w;
        }
    }
    private static void write17(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN17.length; i++) {
            short w = RUN17[i];
            b[(short)(104 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(104 + p++)] = (byte)w;
        }
    }
    private static void write18(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN18.length; i++) {
            short w = RUN18[i];
            b[(short)(107 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(107 + p++)] = (byte)w;
        }
    }
    private static void write19(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN19.length; i++) {
            short w = RUN19[i];
            b[(short)(110 + p++)] = (byte)(w >> 8);
            if (p < (short)2) b[(short)(110 + p++)] = (byte)w;
        }
    }
    private static void write20(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN20.length; i++) {
            short w = RUN20[i];
            b[(short)(113 + p++)] = (byte)(w >> 8);
            if (p < (short)8) b[(short)(113 + p++)] = (byte)w;
        }
    }
}

final class P15DataPinlessDATA_1 {
    private P15DataPinlessDATA_1() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x300F, (short)0x8000
    };
    private static final short[] RUN1 = new short[] {
        (short)0x8101, (short)0x0482, (short)0x0863, (short)0x6172, (short)0x6461, (short)0x7070, (short)0x7300
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[18];
        write0(b);
        write1(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)3) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(4 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(4 + p++)] = (byte)w;
        }
    }
}
