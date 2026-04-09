# Midtronics Android Evaluation

This project implements a simple Android application with two main features.

* A profile screen with my professional information, including experience and education background.
* A list of countries that displays the details of the selected country in a separate screen.

## How it looks

### Profile Screen

![Profile Screen](assets/profile_screen.png)

### Country List Screen

![Country List Screen](assets/countries_screen.png)

### Country Detail Screens

![Country Detail](assets/country_detail.png)
![Country Detail Incomplete](assets/country_detail_incomplete.png)
![Country Detail Error](assets/country_detail_error.png)

### Navigation

## Architecture Overview

This app follows the MVVM pattern for the UI and the repository pattern for the data, ensuring in
both cases separation of concerns. The layout is structured with XML instead of any other more
modern approach simulating the compatibility required by the surfaces developed by Midtronics.

* **Data Layer**:
    * `CountryDetailDto`: Data model that receives the restcountries api response.
    * `CountryApiService`: API Service, using Retrofit to fetch data. There was a problem with the
      cert validation due to the emulator model; this was circumvented by using an unsafe http
      client.
    * `CountryRepository`: Repository layer that fetches the data from the API service and parses it
      into
      the UI data model. This layer would make it easy to introduce other data sources, like cache
      or local storage.

* **ViewModel Layer**:
    * `CountryViewModel`: Retrieves the country detail from the data layer (repository) upon action
      from the `CountriesFragment` and exposes
      it to the UI layer as a state that allows UI updates.

* **UI Layer**:
    * `ProfileFragment`: Scrollable screen with profile information.
    * `CountriesFragment`: List of countries using RecyclerView. Updates ViewModel when clicked.
    * `CountryDetailFragment`: Details of the selected country, subscribed to `ViewModel`.
    * `CountryDetail`, `CountryDetailState`: Data models for the UI and state management.

## How to run/lint/test

1. **Run**: Open the project in Android Studio and run the `app` configuration on an emulator or
   device.
2. **Dependencies**: Ensure you have internet access for Gradle to download dependencies.
