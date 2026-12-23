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

/* A0000002471001 - eMRTD */

final class eMRTD {
    /* 0101 - DG1 */
    static final short FID_DG1 = (short)0x0101;
    static final byte[] EF_DG1 = {
        (byte)0x61, (byte)0x5D, (byte)0x5F, (byte)0x1F, (byte)0x5A,
        'I', '<', 'S', 'V', 'N', 'I', 'E', '9', '9', '9', '9', '9', '9', '9', '5', '0', '9', '0', '9', '0', '0', '0', '5', '0', '0', '9', '9', '0', '<', '<',
        '0', '0', '0', '9', '0', '9', '2', 'M', '9', '9', '0', '9', '0', '9', '2', 'S', 'V', 'N', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '9',
        'N', 'O', 'V', 'A', 'K', '<', '<', 'F', 'R', 'A', 'N', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<', '<'
    };
    /* 010B - DG11 */
    static final short FID_DG11 = (short)0x010B;
    static final byte[] EF_DG11 = {
        (byte)0x6B, (byte)0x11, (byte)0x5C, (byte)0x02, (byte)0x5F, (byte)0x0E, (byte)0x5F, (byte)0x0E, (byte)0x0A,
        'F', 'r', 'a', 'n', ' ', 'N', 'o', 'v', 'a', 'k'
    };
}
