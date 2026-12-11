/*
 * Copyright (c) 2026, Bujju
 *
 * Redistribution and use in source and binary forms, with or without modification, are permitted provided that the
 * following conditions are met:
 *
 *     1. Redistributions of source code must retain the above copyright notice, this list of conditions and the
 *        following disclaimer.
 *     2. Redistributions in binary form must reproduce the above copyright notice, this list of conditions and the
 *        following disclaimer in the documentation and/or other materials provided with the distribution.
 *     3. Neither the name of the copyright holder nor the names of its contributors may be used to endorse or promote
 *        products derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES,
 * INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 * SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY,
 * WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package io.github.bujjuisabee.shimelinux.generic

import com.group_finity.mascot.NativeFactory
import com.group_finity.mascot.Platform
import com.group_finity.mascot.image.NativeImage
import com.group_finity.mascot.image.TranslucentWindow
import java.awt.AlphaComposite
import java.awt.Color
import java.awt.Component
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.GraphicsConfiguration
import java.awt.GraphicsEnvironment
import java.awt.Point
import java.awt.Rectangle
import java.awt.geom.AffineTransform
import java.awt.geom.Area
import java.awt.geom.Path2D
import javax.swing.JWindow

private val gc: GraphicsConfiguration? = GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.configurations.firstOrNull { it.isTranslucencyCapable }
private val maskCache = mutableMapOf<GenericNativeImage, Area>()

/**
 * A cross-platform window that displays an image.
 *
 * @author Yuki Yamada
 * @author Shimeji-ee Group
 * @author Bujju
 */
class GenericTranslucentWindow : TranslucentWindow, JWindow(gc) {
    private var image: GenericNativeImage? = null
    private var offset = Point(0, 0)
    private val isTranslucencyCapable = graphicsConfiguration.isTranslucencyCapable

    init {
        System.setProperty("sun.awt.noerasebackground", "true") // fixes flickering

        // Force floating window on tiling window managers
        if (Platform.isTilingWindowManager) {
            type = Type.POPUP
        }

        if (isTranslucencyCapable) {
            background = Color(0, 0, 0, 0)
            rootPane.background = background
        }
    }

    override fun paint(g: Graphics) {
        image?.let {
            if (isTranslucencyCapable) {
                updateWindowMask()
            }

            val g2d = g as Graphics2D
            g2d.composite = AlphaComposite.Src
            g2d.drawImage(it.managedImage, offset.x, offset.y, null)
            g2d.dispose()
        }
    }

    override fun setBounds(value: Rectangle) {
        // Allow mascots to go partially offscreen by offsetting the image and resizing the window
        val newBounds = NativeFactory.instance.environment.screen.toRectangle().intersection(value)
        offset.setLocation(value.x - newBounds.x, value.y - newBounds.y)
        super.setBounds(newBounds)
    }

    override fun asComponent(): Component = this

    override fun setImage(image: NativeImage) {
        this.image = image as GenericNativeImage
    }

    override fun updateImage() {
        repaint()
    }

    override fun bringToFront() {
        super.toFront()
    }

    private fun updateWindowMask() {
        val image = image ?: return

        val mask = maskCache.getOrPut(image) {
            val path = Path2D.Float()
            val rect = Rectangle(1, 1)

            for (y in 0 until image.height) {
                for (x in 0 until image.width) {
                    val alpha = (image.rgb[y * image.width + x] shr 24) and 0xFF
                    if (alpha > 0) {
                        rect.setLocation(x, y)
                        path.append(rect, false)
                    }
                }
            }

            Area(path)
        }

        if (!mask.isEmpty) {
            shape = mask.createTransformedArea(
                AffineTransform.getTranslateInstance(
                    offset.x.toDouble(),
                    offset.y.toDouble()
                )
            )
        }
    }
}
