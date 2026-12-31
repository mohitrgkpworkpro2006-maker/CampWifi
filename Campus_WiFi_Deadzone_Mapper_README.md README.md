# Campus WiFi Deadzone Mapper

A crowdsourced tool designed to identify, visualize, and analyze WiFi
signal strength and connectivity deadzones across a college campus. By
mapping real-time signal strength (RSSI) and network speeds onto campus
floor plans or maps, this project helps students find reliable study
spots and gives IT administrators actionable data to optimize router
placement.

![License](https://img.shields.io/badge/license-MIT-blue.svg)
![Status](https://img.shields.io/badge/status-active-success.svg)

------------------------------------------------------------------------

## 📌 Table of Contents

-   [Features](#-features)
-   [How It Works](#-how-it-works)
-   [Tech Stack](#-tech-stack)
-   [Installation & Setup](#-installation--setup)
-   [Usage](#-usage)
-   [Screenshots](#-screenshots)
-   [Future Enhancements](#-future-enhancements)
-   [Contributors](#-contributors)
-   [License](#-license)

------------------------------------------------------------------------

## ✨ Features

-   **Signal Strength Mapping:** Captures WiFi metrics including RSSI
    (dBm), latency, download/upload speeds, and BSSID/SSID.
-   **Interactive Heatmap:** Visualizes strong zones, weak zones, and
    deadzones using color-coded heatmaps overlaid on campus maps or
    building floor plans.
-   **Multi-Floor Support:** Filter data by specific buildings and floor
    levels.
-   **Crowdsourced Logging:** Allows students/users to easily submit
    readings from their devices as they walk around campus.
-   **Historical & Time-Based Filtering:** *(Optional)* Compare network
    congestion during peak lecture hours versus off-peak hours.
-   **Data Export:** Export collected logs (CSV/JSON) for campus IT
    department analysis.

------------------------------------------------------------------------

## ⚙️ How It Works

1.  **Data Collection:** Users log their current location (via GPS or
    manual pin-drop on a floor plan) alongside their device's current
    WiFi signal strength and optional speed test results.
2.  **Backend Storage:** The readings are sent to the backend API and
    stored in the database with timestamps and building metadata.
3.  **Visualization:** The frontend queries the aggregated data and
    generates a spatial heatmap, highlighting areas where signal drops
    below usable thresholds (e.g., worse than `-75 dBm`).

------------------------------------------------------------------------

## 🛠 Tech Stack

*(Replace with the actual tools you used)* - **Frontend:** \[e.g.,
React.js / Flutter / HTML, CSS, JavaScript\] - **Mapping /
Visualization:** \[e.g., Leaflet.js / Google Maps API / Heatmap.js /
Mapbox\] - **Backend:** \[e.g., Node.js & Express / Python (Flask or
FastAPI) / Firebase\] - **Database:** \[e.g., MongoDB / PostgreSQL /
Firestore\] - **Other Tools:** \[e.g., Git, Postman, Docker\]

------------------------------------------------------------------------

## 🚀 Installation & Setup

### Prerequisites

-   \[e.g., Node.js v18+ / Python 3.10+\]
-   \[e.g., Git\]
-   \[e.g., MongoDB / API keys for mapping library\]

### Steps

1.  **Clone the repository**

    ``` bash
    git clone https://github.com/your-username/campus-wifi-deadzone-mapper.git
    cd campus-wifi-deadzone-mapper
    ```

2.  **Install dependencies**

    ``` bash
    # For frontend / Node.js projects
    npm install

    # For Python projects
    pip install -r requirements.txt
    ```

3.  **Configure Environment Variables**

    Create a `.env` file in the root directory and add your
    configuration:

    ``` env
    PORT=5000
    DATABASE_URL=your_database_connection_string
    MAP_API_KEY=your_map_api_key
    ```

4.  **Run the application**

    ``` bash
    npm start
    # or
    python app.py
    ```

------------------------------------------------------------------------

## 📖 Usage

1.  Open the app in your browser or mobile device at
    `http://localhost:3000`.
2.  Select your current **Building** and **Floor**.
3.  Tap **"Log Reading"** (or click on the map) to record the current
    WiFi signal strength.
4.  Toggle the **Heatmap View** to inspect deadzones across the campus.

------------------------------------------------------------------------

## 🖼 Screenshots

*(Add screenshots or GIFs of your heatmap, logging form, and dashboard
here)*

  -----------------------------------------------------------------------------
              Campus Heatmap                         Signal Logging
  -------------------------------------- --------------------------------------
   ![Heatmap](docs/heatmap-preview.png)   ![Logging](docs/logging-preview.png)

  -----------------------------------------------------------------------------

------------------------------------------------------------------------

## 🔮 Future Enhancements

-   [ ] Automated background scanning on Android devices.
-   [ ] Predictive analytics to recommend optimal access point
    placements.
-   [ ] Integration with campus SSO for verified student submissions.
-   [ ] Real-time outage alerts for campus IT administrators.

------------------------------------------------------------------------

## 👥 Contributors

-   **\[Your Name\]** - [GitHub Profile](https://github.com/username)
-   **\[Teammate Name\]** - [GitHub
    Profile](https://github.com/username)

------------------------------------------------------------------------

## 📄 License

This project is licensed under the MIT License - see the
[LICENSE](LICENSE) file for details.
