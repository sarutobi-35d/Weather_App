import './WeatherCard.css';

export default function WeatherCard() {

    return (
        <section className="weather-card">

            <div className="weather-location">
                <h2>Londres, Royaume-Uni</h2>
                <p>Dimanche 29 novembre 2026</p>
            </div>

            <div className="weather-main">
                <div className="weather-icon">
                    ☁️
                </div>

                <div className="weather-temperature">
                    <h1>12°C</h1>
                    <p>Nuageux</p>
                </div>
            </div>

            <div className="weather-details">

                <div className="weather-detail">
                    <span>🌡️</span>
                    <p>Ressenti</p>
                    <strong>10°C</strong>
                </div>

                <div className="weather-detail">
                    <span>💧</span>
                    <p>Humidité</p>
                    <strong>75%</strong>
                </div>

                <div className="weather-detail">
                    <span>💨</span>
                    <p>Vent</p>
                    <strong>15 km/h</strong>
                </div>

            </div>

        </section>
    )

}