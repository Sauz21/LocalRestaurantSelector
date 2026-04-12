/**
 * wheel.js
 * Responsible for drawing and animating the restaurant wheel on a <canvas>.
 *
 * Class overview
 * --------------
 *  Wheel
 *    +-- constructor(canvasId)   - grabs the canvas, sets up 2D context
 *    +-- setRestaurants(list)    - loads segment data
 *    +-- draw()                  - renders the current wheel state
 *    +-- spin(onFinish)          - runs the animation, calls onFinish(winner)
 *    +-- _drawSegment(index)     - (private) draws one pie slice + label
 */

class Wheel {

    /**
     * @param {string} canvasId - The id of the <canvas> element to draw on
     */
    constructor(canvasId) {
        this.canvas = document.getElementById(canvasId);
        this.ctx = this.canvas.getContext('2d');
        this.restaurants = [];
        this.currentAngle = 0;        // current rotation in radians
        this.isSpinning = false;

        this.segmentColors = [
            '#e63946', '#457b9d', '#2a9d8f', '#e9c46a',
            '#f4a261', '#264653', '#d62828', '#023e8a',
            '#6a994e', '#bc6c25', '#7209b7', '#3a86a7'
        ];
    }

    /**
     * Loads a new list of restaurants and redraws the wheel.
     * @param {Array<Object>} restaurants - Array of restaurant objects from the API
     */
    setRestaurants(restaurants) {
        this.restaurants = restaurants;
        this.currentAngle = 0;
        this.draw();
    }

    /**
     * Draws the full wheel at the current rotation angle.
     */
    draw() {
        const ctx = this.ctx;
        const w = this.canvas.width;
        const h = this.canvas.height;
        const centerX = w / 2;
        const centerY = h / 2;
        const radius = Math.min(centerX, centerY) - 20;

        // 1. Clear canvas
        ctx.clearRect(0, 0, w, h);

        if (this.restaurants.length === 0) {
            // Draw empty state
            ctx.beginPath();
            ctx.arc(centerX, centerY, radius, 0, Math.PI * 2);
            ctx.fillStyle = '#e0e0e0';
            ctx.fill();
            ctx.strokeStyle = '#bbb';
            ctx.lineWidth = 3;
            ctx.stroke();

            ctx.fillStyle = '#888';
            ctx.font = '18px Segoe UI, system-ui, sans-serif';
            ctx.textAlign = 'center';
            ctx.textBaseline = 'middle';
            ctx.fillText('Search for restaurants', centerX, centerY - 10);
            ctx.fillText('to fill the wheel!', centerX, centerY + 15);
            return;
        }

        // 2. Save context, translate to center, apply currentAngle rotation
        ctx.save();
        ctx.translate(centerX, centerY);
        ctx.rotate(this.currentAngle);

        // 3. Loop through restaurants, call _drawSegment for each
        for (let i = 0; i < this.restaurants.length; i++) {
            this._drawSegment(i, radius);
        }

        // 4. Draw center circle (decorative hub)
        ctx.beginPath();
        ctx.arc(0, 0, 25, 0, Math.PI * 2);
        ctx.fillStyle = '#1d3557';
        ctx.fill();
        ctx.strokeStyle = '#fff';
        ctx.lineWidth = 3;
        ctx.stroke();

        // 5. Restore context
        ctx.restore();

        // 6. Draw fixed pointer/arrow at the top (outside rotation)
        this._drawPointer(centerX, centerY - radius + 10);
    }

    /**
     * Draws a single pie-slice segment with the restaurant name as a label.
     * @param {number} index - Segment index
     * @param {number} radius - Wheel radius
     */
    _drawSegment(index, radius) {
        const ctx = this.ctx;
        const segCount = this.restaurants.length;
        const arcSize = (Math.PI * 2) / segCount;
        const startAngle = index * arcSize;
        const endAngle = startAngle + arcSize;

        // 1. Fill slice
        ctx.beginPath();
        ctx.moveTo(0, 0);
        ctx.arc(0, 0, radius, startAngle, endAngle);
        ctx.closePath();
        ctx.fillStyle = this.segmentColors[index % this.segmentColors.length];
        ctx.fill();

        // 2. Stroke border between slices
        ctx.strokeStyle = '#fff';
        ctx.lineWidth = 2;
        ctx.stroke();

        // 3. Draw restaurant name text along the slice midpoint
        ctx.save();
        const midAngle = startAngle + arcSize / 2;
        ctx.rotate(midAngle);
        ctx.fillStyle = '#fff';
        ctx.font = 'bold 13px Segoe UI, system-ui, sans-serif';
        ctx.textAlign = 'center';
        ctx.textBaseline = 'middle';

        // Truncate long names
        let name = this.restaurants[index].name;
        const maxLen = 22;
        if (name.length > maxLen) {
            name = name.substring(0, maxLen - 1) + '\u2026';
        }

        // Position text at ~60% of radius from center
        ctx.fillText(name, radius * 0.6, 0);
        ctx.restore();
    }

    /**
     * Draws the pointer triangle at the top of the wheel.
     */
    _drawPointer(x, y) {
        const ctx = this.ctx;
        ctx.save();
        ctx.beginPath();
        ctx.moveTo(x, y - 25);
        ctx.lineTo(x - 15, y - 50);
        ctx.lineTo(x + 15, y - 50);
        ctx.closePath();
        ctx.fillStyle = '#e63946';
        ctx.fill();
        ctx.strokeStyle = '#1d3557';
        ctx.lineWidth = 2;
        ctx.stroke();
        ctx.restore();
    }

    /**
     * Animates the wheel spinning and resolves to the winning restaurant.
     * @param {function(Object): void} onFinish - Callback with the winning restaurant object
     */
    spin(onFinish) {
        if (this.isSpinning || this.restaurants.length === 0) return;
        this.isSpinning = true;

        // 1. Pick a random total rotation (5-10 full spins + random offset)
        const fullSpins = 5 + Math.random() * 5;
        const randomOffset = Math.random() * Math.PI * 2;
        const totalRotation = fullSpins * Math.PI * 2 + randomOffset;

        const startAngle = this.currentAngle;
        const targetAngle = startAngle + totalRotation;

        // 2. Animation with easing
        const duration = 4000; // 4 seconds
        const startTime = performance.now();

        const animate = (currentTime) => {
            const elapsed = currentTime - startTime;
            const progress = Math.min(elapsed / duration, 1);

            // Ease-out cubic
            const eased = 1 - Math.pow(1 - progress, 3);

            this.currentAngle = startAngle + totalRotation * eased;
            this.draw();

            if (progress < 1) {
                requestAnimationFrame(animate);
            } else {
                // Animation complete - determine winner
                this.isSpinning = false;
                this.currentAngle = targetAngle % (Math.PI * 2);

                // The pointer is at the top (- PI/2 from the 0-angle).
                // We need to find which segment is under the pointer.
                const segCount = this.restaurants.length;
                const arcSize = (Math.PI * 2) / segCount;

                // Normalize: the pointer sits at angle -PI/2 in canvas space.
                // After rotation, the segment at the pointer is:
                let pointerAngle = (2 * Math.PI - (this.currentAngle % (2 * Math.PI))) + (3 * Math.PI / 2);
                pointerAngle = pointerAngle % (2 * Math.PI);
                if (pointerAngle < 0) pointerAngle += 2 * Math.PI;

                const winnerIndex = Math.floor(pointerAngle / arcSize) % segCount;

                onFinish(this.restaurants[winnerIndex]);
            }
        };

        requestAnimationFrame(animate);
    }
}
