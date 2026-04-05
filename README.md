# Weather API Visualization

A Scala 3 application that fetches weather data from the OpenWeatherMap API and renders a graphical weather display using local icon assets. The app demonstrates current weather retrieval and dynamic UI composition based on live weather conditions.

## Key Features

- Fetches current weather data for a named location using OpenWeatherMap
- Displays temperature, local weather icon, and current time in a graphical view
- Applies background coloring for day/night conditions
- Uses a local icon palette for weather-specific decorations
- Includes reusable API client modules for current weather, forecast data, air pollution, and icon fetching

## Repository Structure

- `build.sbt` — Scala 3 project definition and dependencies
- `src/main/scala/client` — application entrypoint and GUI view logic
- `src/main/scala/client/weatherApi` — OpenWeatherMap client wrappers and JSON decoding
- `icons/` — local weather icon assets used by the UI
- `apiKey.txt` — local file containing the OpenWeatherMap API key (not committed)

## Setup

1. Install [sbt](https://www.scala-sbt.org/) if not already installed.
2. Add your OpenWeatherMap API key to `apiKey.txt` in the project root.
   - The file should contain only the API key string.
3. Run the application with:

```bash
sbt run
```

## Usage

The application currently renders weather for a default location configured in the source code:

- `View(weather, 0.1, "Weather")` renders the main display
- `WeatherModel("Madrid")` is used for periodic updates
- `CurrentWeather.getWeatherData("Otaniemi")` fetches the primary display weather data

To change the displayed location, update the place name in `EnvironmentApp.scala` or `WeatherModel`.

## Dependencies

- Scala 3.2.0-RC4
- circe-core 0.14.2
- circe-generic 0.14.2
- circe-parser 0.14.2

## Notes

- The API key may take up to 2 hours to activate after creation.
- The built-in client limits the number of API calls to avoid rate limiting during development.
- `apiKey.txt` should remain local and should not be committed to version control.

## Extending the App

The project already provides modular weather API wrappers for:

- `client.weatherApi.CurrentWeather`
- `client.weatherApi.Forecast`
- `client.weatherApi.AirPollution`
- `client.weatherApi.Icon`

You can extend the UI to render forecasts, pollution data, or additional weather metrics.
