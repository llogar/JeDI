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

/* Files and FIDs common to both PodpisInPrijava & PrijavaBrezPINa */

final class CommonFiles {
    static final short FID_MF = (short)0x3F00;
    static final short FID_DF = (short)0x5015;
    static final short FID_EF_ODF = (short)0x5031;
    static final short FID_EF_TokenInfo = (short)0x5032;
    static final short FID_EF_AODF = (short)0x7001;
    static final short FID_EF_PrKDF = (short)0x7002;
    static final short FID_EF_SKDF = (short)0x7003;
    static final short FID_EF_PuKDF = (short)0x7004;
    static final short FID_EF_CDF = (short)0x7005;
    static final short FID_EF_DODF = (short)0x7006;
    static final short FID_EF_TCDF = (short)0x7008;
    /* CCCC - EF.CCCC ????? */
    static final short FID_EF_CCCC = (short)0xCCCC;
    static final byte[] EF_CCCC = {
        (byte)0x11, (byte)0x22
    };
    /* C011 - EF.C011 ????? */
    static final short FID_EF_C011 = (short)0xC011;
    static final byte[] EF_C011 = {
        (byte)0x00, (byte)0x48, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x60, (byte)0x00, (byte)0x20, (byte)0x00, (byte)0x00, (byte)0x00, (byte)0x40, (byte)0x00, (byte)0x44, (byte)0x00, (byte)0x04
    };
    static final short FID_EF_PinInfo = (short)0xDC00;
    /* DC02 - EF.cardapps */
    static final short FID_EF_cardapps = (short)0xDC02;
    static final byte[] EF_cardapps = {
        (byte)0x30, (byte)0x0F, (byte)0x80, (byte)0x00, (byte)0x81, (byte)0x01, (byte)0x04, (byte)0x82, (byte)0x08, (byte)0x63, (byte)0x61, (byte)0x72, (byte)0x64, (byte)0x61, (byte)0x70, (byte)0x70,
        (byte)0x73, (byte)0x00
    };
    static final byte[] EMPTY_FILE = {};
}
