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

import javacard.framework.Shareable;

/** Narrow cross-applet interface for the shared Norm PIN and PUK. */
public interface PinSharing extends Shareable {
    short verify(byte reference, short firstThree, short middleThree,
            short lastFour, short length);
    short change(byte p1, byte p2, short firstThree, short middleThree,
            short lastFour, short length);
    short unblock(byte p1, byte p2, short length);
    short retryStatus(byte reference);
    void clearClientSession();
}
