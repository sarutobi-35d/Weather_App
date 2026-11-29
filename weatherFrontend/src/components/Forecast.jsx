import './Forecast.css';

export default function Forecast() {

    const forecasts = [
        {
            day: 'Lundi',
            icon: '☀️',
            temperature: '18°C',
            description: 'Ensoleillé'
        },
        {
            day: 'Mardi',
            icon: '🌧️',
            temperature: '15°C',
            description: 'Pluvieux'
        },
        {
            day: 'Mercredi',
            icon: '☁️',
            temperature: '16°C',
            description: 'Nuageux'
        }
    ];

    return (
        <section className="forecast-section">

            <h2>Prévisions sur 3 jours</h2>

            <div className="forecast-container">

                {forecasts.map((forecast, index) => (
                    <div className="forecast-card" key={index}>

                        <h3>{forecast.day}</h3>

                        <span className="forecast-icon">
                            {forecast.icon}
                        </span>

                        <h2>{forecast.temperature}</h2>

                        <p>{forecast.description}</p>

                    </div>
                ))}

            </div>

        </section>
    );
    
}