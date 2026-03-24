/**
 * app.js
 * Top-level application logic. Wires together the browser Geolocation API,
 * the Java backend (/api/restaurants), and the Wheel UI.
 *
 * Class overview
 * ──────────────
 *  App
 *    ├── constructor()           — caches DOM references, instantiates Wheel
 *    ├── init()                  — entry point called on DOMContentLoaded
 *    ├── _getLocation()          — uses navigator.geolocation → Promise<{lat, lng}>
 *    ├── _fetchRestaurants()     — calls /api/restaurants, returns parsed JSON
 *    ├── _onSearchClick()        — handles "Find Restaurants" button
 *    ├── _onSpinClick()          — handles "Spin!" button, calls wheel.spin()
 *    └── _showResult(restaurant) — populates and reveals #result-card
 */

class App {

    constructor() {
        // TODO: cache DOM element references
        //   this.wheel          = new Wheel('wheel-canvas')
        //   this.searchBtn      = document.getElementById('search-btn')
        //   this.spinBtn        = document.getElementById('spin-btn')
        //   this.radiusInput    = document.getElementById('radius-input')
        //   this.radiusDisplay  = document.getElementById('radius-display')
        //   this.locationStatus = document.getElementById('location-status')
        //   this.resultSection  = document.getElementById('result-section')
        //   ... (result card fields)
        //
        //   this.userLocation   = null   // { lat, lng } set after geolocation
        //   this.restaurants    = []     // populated after search
    }

    /**
     * Wires up all event listeners and triggers initial geolocation.
     * Called once the DOM is fully loaded.
     */
    init() {
        // TODO:
        //   1. Attach click handler: searchBtn → _onSearchClick
        //   2. Attach click handler: spinBtn   → _onSpinClick
        //   3. Attach input handler: radiusInput → update radiusDisplay text
        //   4. Call _getLocation() to start locating the user on page load
    }

    /**
     * Requests the user's coordinates from the browser Geolocation API.
     * Updates #location-status with feedback.
     * @returns {Promise<{lat: number, lng: number}>}
     */
    _getLocation() {
        // TODO: wrap navigator.geolocation.getCurrentPosition in a Promise
        //   Resolve with { lat, lng }, reject with a user-friendly error message
    }

    /**
     * Calls the Java backend to retrieve nearby restaurants.
     * @param {number} lat
     * @param {number} lng
     * @param {number} radiusMeters
     * @returns {Promise<Array<Object>>}
     */
    async _fetchRestaurants(lat, lng, radiusMeters) {
        // TODO: fetch(`/api/restaurants?lat=${lat}&lng=${lng}&radius=${radiusMeters}`)
        //   Parse JSON, return the array of restaurant objects
    }

    /**
     * Handles "Find Restaurants" button click:
     * fetches the restaurant list and loads it into the Wheel.
     */
    async _onSearchClick() {
        // TODO:
        //   1. Ensure userLocation is set (call _getLocation if not)
        //   2. Read current radius from radiusInput
        //   3. Call _fetchRestaurants(...)
        //   4. Pass result to wheel.setRestaurants(...)
        //   5. Enable spinBtn
    }

    /**
     * Handles "Spin!" button click: disables controls during spin,
     * then shows the winning restaurant.
     */
    _onSpinClick() {
        // TODO:
        //   1. Disable spinBtn and searchBtn while spinning
        //   2. Call wheel.spin(winner => { _showResult(winner); re-enable buttons })
    }

    /**
     * Populates and reveals the #result-card with the winning restaurant's details.
     * @param {Object} restaurant - The winning restaurant object
     */
    _showResult(restaurant) {
        // TODO: fill in result-name, result-address, result-rating,
        //   result-price, result-open-status; remove 'hidden' from result-section
    }
}

// ----------------------------------------------------------------
// Bootstrap
// ----------------------------------------------------------------
document.addEventListener('DOMContentLoaded', () => {
    const app = new App();
    app.init();
});
