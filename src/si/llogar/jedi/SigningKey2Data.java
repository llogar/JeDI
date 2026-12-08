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

final class SigningKey2Data {
    private SigningKey2Data() {}
    static final byte[] SCALAR = {
        (byte)0xE3, (byte)0xC4, (byte)0x86, (byte)0x7D, (byte)0x26, (byte)0xF6, (byte)0x1C, (byte)0x34, (byte)0xF3, (byte)0x9B, (byte)0xC5, (byte)0x13,
        (byte)0x41, (byte)0x59, (byte)0x02, (byte)0x26, (byte)0xE4, (byte)0x4B, (byte)0x3B, (byte)0x8C, (byte)0xEF, (byte)0xE7, (byte)0xAB, (byte)0x03,
        (byte)0xDD, (byte)0x9C, (byte)0xE9, (byte)0x96, (byte)0xD4, (byte)0xD3, (byte)0x25, (byte)0xB1, (byte)0xA2, (byte)0x11, (byte)0x8E, (byte)0xC7,
        (byte)0x11, (byte)0x69, (byte)0xE1, (byte)0x42, (byte)0x95, (byte)0x82, (byte)0x58, (byte)0xD4, (byte)0x81, (byte)0x4D, (byte)0x57, (byte)0x4D
    };
}

