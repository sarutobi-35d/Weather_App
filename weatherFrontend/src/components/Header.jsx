import './Header.css';

export default function Header(){

    return(
        <header className="header">
        
            <div className="logo">
                <span className="logo-icon">☀</span>
                <h2>Weather<span>App</span></h2>
            </div>

            <nav className="navigation">
                <a href="#home" className="active">Acceuil</a>
                <a href="#login">Connexion</a>
                <a href="#register" className="register-btn">Inscription</a>
            </nav>
        

        </header>
    )

}