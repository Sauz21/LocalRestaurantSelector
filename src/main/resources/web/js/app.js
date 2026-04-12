/**
 * app.js
 * Top-level application logic. Wires together the browser Geolocation API,
 * the Java backend (/api/restaurants), and the Wheel UI.
 */

class App {

    constructor() {
        this.wheel          = new Wheel('wheel-canvas');
        this.searchBtn      = document.getElementById('search-btn');
        this.spinBtn        = document.getElementById('spin-btn');
        this.radiusInput    = document.getElementById('radius-input');
        this.radiusDisplay  = document.getElementById('radius-display');
        this.locationStatus = document.getElementById('location-status');
        this.resultSection  = document.getElementById('result-section');
        this.resultName     = document.getElementById('result-name');
        this.resultAddress  = document.getElementById('result-address');
        this.resultRating   = document.getElementById('result-rating');
        this.resultPrice    = document.getElementById('result-price');
        this.resultOpen     = document.getElementById('result-open-status');

        this.userLocation   = null;   // { lat, lng } set after geolocation
        this.restaurants    = [];     // populated after search
    }

    /**
     * Wires up all event listeners and triggers initial geolocation.
     */
    init() {
        this.searchBtn.addEventListener('click', () => this._onSearchClick());
        this.spinBtn.addEventListener('click', () => this._onSpinClick());
        this.radiusInput.addEventListener('input', () => this._updateRadiusDisplay());

        // Show initial radius value
        this._updateRadiusDisplay();

        // Start locating the user on page load
        this._getLocation();
    }

    /**
     * Updates the radius display label (convert meters to miles).
     */
    _updateRadiusDisplay() {
        const miles = parseFloat(this.radiusInput.value);
        this.radiusDisplay.textContent = miles + (miles === 1 ? ' mile' : ' miles');
    }

    /**
     * Requests the user's coordinates from the browser Geolocation API.
     */
    _getLocation() {
        this.locationStatus.textContent = 'Locating...';
        this.locationStatus.className = 'status-pending';

        if (!navigator.geolocation) {
            this.locationStatus.textContent = 'Geolocation is not supported by your browser';
            this.locationStatus.className = 'status-error';
            return;
        }

        navigator.geolocation.getCurrentPosition(
            (position) => {
                this.userLocation = {
                    lat: position.coords.latitude,
                    lng: position.coords.longitude
                };
                this.locationStatus.textContent =
                    'Location found! (' + this.userLocation.lat.toFixed(4) + ', ' + this.userLocation.lng.toFixed(4) + ')';
                this.locationStatus.className = 'status-success';
            },
            (error) => {
                this.locationStatus.textContent = 'Could not get location: ' + error.message;
                this.locationStatus.className = 'status-error';
            },
            { enableHighAccuracy: true, timeout: 10000 }
        );
    }

    /**
     * Calls the Java backend to retrieve nearby restaurants.
     */
    async _fetchRestaurants(lat, lng, radiusMeters) {
        const response = await fetch(
            '/api/restaurants?lat=' + lat + '&lng=' + lng + '&radius=' + radiusMeters
        );
        if (!response.ok) {
            const err = await response.json();
            throw new Error(err.error || 'Failed to fetch restaurants');
        }
        return response.json();
    }

    /**
     * Handles "Find Restaurants" button click.
     */
    async _onSearchClick() {
        // Ensure location is available
        if (!this.userLocation) {
            this.locationStatus.textContent = 'Still waiting for location... Please allow location access.';
            this.locationStatus.className = 'status-error';
            this._getLocation();
            return;
        }

        // Disable button while searching
        this.searchBtn.disabled = true;
        this.searchBtn.textContent = 'Searching...';
        this.resultSection.hidden = true;

        try {
            // Convert miles to meters (1 mile = 1609.34 meters)
            const miles = parseFloat(this.radiusInput.value);
            const radiusMeters = Math.round(miles * 1609.34);

            this.restaurants = await this._fetchRestaurants(
                this.userLocation.lat,
                this.userLocation.lng,
                radiusMeters
            );

            if (this.restaurants.length === 0) {
                alert('No restaurants found in this area. Try increasing the radius!');
                this.spinBtn.disabled = true;
            } else {
                this.wheel.setRestaurants(this.restaurants);
                this.spinBtn.disabled = false;
            }
        } catch (err) {
            alert('Error: ' + err.message);
        } finally {
            this.searchBtn.disabled = false;
            this.searchBtn.textContent = 'Find Restaurants';
        }
    }

    /**
     * Handles "Spin!" button click.
     */
    _onSpinClick() {
        this.spinBtn.disabled = true;
        this.searchBtn.disabled = true;
        this.resultSection.hidden = true;

        this.wheel.spin((winner) => {
            this._showResult(winner);
            this.spinBtn.disabled = false;
            this.searchBtn.disabled = false;
        });
    }

    /**
     * Populates and reveals the result card with the winning restaurant.
     */
    _showResult(restaurant) {
        this.resultName.textContent = restaurant.name;
        this.resultAddress.textContent = restaurant.address;
        this.resultRating.textContent = 'Rating: ' + (restaurant.rating > 0 ? restaurant.rating + ' / 5' : 'N/A');
        this.resultPrice.textContent = 'Price: ' + (restaurant.priceLabel || 'N/A');
        this.resultOpen.textContent = restaurant.isOpen ? 'Currently Open' : 'Currently Closed';
        this.resultOpen.className = restaurant.isOpen ? 'open' : 'closed';

        this.resultSection.hidden = false;
    }
}

// ----------------------------------------------------------------
// Bootstrap
// ----------------------------------------------------------------
document.addEventListener('DOMContentLoaded', () => {
    const app = new App();
    app.init();
});
