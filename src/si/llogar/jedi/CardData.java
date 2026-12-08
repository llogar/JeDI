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

final class CardData {
    private CardData() {}
    static byte[] DIR;
    static byte[] ENCRYPTED_CAN;
    static void initialize() {
        CardDataDIR.initialize();
        DIR = CardDataDIR.DATA;
        CardDataENCRYPTED_CAN.initialize();
        ENCRYPTED_CAN = CardDataENCRYPTED_CAN.DATA;
    }
}

final class CardDataDIR {
    private CardDataDIR() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0x6181, (short)0xF04F, (short)0x0AE8, (short)0x28BD, (short)0x080F, (short)0x014E, (short)0x5850, (short)0x3150, (short)0x1250, (short)0x7269, (short)0x6A61, (short)0x7661,
        (short)0x2062, (short)0x7265, (short)0x7A20, (short)0x5049, (short)0x4E2D, (short)0x6173, (short)0x81CD, (short)0x3004, (short)0x0402, (short)0x5031, (short)0xA004, (short)0x0402,
        (short)0x5032, (short)0x3181, (short)0xBE30, (short)0x3E0C, (short)0x2069, (short)0x642D, (short)0x5041, (short)0x4345, (short)0x2D45, (short)0x4344, (short)0x482D, (short)0x474D,
        (short)0x2D41, (short)0x4553, (short)0x2D43, (short)0x4243, (short)0x2D43, (short)0x4D41, (short)0x432D, (short)0x3235, (short)0x3603, (short)0x0203, (short)0xC030, (short)0x0404,
        (short)0x0201, (short)0x1C06, (short)0x0A04
    };
    private static final short[] RUN1 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN2 = new short[] {
        (short)0x0702, (short)0x0204, (short)0x0204, (short)0x0201, (short)0x0180, (short)0x0100
    };
    private static final short[] RUN3 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D43, (short)0x414E, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN4 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN5 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0202, (short)0x0102, (short)0x8001, (short)0x0102, (short)0x0100
    };
    private static final short[] RUN6 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D50, (short)0x494E, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN7 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN8 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0302, (short)0x0103, (short)0x8001, (short)0x0202, (short)0x0100
    };
    private static final short[] RUN9 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D50, (short)0x554B, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN10 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN11 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0402, (short)0x0104, (short)0x8001, (short)0x0302, (short)0x0100
    };
    private static final short[] RUN12 = new short[] {
        (short)0x6181, (short)0xEF4F, (short)0x0AE8, (short)0x28BD, (short)0x080F, (short)0x014E, (short)0x5850, (short)0x3050, (short)0x1150, (short)0x6F64, (short)0x7069, (short)0x7320,
        (short)0x696E, (short)0x2070, (short)0x7269, (short)0x6A61, (short)0x7661, (short)0x7381, (short)0xCD30, (short)0x0404, (short)0x0250, (short)0x31A0, (short)0x0404, (short)0x0250,
        (short)0x3231, (short)0x81BE, (short)0x303E, (short)0x0C20, (short)0x6964, (short)0x2D50, (short)0x4143, (short)0x452D, (short)0x4543, (short)0x4448, (short)0x2D47, (short)0x4D2D,
        (short)0x4145, (short)0x532D, (short)0x4342, (short)0x432D, (short)0x434D, (short)0x4143, (short)0x2D32, (short)0x3536, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402,
        (short)0x011C, (short)0x060A, (short)0x0400
    };
    private static final short[] RUN13 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN14 = new short[] {
        (short)0x0702, (short)0x0204, (short)0x0204, (short)0x0201, (short)0x0180, (short)0x0100
    };
    private static final short[] RUN15 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D43, (short)0x414E, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN16 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN17 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0202, (short)0x0102, (short)0x8001, (short)0x0102, (short)0x0100
    };
    private static final short[] RUN18 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D50, (short)0x494E, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN19 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN20 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0302, (short)0x0103, (short)0x8001, (short)0x0202, (short)0x0100
    };
    private static final short[] RUN21 = new short[] {
        (short)0x3028, (short)0x0C08, (short)0x5041, (short)0x4345, (short)0x2D50, (short)0x554B, (short)0x0302, (short)0x03C0, (short)0x3004, (short)0x0402, (short)0x011C, (short)0x0609,
        (short)0x0400
    };
    private static final short[] RUN22 = new short[] {
        (short)0x7F00
    };
    private static final short[] RUN23 = new short[] {
        (short)0x0702, (short)0x020C, (short)0x0402, (short)0x0104, (short)0x8001, (short)0x0302, (short)0x0100
    };
    private static final short[] RUN24 = new short[] {
        (short)0x6111, (short)0x4F07, (short)0xA000
    };
    private static final short[] RUN25 = new short[] {
        (short)0x0247, (short)0x1001, (short)0x5006, (short)0x536C, (short)0x6F76, (short)0x656E
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[512];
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
        write21(b);
        write22(b);
        write23(b);
        write24(b);
        write25(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)102) b[(short)(0 + p++)] = (byte)w;
        }
    }
    private static void write1(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN1.length; i++) {
            short w = RUN1[i];
            b[(short)(103 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(103 + p++)] = (byte)w;
        }
    }
    private static void write2(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN2.length; i++) {
            short w = RUN2[i];
            b[(short)(105 + p++)] = (byte)(w >> 8);
            if (p < (short)11) b[(short)(105 + p++)] = (byte)w;
        }
    }
    private static void write3(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN3.length; i++) {
            short w = RUN3[i];
            b[(short)(117 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(117 + p++)] = (byte)w;
        }
    }
    private static void write4(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN4.length; i++) {
            short w = RUN4[i];
            b[(short)(143 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(143 + p++)] = (byte)w;
        }
    }
    private static void write5(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN5.length; i++) {
            short w = RUN5[i];
            b[(short)(145 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(145 + p++)] = (byte)w;
        }
    }
    private static void write6(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN6.length; i++) {
            short w = RUN6[i];
            b[(short)(159 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(159 + p++)] = (byte)w;
        }
    }
    private static void write7(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN7.length; i++) {
            short w = RUN7[i];
            b[(short)(185 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(185 + p++)] = (byte)w;
        }
    }
    private static void write8(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN8.length; i++) {
            short w = RUN8[i];
            b[(short)(187 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(187 + p++)] = (byte)w;
        }
    }
    private static void write9(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN9.length; i++) {
            short w = RUN9[i];
            b[(short)(201 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(201 + p++)] = (byte)w;
        }
    }
    private static void write10(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN10.length; i++) {
            short w = RUN10[i];
            b[(short)(227 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(227 + p++)] = (byte)w;
        }
    }
    private static void write11(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN11.length; i++) {
            short w = RUN11[i];
            b[(short)(229 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(229 + p++)] = (byte)w;
        }
    }
    private static void write12(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN12.length; i++) {
            short w = RUN12[i];
            b[(short)(243 + p++)] = (byte)(w >> 8);
            if (p < (short)101) b[(short)(243 + p++)] = (byte)w;
        }
    }
    private static void write13(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN13.length; i++) {
            short w = RUN13[i];
            b[(short)(345 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(345 + p++)] = (byte)w;
        }
    }
    private static void write14(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN14.length; i++) {
            short w = RUN14[i];
            b[(short)(347 + p++)] = (byte)(w >> 8);
            if (p < (short)11) b[(short)(347 + p++)] = (byte)w;
        }
    }
    private static void write15(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN15.length; i++) {
            short w = RUN15[i];
            b[(short)(359 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(359 + p++)] = (byte)w;
        }
    }
    private static void write16(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN16.length; i++) {
            short w = RUN16[i];
            b[(short)(385 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(385 + p++)] = (byte)w;
        }
    }
    private static void write17(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN17.length; i++) {
            short w = RUN17[i];
            b[(short)(387 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(387 + p++)] = (byte)w;
        }
    }
    private static void write18(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN18.length; i++) {
            short w = RUN18[i];
            b[(short)(401 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(401 + p++)] = (byte)w;
        }
    }
    private static void write19(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN19.length; i++) {
            short w = RUN19[i];
            b[(short)(427 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(427 + p++)] = (byte)w;
        }
    }
    private static void write20(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN20.length; i++) {
            short w = RUN20[i];
            b[(short)(429 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(429 + p++)] = (byte)w;
        }
    }
    private static void write21(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN21.length; i++) {
            short w = RUN21[i];
            b[(short)(443 + p++)] = (byte)(w >> 8);
            if (p < (short)25) b[(short)(443 + p++)] = (byte)w;
        }
    }
    private static void write22(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN22.length; i++) {
            short w = RUN22[i];
            b[(short)(469 + p++)] = (byte)(w >> 8);
            if (p < (short)1) b[(short)(469 + p++)] = (byte)w;
        }
    }
    private static void write23(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN23.length; i++) {
            short w = RUN23[i];
            b[(short)(471 + p++)] = (byte)(w >> 8);
            if (p < (short)13) b[(short)(471 + p++)] = (byte)w;
        }
    }
    private static void write24(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN24.length; i++) {
            short w = RUN24[i];
            b[(short)(485 + p++)] = (byte)(w >> 8);
            if (p < (short)5) b[(short)(485 + p++)] = (byte)w;
        }
    }
    private static void write25(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN25.length; i++) {
            short w = RUN25[i];
            b[(short)(492 + p++)] = (byte)(w >> 8);
            if (p < (short)12) b[(short)(492 + p++)] = (byte)w;
        }
    }
}

final class CardDataENCRYPTED_CAN {
    private CardDataENCRYPTED_CAN() {}
    static byte[] DATA;
    private static final short[] RUN0 = new short[] {
        (short)0xE0DC, (short)0xAA53, (short)0x7596, (short)0xB205, (short)0x64AB, (short)0x0448, (short)0x117E, (short)0xFB5C, (short)0xEC1A, (short)0x4D6A, (short)0xA508, (short)0xA1DF
    };
    static void initialize() {
        if (DATA != null) return;
        byte[] b = new byte[24];
        write0(b);
        DATA = b;
    }
    private static void write0(byte[] b) {
        short p = 0;
        for (short i = 0; i < (short)RUN0.length; i++) {
            short w = RUN0[i];
            b[(short)(0 + p++)] = (byte)(w >> 8);
            if (p < (short)24) b[(short)(0 + p++)] = (byte)w;
        }
    }
}
