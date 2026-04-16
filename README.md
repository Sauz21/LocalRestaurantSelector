# Local Restaurant Selector

An OOP Java web application that uses the Google Places API to find nearby
restaurants and presents them on an animated, spin-to-select wheel.

## How It Works

1. The Java backend starts a lightweight HTTP server on `localhost:8080`.
2. The browser loads `index.html` and requests the user's location via the
   browser Geolocation API.
3. The user selects a search radius and clicks **Find Restaurants**.
4. The frontend calls `/api/restaurants`, which the Java backend handles by
   querying the Google Places API and returning a JSON list of restaurants.
5. The frontend draws the restaurants onto a canvas wheel and animates a spin,
   landing on a random winner.

## Project Structure

```
LocalRestaurantSelector/
├── src/main/java/com/restaurantselector/
│   ├── Main.java                   # Entry point — starts the HTTP server
│   ├── models/
│   │   ├── Restaurant.java         # Restaurant data model
│   │   └── Location.java           # Lat/lng coordinate model
│   ├── services/
│   │   ├── PlacesService.java      # Google Places API client
│   │   └── LocationService.java    # Location parsing & validation
│   ├── controllers/
│   │   ├── RestaurantController.java   # GET /api/restaurants handler
│   │   └── StaticFileController.java   # Serves HTML/CSS/JS files
│   └── utils/
│       └── JsonBuilder.java        # Utility for building JSON strings
|       └── RBuilder.java           # Restaurant builder interface
|       └── RestaurantBuilder.java  # Concrete Restaurant builder
|       └── RestaurantDirector.java # Director class, creates predefined restaurants
└── src/main/resources/web/         # Frontend files served to the browser
    ├── index.html
    ├── css/style.css
    └── js/
        ├── wheel.js                # Wheel class — canvas drawing & animation
        └── app.js                  # App class — glues UI to backend API
```

## Prerequisites

- Java 21+
- Maven 3.8+
- A [Google Places API key](https://developers.google.com/maps/documentation/places/web-service/get-api-key)

## Setup

```bash
# 1. Clone the repo
git clone <repo-url>
cd LocalRestaurantSelector

# 2. Add your API key
cp .env.example .env
# Edit .env and set GOOGLE_PLACES_API_KEY=...

# 3. Build
mvn package

# 4. Run  (pass the API key as the first argument)
java -jar target/LocalRestaurantSelector-1.0-SNAPSHOT.jar YOUR_API_KEY

# 5. Open your browser
open http://localhost:8080
```
