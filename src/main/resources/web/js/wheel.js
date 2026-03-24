/**
 * wheel.js
 * Responsible for drawing and animating the restaurant wheel on a <canvas>.
 *
 * Class overview
 * ──────────────
 *  Wheel
 *    ├── constructor(canvasId)   — grabs the canvas, sets up 2D context
 *    ├── setRestaurants(list)    — loads segment data
 *    ├── draw()                  — renders the current wheel state
 *    ├── spin(onFinish)          — runs the animation, calls onFinish(winner)
 *    └── _drawSegment(index)     — (private) draws one pie slice + label
 */

class Wheel {

    /**
     * @param {string} canvasId - The id of the <canvas> element to draw on
     */
    constructor(canvasId) {
        // TODO: get canvas element, get 2D context, set default properties
        //   this.canvas      = ...
        //   this.ctx         = ...
        //   this.restaurants = []
        //   this.currentAngle  = 0        // current rotation in radians
        //   this.isSpinning    = false
        //   this.segmentColors = [...]    // array of alternating hex colors
    }

    /**
     * Loads a new list of restaurants and redraws the wheel.
     * @param {Array<Object>} restaurants - Array of restaurant objects from the API
     */
    setRestaurants(restaurants) {
        // TODO: store list, clear canvas, call draw()
    }

    /**
     * Draws the full wheel at the current rotation angle.
     */
    draw() {
        // TODO:
        //   1. Clear canvas
        //   2. Save context, translate to center, apply currentAngle rotation
        //   3. Loop through restaurants, call _drawSegment for each
        //   4. Draw center circle (decorative hub)
        //   5. Draw fixed pointer/arrow at the top
        //   6. Restore context
    }

    /**
     * Draws a single pie-slice segment with the restaurant name as a label.
     * @param {number} index - Segment index (used to calculate start/end angles)
     */
    _drawSegment(index) {
        // TODO:
        //   1. Compute startAngle and endAngle for this segment
        //   2. Fill slice with segmentColors[index % segmentColors.length]
        //   3. Draw the restaurant name text, rotated along the slice midpoint
        //   4. Stroke a thin border between slices
    }

    /**
     * Animates the wheel spinning and resolves to the winning restaurant.
     * @param {function(Object): void} onFinish - Callback with the winning restaurant object
     */
    spin(onFinish) {
        // TODO:
        //   1. Pick a random total rotation (e.g. 5–10 full rotations + random offset)
        //   2. Use requestAnimationFrame with an easing function (ease-out)
        //   3. On each frame, update currentAngle and call draw()
        //   4. When animation completes, determine which segment is under the pointer
        //   5. Call onFinish(winner)
    }
}
