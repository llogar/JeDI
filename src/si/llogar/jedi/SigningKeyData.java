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

final class SigningKeyData {
    private SigningKeyData() {}
    static final byte[] SCALAR = {
        (byte)0x26, (byte)0x49, (byte)0x74, (byte)0xCE, (byte)0x8C, (byte)0x6B, (byte)0x35, (byte)0xF4, (byte)0xA2, (byte)0x52, (byte)0xE7, (byte)0x4C,
        (byte)0x83, (byte)0x4E, (byte)0x9A, (byte)0x87, (byte)0x32, (byte)0x77, (byte)0x16, (byte)0x90, (byte)0x14, (byte)0xB8, (byte)0xE3, (byte)0xB6,
        (byte)0xA4, (byte)0xBA, (byte)0xE0, (byte)0xB6, (byte)0x5C, (byte)0x90, (byte)0x7E, (byte)0x89, (byte)0xA8, (byte)0x38, (byte)0x0E, (byte)0xC0,
        (byte)0x11, (byte)0x59, (byte)0xFD, (byte)0x94, (byte)0x8C, (byte)0xBC, (byte)0x99, (byte)0x25, (byte)0x2A, (byte)0x16, (byte)0xB0, (byte)0xDC
    };
}

